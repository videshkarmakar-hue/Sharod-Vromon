# Builds the launch-time update gate from Java into smali.
#
#   javac  ->  d8  ->  baksmali  ->  apktool-output/smali_classes10
#
# Run this after editing tools/update-gate/src/**/*.java, then rebuild the APK
# with build-debug-apk.bat.

$ErrorActionPreference = "Stop"

$Root       = (Resolve-Path (Join-Path $PSScriptRoot "..\..")).Path
$JavaHome   = "C:\Program Files\Eclipse Adoptium\jdk-25.0.5.10002-hotspot"
$Javac      = Join-Path $JavaHome "bin\javac.exe"
$Jar        = Join-Path $JavaHome "bin\jar.exe"
$Sdk        = Join-Path $env:LOCALAPPDATA "Android\Sdk"
$AndroidJar = Join-Path $Sdk "platforms\android-36\android.jar"
$D8         = Join-Path $Sdk "build-tools\36.0.0\d8.bat"
$SmaliDir   = "D:\Android App\Skills\APK Reverse\tools\smali"
$BaksmaliCp = @(
    "baksmali-2.5.2.jar",
    "dexlib2-2.5.2.jar",
    "guava-27.1-android.jar",
    "jcommander-1.64.jar",
    "antlr-runtime-3.5.2.jar",
    "util-2.5.2.jar",
    "stringtemplate-3.2.1.jar"
) | ForEach-Object { Join-Path $SmaliDir $_ }
$BaksmaliCp = $BaksmaliCp -join ";"

if (-not (Test-Path (Join-Path $SmaliDir "baksmali-2.5.2.jar"))) {
    throw "baksmali-2.5.2.jar not found in $SmaliDir"
}
if (-not (Test-Path $AndroidJar)) {
    throw "android.jar not found at $AndroidJar"
}

$Work    = Join-Path $PSScriptRoot "build"
$Classes = Join-Path $Work "classes"
$DexOut  = Join-Path $Work "dex"
$SmaliOut = Join-Path $Work "smali"
$SmaliRoot = Join-Path $Root "apktool-output\smali_classes10"
$Target    = Join-Path $SmaliRoot "com\example\update"

if (Test-Path $Work) { Remove-Item $Work -Recurse -Force }
New-Item -ItemType Directory -Path $Classes, $DexOut, $SmaliOut | Out-Null

Write-Host "[1/4] Compiling Java..."
$Sources = Get-ChildItem (Join-Path $PSScriptRoot "src") -Recurse -Filter *.java |
    ForEach-Object { $_.FullName }
& $Javac --release 8 -Xlint:-options -cp $AndroidJar -d $Classes $Sources
if ($LASTEXITCODE -ne 0) { throw "javac failed" }

Write-Host "[2/4] Dexing..."
$ClassFiles = Get-ChildItem $Classes -Recurse -Filter *.class | ForEach-Object { $_.FullName }
& $D8 --min-api 24 --lib $AndroidJar --output $DexOut $ClassFiles
if ($LASTEXITCODE -ne 0) { throw "d8 failed" }

Write-Host "[3/4] Disassembling to smali..."
& java -cp $BaksmaliCp org.jf.baksmali.Main d (Join-Path $DexOut "classes.dex") -o $SmaliOut
if ($LASTEXITCODE -ne 0) { throw "baksmali failed" }

Write-Host "[4/4] Installing smali into apktool-output..."
if (Test-Path $Target) { Remove-Item $Target -Recurse -Force }
New-Item -ItemType Directory -Path (Split-Path $Target -Parent) -Force | Out-Null
Copy-Item (Join-Path $SmaliOut "com") $SmaliRoot -Recurse -Force

$count = (Get-ChildItem $Target -Recurse -Filter *.smali).Count
Write-Host "Done. $count smali file(s) written to $Target"
