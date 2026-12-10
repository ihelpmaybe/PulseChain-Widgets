# Build Hex Countdown debug APK.
$ErrorActionPreference = "Stop"
$root = Split-Path -Parent $PSScriptRoot
$android = Join-Path $root "android"
$wrapper = Join-Path $android "gradlew.bat"

function Fail([string]$msg) {
  Write-Host "BLOCKED: $msg" -ForegroundColor Yellow
  exit 2
}

if (-not (Get-Command java -ErrorAction SilentlyContinue)) {
  Fail "JDK not on PATH (need 17+)."
}

$leanSibling = Join-Path (Split-Path $root -Parent) "pulse-hex-smartwatch\.android-sdk"
$lean = Join-Path $root ".android-sdk"
$sdk = $env:ANDROID_HOME
if (-not $sdk) { $sdk = $env:ANDROID_SDK_ROOT }
if (-not $sdk -and (Test-Path $lean)) { $sdk = $lean }
if (-not $sdk -and (Test-Path $leanSibling)) { $sdk = $leanSibling }
if (-not $sdk) {
  $guess = Join-Path $env:LOCALAPPDATA "Android\Sdk"
  if (Test-Path $guess) { $sdk = $guess }
}
if (-not $sdk -or -not (Test-Path $sdk)) {
  Fail "Android SDK missing."
}

$props = Join-Path $android "local.properties"
$sdkProp = ($sdk -replace '\\', '/')
"sdk.dir=$sdkProp" | Set-Content -Path $props -Encoding ASCII

Push-Location $android
try {
  & .\gradlew.bat :app:assembleDebug --no-daemon
  $apk = Join-Path $android "app\build\outputs\apk\debug\app-debug.apk"
  if (Test-Path $apk) { Write-Host "APK: $apk" } else { Fail "APK missing at $apk" }
} finally {
  Pop-Location
}
