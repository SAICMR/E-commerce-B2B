$root = Split-Path -Parent $MyInvocation.MyCommand.Definition
Set-Location -LiteralPath $root
$zip = '.mvn\wrapper\apache-maven-3.9.6-bin.zip'
$destFolder = '.mvn\wrapper\apache-maven-3.9.6'
if(-not (Test-Path '.mvn\wrapper')) { New-Item -ItemType Directory -Force -Path '.mvn\wrapper' | Out-Null }
if(-not (Test-Path $destFolder)) {
    Write-Host "Downloading Apache Maven 3.9.6..."
    Invoke-WebRequest -Uri 'https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.6/apache-maven-3.9.6-bin.zip' -OutFile $zip -UseBasicParsing
    Write-Host "Extracting to .mvn/wrapper..."
    Expand-Archive -Path $zip -DestinationPath '.mvn\wrapper' -Force
} else {
    Write-Host "Maven already extracted at $destFolder"
}
$mvncmd = Join-Path $destFolder 'bin\mvn.cmd'
if(Test-Path $mvncmd) {
    & $mvncmd -v
} else {
    Write-Error "mvn.cmd not found at $mvncmd"
}
