# Task 4 API verification (PowerShell)

Start MySQL, create the database `cogniva_task4`, set `$env:DB_PASSWORD` in this terminal, then run `mvn spring-boot:run`.

Open a second PowerShell terminal while the application is running.

## 1. Create a customer
```powershell
$customer = Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/customers" -ContentType "application/json" -Body '{"name":"Riya Kumar","email":"riya@example.com"}'
$customer
```

## 2. List customers
```powershell
Invoke-RestMethod -Method Get -Uri "http://localhost:8080/api/customers"
```

## 3. Create an order (use the returned customer id)
```powershell
$orderBody = '{"productName":"Keyboard","quantity":2,"amount":1499.00,"customerId":1}'
Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/orders" -ContentType "application/json" -Body $orderBody
```

## 4. List orders
```powershell
Invoke-RestMethod -Method Get -Uri "http://localhost:8080/api/orders"
```

## 5. Update and delete
Replace `1` with an existing id.
```powershell
Invoke-RestMethod -Method Put -Uri "http://localhost:8080/api/customers/1" -ContentType "application/json" -Body '{"name":"Riya K","email":"riya.k@example.com"}'
Invoke-RestMethod -Method Delete -Uri "http://localhost:8080/api/customers/1"
```

A successful create returns HTTP 201; a successful delete returns HTTP 204. Invalid request data returns HTTP 400. Do not commit your MySQL password to GitHub.
