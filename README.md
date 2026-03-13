# ⚡ QuizMaster — Spring Boot Quiz Web App

A clean, interactive multiple-choice quiz web application built with **Spring Boot + Thymeleaf**. No database required — all data is stored in-memory using Java collections.

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-green)
![No Database](https://img.shields.io/badge/Database-None-blue)

---

## ✨ Features

- ✅ Multiple-choice questions (4 options each)
- 🔀 Questions randomized every round
- 📊 Score + grade shown at the end
- 💡 Explanation for every answer
- 📱 Fully responsive UI
- 🗃️ Zero database — pure in-memory Java `List`

---

## 🚀 Quick Start

### Prerequisites
- Java 17+
- Maven 3.8+

### Run locally

```bash
# Clone the repo
git clone https://github.com/YOUR_USERNAME/quiz-app.git
cd quiz-app

# Run with Maven
./mvnw spring-boot:run

# OR build and run the JAR
./mvnw package
java -jar target/quiz-app-1.0.0.jar
```

Open your browser at **http://localhost:8080**

---

## 📁 Project Structure

```
quiz-app/
├── src/main/java/com/quiz/
│   ├── QuizApplication.java          # Entry point
│   ├── controller/
│   │   └── QuizController.java       # Routes: /, /quiz, /answer, /results
│   ├── model/
│   │   ├── Question.java             # Question data model
│   │   └── QuizSession.java          # In-memory session state
│   └── service/
│       └── QuestionService.java      # Question bank (edit here!)
├── src/main/resources/
│   ├── templates/
│   │   ├── home.html                 # Landing page
│   │   ├── quiz.html                 # Question page
│   │   └── results.html             # Score + review page
│   ├── static/
│   │   ├── css/style.css
│   │   └── js/app.js
│   └── application.properties
└── pom.xml
```

---

## ➕ Adding Your Own Questions

Open `QuestionService.java` and add to the `questionBank` list:

```java
new Question(
    13,                                          // unique ID
    "What is 2 + 2?",                           // question text
    Arrays.asList("3", "4", "5", "6"),          // 4 options
    1,                                           // correct answer index (0-based)
    "Basic arithmetic: 2 + 2 = 4."              // explanation shown at results
)
```

---

## ☁️ Deploy to Render (Free Hosting)

1. Push this repo to GitHub
2. Go to [render.com](https://render.com) → **New Web Service**
3. Connect your GitHub repo
4. Set:
   - **Runtime**: Java
   - **Build Command**: `./mvnw package -DskipTests`
   - **Start Command**: `java -jar target/quiz-app-1.0.0.jar`
5. Click **Deploy** — that's it!

---

## 📝 Notes

- Sessions reset when the server restarts (in-memory only by design)
- Default session timeout: 30 minutes
- Questions are shuffled using `Collections.shuffle()` each round
