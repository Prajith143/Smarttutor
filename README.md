<<<<<<< HEAD
# ST Monorepo

Structure:
- backend/ — SmartTutor Spring Boot (Maven)
- frontend/ — VGuru Flutter app

## Run backend
From `backend/`:

Windows PowerShell:
```
./mvnw.cmd spring-boot:run
```

Or CMD:
```
mvnw.cmd spring-boot:run
```

Backend runs at http://localhost:8080

## Run frontend (web)
From `frontend/`:
```
flutter pub get
flutter run -d chrome
```

The Flutter app calls the backend at http://localhost:8080.
=======
# Smarttutor
SmartTutor is a full‑stack web application with a Spring Boot REST API and a Flutter web frontend, backed by MongoDB. It includes built‑in Swagger documentation, local CORS support, and optional integrations for email (SMTP) and SMS (Twilio).
>>>>>>> ac6f5abcb77d6a6a18b1c7dbea496f7bec3d8c8b
