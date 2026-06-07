# 🎓 AI-Powered Student Placement Predictor

An intelligent placement prediction system built with Java Spring Boot and Weka ML library.

## 🚀 Features
- ✅ Student Registration and Login with JWT Authentication
- ✅ Marks and Skills Entry
- ✅ AI Placement Prediction using Weka Random Forest
- ✅ Skill Gap Analysis for different company tiers
- ✅ Learning Path Recommendations
- ✅ Beautiful Frontend UI

## 🛠️ Technologies Used
- **Backend:** Java, Spring Boot, Spring Security
- **Machine Learning:** Weka Library (Random Forest)
- **Database:** MySQL, Hibernate JPA
- **Frontend:** HTML, CSS, JavaScript
- **Authentication:** JWT Tokens
- **Build Tool:** Maven

## 📊 How it Works
1. Student registers and logs in
2. Enters CGPA, internships, projects and skills
3. AI model predicts placement probability
4. System shows skill gaps for target companies
5. Recommends courses for missing skills

## 🗄️ Database Tables
- users
- students
- skills
- required_skills
- courses
- placements

## ⚙️ How to Run
1. Install Java JDK 17
2. Install MySQL
3. Create database: `CREATE DATABASE placement_db;`
4. Update `application.properties` with your MySQL password
5. Run `ModelTrainer.java` to train ML model
6. Run `PredictorApplication.java`
7. Open `http://localhost:8080/login.html`

## 👩‍💻 Developer
**Manasa Kodi**
- GitHub: [Manasa-257](https://github.com/Manasa-257)
- Email: manasakodi75@gmail.com