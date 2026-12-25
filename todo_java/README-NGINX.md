# Todo app with Nginx

## Requirements

Install Java 25 and Docker Desktop. Docker Compose starts the application, two backend instances, MySQL, Redis, and Nginx.

## Start

From PowerShell in this folder:

```powershell
.\run-backends.ps1
```

Open `http://localhost:8080/instance`. Nginx balances requests between `app1` and `app2`; the response shows which instance handled each request. Other API routes are under `/api/todo`.

To rebuild after Java source changes, run the same command again.

## Stop

```powershell
.\stop-backends.ps1
```

MySQL data is kept in the `mysql_data` Docker volume when the stack is stopped.
