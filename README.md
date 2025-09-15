# Contacts Manager
Modern CRUD app to manage contacts with role-based authentication. Backend: Spring Boot + JPA + JWT. Frontend: React + Vite.
 
## Tech Stack
- Java 22, Spring Boot 3, Spring Security, JPA (Hibernate)
- MySQL
- React 18, Vite, React Router, Axios, React-Toastify


## Getting Started
The project has two apps: backend and frontend. Run them separately.

### Backend (Spring Boot)
1) Create the MySQL database and update credentials in `ContactApi backend/src/main/resources/application.yml` if needed.

```sql
CREATE DATABASE `contact_api`;
```
   <br>
      
2) Run the backend (port 8080)
- Using IDE: Run as Spring Boot app
- Using Maven: `./mvnw spring-boot:run`

On first start, the app seeds roles and a default admin:
- username: `admin`
- password: `admin123`

Auth endpoints:
- POST `/api/auth/login` → { username, password }
- POST `/api/auth/register` → creates USER role by default

### Frontend (React)
Requirements: Node 18+

1) Install deps
```
cd "contactapp frontend"
npm install
```
2) Run the app
```
npm run dev
```
Open the URL shown in the terminal (e.g. `http://localhost:5173`). Login at `/login`.

Roles:
- ADMIN → full CRUD
- USER → read-only

## Environment
Configure JWT in `application.yml`:
```
jwt:
  secret: <your-strong-secret>
  expiration: 86400000
```

## Contributing

Pull requests are welcome. For major changes, please open an issue first
to discuss what you would like to change.

Please make sure to update tests as appropriate.
