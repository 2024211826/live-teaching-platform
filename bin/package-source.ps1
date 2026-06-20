param(
    [string]$OutputDir,
    [string]$PackageName
)

$ErrorActionPreference = 'Stop'

$scriptDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$projectRoot = (Resolve-Path -LiteralPath (Join-Path $scriptDir '..')).Path

if ([string]::IsNullOrWhiteSpace($OutputDir)) {
    $OutputDir = Split-Path -Parent $projectRoot
}
if (-not (Test-Path -LiteralPath $OutputDir)) {
    New-Item -ItemType Directory -Path $OutputDir -Force | Out-Null
}
$OutputDir = (Resolve-Path -LiteralPath $OutputDir).Path

if ([string]::IsNullOrWhiteSpace($PackageName)) {
    $timestamp = Get-Date -Format 'yyyyMMdd_HHmmss'
    $PackageName = "直播项目_源码交付包_$timestamp.zip"
}

if (-not $PackageName.EndsWith('.zip', [System.StringComparison]::OrdinalIgnoreCase)) {
    $PackageName = "$PackageName.zip"
}

$zipPath = Join-Path $OutputDir $PackageName
if (Test-Path -LiteralPath $zipPath) {
    Remove-Item -LiteralPath $zipPath -Force
}

$excludedDirs = @(
    '.git',
    '.idea',
    '.vscode',
    '__MACOSX',
    'node_modules',
    'target',
    'dist',
    'logs',
    'uploadPath',
    'srs-data'
)

$excludedNames = @(
    '.DS_Store',
    'Thumbs.db',
    'desktop.ini',
    'log.path_IS_UNDEFINED'
)

$excludedExtensions = @(
    '.zip',
    '.rar',
    '.7z',
    '.tar',
    '.gz'
)

function Test-ShouldPackageFile {
    param(
        [System.IO.FileInfo]$File,
        [string]$Root
    )

    $relativePath = $File.FullName.Substring($Root.Length).TrimStart('\', '/')
    $parts = $relativePath -split '[\\/]'

    foreach ($part in $parts) {
        if ($excludedDirs -contains $part) {
            return $false
        }
        if ($part.StartsWith('._')) {
            return $false
        }
    }

    if ($excludedNames -contains $File.Name) {
        return $false
    }

    if ($excludedExtensions -contains $File.Extension.ToLowerInvariant()) {
        return $false
    }

    return $true
}

Add-Type -AssemblyName System.IO.Compression
Add-Type -AssemblyName System.IO.Compression.FileSystem

$files = Get-ChildItem -LiteralPath $projectRoot -Recurse -File -Force |
    Where-Object { Test-ShouldPackageFile -File $_ -Root $projectRoot } |
    Sort-Object FullName

$zip = [System.IO.Compression.ZipFile]::Open($zipPath, [System.IO.Compression.ZipArchiveMode]::Create)
$count = 0

try {
    foreach ($file in $files) {
        $relativePath = $file.FullName.Substring($projectRoot.Length).TrimStart('\', '/') -replace '\\', '/'
        $entryName = '直播项目/' + $relativePath
        [System.IO.Compression.ZipFileExtensions]::CreateEntryFromFile(
            $zip,
            $file.FullName,
            $entryName,
            [System.IO.Compression.CompressionLevel]::Optimal
        ) | Out-Null
        $count++
    }
}
finally {
    $zip.Dispose()
}

$zipInfo = Get-Item -LiteralPath $zipPath

Write-Host "Source package created:"
Write-Host "  Path : $zipPath"
Write-Host "  Files: $count"
Write-Host ("  Size : {0} MB" -f ([Math]::Round($zipInfo.Length / 1MB, 2)))
