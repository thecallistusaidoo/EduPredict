# EduPredict - Student Performance Prediction Web App

<div align="center">
  
[Report Bug](https://github.com/thecallistusaidoo/EduPrecit/issues) • [Request Feature](https://github.com/thecallistusaidoo/EduPrecit/issues)

</div>

---

## 📋 Table of Contents

- [About](#about)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Machine Learning Pipeline](#machine-learning-pipeline)
- [Getting Started](#getting-started)
- [Project Structure](#project-structure)
- [Contributing](#contributing)
- [Code Style Guidelines](#code-style-guidelines)
- [Deployment](#deployment)
- - [Support](#support)
- [License](#license)

---

## 🎯 About

This project is an AI-driven web application that allows schools, lecturers, and administrators to:

1. Upload a CSV file containing student records
2. Automatically clean & preprocess the dataset
3. Use a trained ML model to predict Pass/Fail outcomes
4. Display analytics such as:
  a. Pass/Fail distribution
  b. Average scores
  c. Model accuracy
  d. At-risk students
5. Visualize data using interactive charts & dashboards
6. Download prediction results as CSV
7. Search, filter, paginate results
8. View top 50 or first 25 predictions (configurable)

### Key Objectives

- Machine learning integration in Java (Weka)
- Spring Boot REST API development
- Real-time analytics and dashboards
- Clean frontend design for data-driven insights
- Integration of ML pipelines in full-stack applications

---

## ✨ Features

- **Machine Learning**:
  - Auto-selects the best model using cross-validation
  - Saves the model for future predictions
  - Measures accuracy, model name, and training size
  - Handles NaN / empty / malformed CSV values
- **Dashboard Analytics**:
  - Pass/Fail Pie Chart
  - Attendance distribution
  - Grade distribution
  - Test score distribution
  - At-Risk Students panel
  - Model Information card
- **Data Tools**:
  - CSV upload
  - CSV download of model predictions
  - Search by Student IDFilter by Pass/Fail
  - Pagination (shows 25 records at a time)
  - Live updating statistics

---

## 🛠 Tech Stack

### Backend

- **Java**
- **Spring Boot** 

### Machine Learning

- **Weka**

### Frontend

- **HTML**
- **JavaScript** 
- **Tailwind CSS 3.4.17**

### Visualization

- **Chart.js**

### Build Tool

- **Maven**

### Version Control

- **Git/GitHub**

---

## Machine Learning Pipeline
1. Load training.csv
2. Clean & normalize dataset
3. Convert to Weka Instances
4. Auto-select best classifier:
  - RandomForest
  - J48
  - NaiveBayes
  - SMO (SVM)
5. Train & cross-validate
6. Save model
7. Predict uploaded CSV

---

## 🚀 Getting Started

### Prerequisites

Before you begin, ensure you have the following installed:

- **Java**
- **Maven** 
- **Git** for version control

### Installation

1. Clone the repository

```bash
git clone https://github.com/thecallistusaidoo/EduPredict.git
cd studentperformance-web
```

2. Install Maven

```bash
mvn clean install
```

3. Run the server

```bash
mvn spring-boot:run
```

4. Backend runs at

```bash
http://localhost:8080
```

---

## 📁 Project Structure

```
student-performance-web/
│
├── data/
│   └── training.csv
│
├── models/
│   └── student-performance.model
│
├── src/main/java/com/studentperformance/studentperformance_web/
│   ├── controller/
│   │   └── PredictionController.java
│   ├── service/
│   │   └── MLService.java
│   ├── cleaner/
│   │   └── DataCleaner.java
│   ├── loader/
│   │   └── CSVLoaderUtil.java
│   ├── weka/
│   │   └── WekaConverter.java
│   ├── modelselection/
│   │   └── ModelSelector.java
│   ├── modelio/
│   │   └── ModelManager.java
│   ├── predictor/
│   │   └── StudentPredictor.java
│   └── model/
│       └── Student.java
│
├── frontend/
│   ├── index.html
│   ├── styles.css
│   └── app.js
│
└── README.md
```

---

## 🤝 Contributing

I welcome contributions from everyone! Here's how you can help:

### Contribution Workflow

1. **Fork the repository**

2. **Create a feature branch**
   ```bash
   git checkout -b feature/your-feature-name
   ```

3. **Make your changes**
   - Write clean, maintainable code
   - Follow the code style guidelines
   - Test your changes thoroughly

4. **Commit your changes**
   ```bash
   git commit -m "feat: add your feature description"
   ```

5. **Push to your branch**
   ```bash
   git push origin feature/your-feature-name
   ```

6. **Open a Pull Request**
   - Provide a clear description of your changes
   - Reference any related issues
   - Wait for code review and approval

### Commit Message Convention

Follow the [Conventional Commits](https://www.conventionalcommits.org/) specification:

- `feat:` - New feature
- `fix:` - Bug fix
- `docs:` - Documentation changes
- `style:` - Code style changes (formatting, etc.)
- `refactor:` - Code refactoring
- `test:` - Adding or updating tests
- `chore:` - Maintenance tasks

### Reporting Issues

Found a bug or have a feature request? Please [open an issue](https://github.com/thecallistusaidoo/EduPredict/issues) with:

- Clear title and description
- Steps to reproduce (for bugs)
- Expected vs actual behavior
- Screenshots (if applicable)
- Your environment details

---

## 💅 Code Style Guidelines

### JavaScript/React

- Use functional components with hooks
- Follow React best practices and patterns
- Use meaningful variable and function names
- Keep components small and focused
- Implement proper prop validation

### CSS/Tailwind

- Use Tailwind utility classes when possible
- Follow the custom color scheme (acses-green, acses-yellow)
- Maintain responsive design principles
- Keep custom CSS minimal

### File Organization

- One component per file
- Group related components in folders
- Use index files for cleaner imports
- Keep file names consistent (PascalCase for components)

---

## 📞 Support

For questions, issues, or suggestions:

- **GitHub Issues**: [Create an issue](https://github.com/thecalistusaidoo/EduPredict/issues)
- **Email**: callistusaidoo1@gmail.com

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 👥 Maintainer

This project is maintained by Callistus Lawrence Aidoo.

---

## 🙏 Acknowledgments

- Mr. Evans Obu

---

<div align="center">

**Made by Callistus Lawrence Aidoo**

[LinkedIn](www.linkedin.com/in/thecallistusaidoo) • [GitHub](https://github.com/ACSES-SRID)

</div>
