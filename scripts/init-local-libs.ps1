# 重建本地依赖仓库（.m2repo）：把 libs/ 下已下载的 SBM / MAE jar 与手写 POM
# 组装成 Gradle 可解析的 Maven 目录结构。
# 用法：powershell -ExecutionPolicy Bypass -File scripts/init-local-libs.ps1
$ErrorActionPreference = "Stop"
$root = Split-Path -Parent $PSScriptRoot
$libs = Join-Path $root "libs"
$repo = Join-Path $root ".m2repo"

function New-Pom([string]$groupId, [string]$artifactId, [string]$version, [string]$name) {
    $dir = Join-Path $repo ($groupId -replace "\.", "\")
    $dir = Join-Path $dir $artifactId
    $dir = Join-Path $dir $version
    New-Item -ItemType Directory -Force -Path $dir | Out-Null
    $pom = @"
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0">
  <modelVersion>4.0.0</modelVersion>
  <groupId>$groupId</groupId>
  <artifactId>$artifactId</artifactId>
  <version>$version</version>
  <packaging>jar</packaging>
  <name>$name</name>
</project>
"@
    Set-Content -Encoding UTF8 (Join-Path $dir "$artifactId-$version.pom") $pom
    return $dir
}

$sbmDir = New-Pom "com.github.mcmodderanchor" "simplebedrockmodel" "2.2.1-neoforge+mc1.21.1" "SimpleBedrockModel"
Copy-Item (Join-Path $libs "simplebedrockmodel-2.2.1-neoforge+mc1.21.1.jar") (Join-Path $sbmDir "simplebedrockmodel-2.2.1-neoforge+mc1.21.1.jar") -Force

$maeDir = New-Pom "com.maydaymemory" "mae" "1.1.2" "MAE"
Copy-Item (Join-Path $libs "mae-1.1.2.jar") (Join-Path $maeDir "mae-1.1.2.jar") -Force

Write-Host "Local maven repo ready at: $repo"
