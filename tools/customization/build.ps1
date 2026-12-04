$ErrorActionPreference = "Stop"
$Root = (Resolve-Path ".").Path
$JavaHome = "C:\Program Files\Eclipse Adoptium\jdk-25.0.5.10002-hotspot"
$Javac = Join-Path $JavaHome "bin\javac.exe"
$JarTool = Join-Path $JavaHome "bin\jar.exe"
$Sdk = Join-Path $env:LOCALAPPDATA "Android\Sdk"
$AndroidJar = Join-Path $Sdk "platforms\android-36\android.jar"
$D8 = Join-Path $Sdk "build-tools\36.0.0\d8.bat"
$SmaliDir = "D:\Android App\Skills\APK Reverse\tools\smali"
$BaksmaliCp = @("baksmali-2.5.2.jar","dexlib2-2.5.2.jar","guava-27.1-android.jar","jcommander-1.64.jar","antlr-runtime-3.5.2.jar","util-2.5.2.jar","stringtemplate-3.2.1.jar") | ForEach-Object { Join-Path $SmaliDir $_ }
$BaksmaliCp = $BaksmaliCp -join ";"
$Work = Join-Path $Root "tools\customization\build"
$Classes = Join-Path $Work "classes"
$DexOut = Join-Path $Work "dex"
$SmaliOut = Join-Path $Work "smali"
$SmaliRoot = Join-Path $Root "apktool-output\smali_classes10"
if (Test-Path $Work) { Remove-Item $Work -Recurse -Force }
New-Item -ItemType Directory -Path $Classes,$DexOut,$SmaliOut | Out-Null
Write-Host "[1/4] Compiling..."
$Sources = Get-ChildItem (Join-Path $Root "tools\customization\src") -Recurse -Filter *.java | ForEach-Object { $_.FullName }
& $Javac --release 8 -Xlint:-options -cp $AndroidJar -d $Classes $Sources
if ($LASTEXITCODE -ne 0) { throw "javac failed" }
Write-Host "[2/4] Dexing..."
$Jar = Join-Path $Work "classes.jar"
Push-Location $Classes
& $JarTool --create --file $Jar .
$jarExit = $LASTEXITCODE
Pop-Location
if ($jarExit -ne 0) { throw "jar failed" }
& $D8 --min-api 24 --lib $AndroidJar --output $DexOut $Jar
if ($LASTEXITCODE -ne 0) { throw "d8 failed" }
Write-Host "[3/4] Baksmali..."
& java -cp $BaksmaliCp org.jf.baksmali.Main d (Join-Path $DexOut "classes.dex") -o $SmaliOut
if ($LASTEXITCODE -ne 0) { throw "baksmali failed" }
Write-Host "[4/4] Installing..."
$count = 0
$install = @(
    @{ Package = "settings"; Filter = $null },
    @{ Package = "m3"; Filter = "SplashActivity*" }
)
foreach ($entry in $install) {
    $pkg = $entry.Package
    $src = Join-Path $SmaliOut "com\example\ui\$pkg"
    if (!(Test-Path $src)) { continue }
    $Target = Join-Path $SmaliRoot "com\example\ui\$pkg"
    if (Test-Path $Target) { Remove-Item $Target -Recurse -Force }
    New-Item -ItemType Directory -Path (Split-Path $Target -Parent) -Force | Out-Null
    New-Item -ItemType Directory -Path $Target -Force | Out-Null
    if ($entry.Filter) {
        Get-ChildItem $src -Filter $entry.Filter -File | Copy-Item -Destination $Target -Force
    } else {
        Copy-Item (Join-Path $src "*") $Target -Recurse -Force
    }
    $count += (Get-ChildItem $Target -Recurse -Filter *.smali).Count
    Write-Host "  installed $pkg"
}
Write-Host "Done. $count smali file(s)"
