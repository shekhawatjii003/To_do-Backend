# To Do — React Frontend

A Microsoft To Do–style frontend built with React + Vite, wired to your Spring Boot
backend from `demo.zip` (endpoints on `http://localhost:8484`).

## Views

- **My Day** — tasks created today (`GET /progress`)
- **Tasks** — all incomplete tasks (`GET /NotCompletedTask`), with a collapsible
  "Completed" section
- **Completed** — all completed tasks (`GET /completedtask`)

Each task can be checked off, edited inline (click the text), or deleted.

## Run it

```bash
npm install
npm run dev
```

Opens at `http://localhost:5173`. The API base URL is set in `.env`
(`VITE_API_URL=http://localhost:8484`) — change it if your backend runs elsewhere.

## ⚠️ Required backend change: enable CORS

Your Spring Boot controller currently has no CORS configuration, so the browser will
block requests from `localhost:5173` to `localhost:8484`. Add this class to your
Spring Boot project (e.g. `src/main/java/com/example/demo/config/CorsConfig.java`):

```java
package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins("http://localhost:5173")
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS");
            }
        };
    }
}
```

Then restart the Spring Boot app.

## Known API limitations (from the backend as provided)

- There's no "un-complete" endpoint — once a task is marked done via `/donetask/{id}`,
  it can't be reverted from the UI (the checkbox becomes disabled after completion).
- Task text is passed as a URL path variable (`/addtask/{s}`, `/updatetask/{id}/{s}`),
  so it's URL-encoded on the frontend. Very long task text could hit URL length limits.
- `/progress` returns tasks where `date = CURDATE()`, i.e. tasks *created* today — it's
  used here to power the "My Day" view.

## Project structure

```
src/
  api.js                 → all fetch calls, one per backend endpoint
  App.jsx                → view state + data loading
  components/
    Sidebar.jsx
    Header.jsx
    TaskList.jsx
    TaskItem.jsx
    AddTaskBar.jsx
  index.css
```
https://roadmap.sh/projects/task-tracker
