# Project Structure Guide

## Backend (Spring Boot + Maven) - D:\private\logistics\Migration\backend

```
backend/
├── pom.xml              # Maven configuration with Spring Boot 3.3.11, MyBatis 3.0.3, MariaDB 3.3.3, Lombok
├── src/
│   └── main/
│       ├── java/
│       │   └── com/migration/backend/
│       │       └── common/
│       │           ├── ApiResponse.java       # Common response format (status, message, data)
│       │           └── GlobalExceptionHandler.java  # Global exception handler (@RestControllerAdvice)
│       └── resources/
│           └── application.yml    # MariaDB connection & MyBatis mapper config
```

### pom.xml
- Spring Boot 3.3.11
- Java 17
- Dependencies: Spring Web, MyBatis Spring Boot Starter 3.0.3, MariaDB Java Client 3.3.3, Lombok

### application.yml
- Server port: 8080
- MariaDB datasource configuration
- MyBatis mapper locations: `classpath:mapper/**/*.xml`
- Camel case mapping enabled

### Common Modules
- **ApiResponse<T>**: status, message, data 구조의 제네릭 응답 포맷
- **GlobalExceptionHandler**: 모든 Exception을 `ApiResponse` 포맷으로 변환하여 반환

---

## Frontend (Vue 3 + Vite) - D:\private\logistics\Migration\frontend

```
frontend/
├── package.json         # Node.js 20.x compatible, Vue 3, Vite 5.x
├── vite.config.js       # Vite configuration with Element Plus, Axios, Pinia, Vue Router
└── src/
    ├── api/
    │   └── axiosInstance.js  # Axios instance with request/response interceptors (loading, error handling)
    └── views/
        └── ManageClients.vue  # Client management page converted from WinForms
```

### package.json
- Vite 5.x + Vue 3
- Dependencies: Element Plus, Axios, Pinia, Vue Router
- DevDependencies: @vitejs/plugin-vue

### vite.config.js
- Dev server port: 5173
- Proxy: `/api` -> `http://localhost:8080`
- Alias: `@` -> `/src`

### Common Modules
- **axiosInstance.js**: ElLoading으로 로딩 바 표시/제거, ElMessage.error로 에러 자동 표시

### Views
- **ManageClients.vue**: WinForms → Vue 3 변환 (el-table, el-form 사용)

---

## Root - D:\private\logistics\Migration

```
Migration/
├── docs/               # Project documentation
├── backend/            # Spring Boot backend project
└── frontend/           # Vue 3 frontend project
```