# 🧠 Mine Sweeper - Software Engineering I Lab Project (2024-2025)



## 🎯 Project Goals

By the end of this project, you will have:

- Built a fully functional **Mine Sweeper** game with a graphical user interface.
- Applied essential **software engineering** principles including requirements management, versioning, and
  internationalization.
- Gained **hands-on experience** in software design, development, testing, and distribution.
- Delivered a formal **project presentation and defense** as part of your course evaluation.

---

## 🕹️ Features

The final Mine Sweeper application will:

- ✅ Display a classic **9x9 grid** for gameplay.
- 💣 Allow players to **customize the number of hidden bombs**.
- 👆 Let users **click to open cells** and **receive contextual feedback**.
- 💾 Support **saving and loading** game progress from a file.
- 🌐 Enable **language selection** for UI and user feedback.
- ℹ️ Provide **application info** (version, build date, and developers).
- 📦 Run as a **standalone application** with a graphical user interface.

---

## 🛠️ Software Engineering Aspects

Throughout development, this project will apply best practices from software engineering, including:

- **Configuration Management**: Versioning, dependency handling, build automation, and packaging.
- **Requirements Engineering**: Elicitation, analysis, specification, and tracking.
- **Software Design & Development**: Architecture, modularization, and coding standards.
- **Internationalization (i18n)**: Language support and localization.
- **User Interaction**: UX/UI design and responsiveness.

---

## 👥 Contributors

- **Michea Colautti**
- **Julian Cummaudo**
- **Ambra Giuse Graziano**

---

## 📁 Initial Project Structure

```text

── README.md
├── pom.xml
└── src
    └── main
        ├── java
        │   └── ch
        │       └── supsi
        │           └── minesweeper
        │               ├── Main.java
        │               ├── MainFx.java
        │               ├── controller
        │               │   ├── EventHandler.java
        │               │   └── GameController.java
        │               ├── model
        │               │   ├── AbstractModel.java
        │               │   ├── GameEventHandler.java
        │               │   ├── GameModel.java
        │               │   └── PlayerEventHandler.java
        │               └── view
        │                   ├── ControlledFxView.java
        │                   ├── ControlledView.java
        │                   ├── DataView.java
        │                   ├── GameBoardViewFxml.java
        │                   ├── MenuBarViewFxml.java
        │                   ├── UncontrolledFxView.java
        │                   ├── UncontrolledView.java
        │                   └── UserFeedbackViewFxml.java
        └── resources
            ├── gameboard.fxml
            ├── menubar.fxml
            └── userfeedbackbar.fxml


```

###  Note
Project cloned from SUPSI GitLab



