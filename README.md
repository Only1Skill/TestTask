# TestTask

REST-сервис на Spring Boot для сохранения данных в несколько PostgreSQL баз данных.

## Запуск проекта

В корневой папке проекта выполнить:

```bash
docker compose up --build
```

После запуска приложение будет доступно по адресу:

```text
http://localhost:8080
```

## Остановка контейнеров

Остановить контейнеры:

```bash
docker compose down
```

Остановить контейнеры и удалить данные PostgreSQL:

```bash
docker compose down -v
```

## Проверка Actuator Health

Проверить состояние приложения и баз данных:

```bash
curl http://localhost:8080/actuator/health
```

Также можно открыть в браузере:

```text
http://localhost:8080/actuator/health
```

## Проверка данных в базах

После отправки запросов данные можно проверить двумя способами.

### Способ 1. Через datasource в IDE

Можно добавить подключения к базам данных в IntelliJ IDEA или другой IDE.

Параметры подключений:

```text
db0:
Host: localhost
Port: 5433
Database: router_db
User: postgres
Password: postgres

db1:
Host: localhost
Port: 5434
Database: router_db
User: postgres
Password: postgres

db2:
Host: localhost
Port: 5435
Database: router_db
User: postgres
Password: postgres
```

После подключения можно выполнить SQL-запрос:

```sql
SELECT * FROM data_records;
```

### Способ 2. Через bash / terminal

Проверить данные внутри контейнеров PostgreSQL можно командами:

```bash
docker exec -it test-task-postgres-0 psql -U postgres -d router_db -c "SELECT * FROM data_records;"
docker exec -it test-task-postgres-1 psql -U postgres -d router_db -c "SELECT * FROM data_records;"
docker exec -it test-task-postgres-2 psql -U postgres -d router_db -c "SELECT * FROM data_records;"
```
