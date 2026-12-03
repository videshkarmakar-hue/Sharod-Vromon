# Publishes the current debug APK as a GitHub release so installed copies can
# auto-update from it.
#
#   1. Bump versionCode/versionName in apktool-output/apktool.yml and
#      apktool-output/smali_classes8/com/example/BuildConfig.smali.
#   2. Run build-debug-apk.bat (or tools/update-gate/build.ps1 first if the
#      launch gate changed).
#   3. Run:  powershell -ExecutionPolicy Bypass -File publish-release.ps1
#
# The release body always starts with "versionCode: <n>"; the in-app updater
# reads that line, and falls back to the digits of the tag.

param(
    [string]$Notes = "In-app update build."
)

$ErrorActionPreference = "Stop"
$Repo = "videshkarmakar-hue/Sharod-Vromon"
$Root = $PSScriptRoot
$Apk  = Join-Path $Root "build\debug\Sharod-Vromon-debug.apk"
$Yml  = Join-Path $Root "apktool-output\apktool.yml"

if (-not (Test-Path $Apk)) { throw "APK not found: $Apk. Build it first." }
if (-not (Test-Path $Yml)) { throw "apktool.yml not found: $Yml" }

$yaml = Get-Content $Yml -Raw
$version = ([regex]::Match($yaml, 'versionName:\s*"?V?([0-9.]+)"?')).Groups[1].Value
$code    = ([regex]::Match($yaml, 'versionCode:\s*"?([0-9]+)"?')).Groups[1].Value
if (-not $version -or -not $code) { throw "Could not read versionName/versionCode from apktool.yml" }

$tag = "v$version"
$assetName = "Sharod-Vromon-$version-debug.apk"

# Reuse the credential git already stores; never print it.
$cred = ("protocol=https`nhost=github.com`n`n" | git credential fill 2>$null)
$tokenLine = $cred | Select-String '^password='
if (-not $tokenLine) { throw "No stored GitHub credential found." }
$token = $tokenLine.Line.Substring('password='.Length)

$headers = @{
    Authorization = "Bearer $token"
    'User-Agent'  = 'opencode'
    Accept        = 'application/vnd.github+json'
}

try {
    $existing = Invoke-RestMethod -Uri "https://api.github.com/repos/$Repo/releases/tags/$tag" -Headers $headers -TimeoutSec 30
} catch {
    $existing = $null
}
if ($existing) { throw "Release $tag already exists (id $($existing.id))." }

$sha = (Get-FileHash $Apk -Algorithm SHA256).Hash.ToLower()
$body = @"
versionCode: $code

$Notes

SHA-256: $sha
"@

$payload = @{
    tag_name         = $tag
    target_commitish = 'main'
    name             = "Sharod Vromon v$version"
    body             = $body
    draft            = $false
    prerelease       = $false
} | ConvertTo-Json -Depth 4

$release = Invoke-RestMethod -Method Post -Uri "https://api.github.com/repos/$Repo/releases" `
    -Headers $headers -Body $payload -ContentType 'application/json' -TimeoutSec 60
Write-Host "Created release $($release.tag_name) id=$($release.id)"

$upload = "https://uploads.github.com/repos/$Repo/releases/$($release.id)/assets?name=$assetName"
$asset = Invoke-RestMethod -Method Post -Uri $upload -Headers $headers -InFile $Apk `
    -ContentType 'application/vnd.android.package-archive' -TimeoutSec 900
Write-Host "Uploaded $($asset.name) ($($asset.size) bytes)"

$sumFile = Join-Path $env:TEMP "SHA256SUMS-$version.txt"
"$sha  $assetName" | Set-Content -Path $sumFile -Encoding ascii
$sumUpload = "https://uploads.github.com/repos/$Repo/releases/$($release.id)/assets?name=SHA256SUMS.txt"
$sumAsset = Invoke-RestMethod -Method Post -Uri $sumUpload -Headers $headers -InFile $sumFile `
    -ContentType 'text/plain' -TimeoutSec 120
Write-Host "Uploaded $($sumAsset.name)"
Write-Host "DONE: $($release.html_url)"
