# Pinecone Agent Reference installer (Windows)
# Equivalent to: curl -sSL https://docs.pinecone.io/install-agent-reference | sh
$ErrorActionPreference = "Stop"
$target = Split-Path -Parent $MyInvocation.MyCommand.Path
$zip = Join-Path $env:TEMP "pinecone-agents.zip"

Write-Host "Downloading agents.zip..."
Invoke-WebRequest -Uri "https://github.com/pinecone-io/pinecone-agents-ref/releases/latest/download/agents.zip" -OutFile $zip -UseBasicParsing

Write-Host "Extracting to $target..."
Expand-Archive -Path $zip -DestinationPath $target -Force
Remove-Item $zip -Force

$snippet = Join-Path $target "AGENTS-pinecone-snippet.md"
$agentsMd = Join-Path $target "AGENTS.md"
if (Test-Path $snippet) {
    if (-not (Test-Path $agentsMd)) {
        New-Item -Path $agentsMd -ItemType File -Force | Out-Null
    }
    Add-Content -Path $agentsMd -Value (Get-Content -Path $snippet -Raw)
    Remove-Item $snippet -Force
}

Write-Host "Done. Files in .agents:"
Get-ChildItem (Join-Path $target ".agents") -Recurse -File | ForEach-Object { $_.FullName }
