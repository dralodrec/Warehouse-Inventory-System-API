
$ErrorActionPreference = "Stop"

$env:SPRING_DATASOURCE_URL = "jdbc:mysql://127.0.0.1:3306/warehouse_db"
$env:SPRING_DATASOURCE_USERNAME = "warehouse_app"

$secure = Read-Host "Enter warehouse_app MySQL password" -AsSecureString

$password = [System.Net.NetworkCredential]::new("", $secure).Password
$env:DB_PASSWORD = $password
$env:SPRING_DATASOURCE_PASSWORD = $password

Remove-Variable secure, password

Write-Host "Starting Warehouse Inventory System..." -ForegroundColor Green

try {
    .\mvnw.cmd spring-boot:run
}
finally {
    Remove-Item Env:DB_PASSWORD -ErrorAction SilentlyContinue
    Remove-Item Env:SPRING_DATASOURCE_PASSWORD -ErrorAction SilentlyContinue
}
