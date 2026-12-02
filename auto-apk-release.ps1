# ==========================================
# AUTO APK RELEASE AGENT
# Repository: Sharod-Vromon
# Automatically publish every new APK
# ==========================================

$Repo = "videshkarmakar-hue/Sharod-Vromon"

# Change this to your Android project folder
$WatchPath = "."

# GitHub CLI must be installed and authenticated
if (!(Get-Command gh -ErrorAction SilentlyContinue)) {
    Write-Error "GitHub CLI is not installed. Install: https://cli.github.com/"
    exit 1
}

gh auth status
if ($LASTEXITCODE -ne 0) {
    Write-Error "Please authenticate using: gh auth login"
    exit 1
}

if (!(Test-Path $WatchPath)) {
    Write-Error "APK monitoring folder does not exist."
    exit 1
}

Write-Host "====================================="
Write-Host " AUTO APK RELEASE AGENT STARTED"
Write-Host " Repository: $Repo"
Write-Host " Monitoring: $WatchPath"
Write-Host "====================================="

$Watcher = New-Object System.IO.FileSystemWatcher
$Watcher.Path = (Resolve-Path $WatchPath).Path
$Watcher.Filter = "*.apk"
$Watcher.IncludeSubdirectories = $true
$Watcher.NotifyFilter = [System.IO.NotifyFilters]'FileName, LastWrite, Size'
$Watcher.EnableRaisingEvents = $true

$Processed = @{}

while ($true) {

    $Event = $Watcher.WaitForChanged(
        [System.IO.WatcherChangeTypes]::Created -bor
        [System.IO.WatcherChangeTypes]::Renamed
    )

    $ApkPath = $Event.Name
    if (!$ApkPath) { continue }

    $FullPath = Join-Path $Watcher.Path $ApkPath

    # Ignore files that do not exist yet
    if (!(Test-Path $FullPath -PathType Leaf)) {
        continue
    }

    # Wait until APK export finishes
    Write-Host "`nNew APK detected: $ApkPath"

    $PreviousSize = -1
    $StableCount = 0

    for ($i = 0; $i -lt 120; $i++) {
        Start-Sleep -Seconds 2

        if (!(Test-Path $FullPath)) { break }

        $CurrentSize = (Get-Item $FullPath).Length

        if ($CurrentSize -gt 0 -and $CurrentSize -eq $PreviousSize) {
            $StableCount++
        } else {
            $StableCount = 0
        }

        $PreviousSize = $CurrentSize

        if ($StableCount -ge 3) { break }
    }

    if (!(Test-Path $FullPath)) { continue }

    if ($StableCount -lt 3) {
        Write-Warning "APK export did not stabilize. Skipping."
        continue
    }

    # Prevent duplicate publishing
    $Hash = (Get-FileHash $FullPath -Algorithm SHA256).Hash

    if ($Processed.ContainsKey($Hash)) {
        Write-Host "This APK was already published."
        continue
    }

    $FileName = [System.IO.Path]::GetFileNameWithoutExtension($FullPath)
    $Timestamp = Get-Date -Format "yyyyMMdd-HHmmss"
    $Tag = "apk-$Timestamp"

    Write-Host "Publishing APK to GitHub Releases..."

    gh release create $Tag "$FullPath" `
        --repo $Repo `
        --title "$FileName - $Timestamp" `
        --notes "Automatically published APK.`nFile: $FileName.apk`nBuild: $Timestamp"

    if ($LASTEXITCODE -eq 0) {
        $Processed[$Hash] = $true
        Write-Host "SUCCESS: APK published!"
        Write-Host "https://github.com/$Repo/releases"
    } else {
        Write-Error "GitHub Release upload failed."
    }
}
