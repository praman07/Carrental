# FastRentals - Premium Luxury Car Rental System

FastRentals is a robust, object-oriented Car Rental System built entirely in native Java Swing. Designed as a college project, it pushes the boundaries of native Java UI by implementing a stunning dark-mode aesthetic with liquid Glassmorphism panels, pixel-perfect vector icons, and responsive layouts.

## 🌟 Key Features
- **Insanely Great UI**: Pure vanilla Java Swing transformed into a modern, Dribbble-inspired dark mode experience.
- **Dynamic Glassmorphism**: Cards and form panels react to mouse hovers with realistic liquid glass lighting effects.
- **Robust Security**: Returning a vehicle requires dual-factor authentication (Vehicle ID + the Renter's specific Driving License).
- **Realistic Billing**: Simulates real-world checkout invoices by generating dynamic late penalty fees (50% bump for late days) directly on a monospaced digital receipt.
- **Bulletproof Architecture**: Built strictly on OOP principles (Model-View-Controller architecture) with zero external dependencies.

---

## ⚙️ Prerequisites & Installation

To run this project, you will only need the **Java Development Kit (JDK)**. No heavy build systems like Maven or Gradle are required.

### 1. Install Java (JDK)
Ensure you have JDK 8 or higher installed on your system. 
You can download it from [Oracle](https://www.oracle.com/java/technologies/downloads/) or [Adoptium](https://adoptium.net/).

### 2. Verify Your Installation
Open your Command Prompt or Terminal and run the following commands to check if Java is correctly installed and added to your system environment Path:

```bash
java -version
```
*You should see an output similar to: `java version "17.0.2"`*

```bash
javac -version
```
*You should see an output similar to: `javac 17.0.2`*

---

## 🚀 How to Compile and Run

Because this project uses multiple custom packages (`models`, `services`, `ui`), you cannot just run the main file by itself. You must compile the entire source code tree together.

### Step 1: Open Your Terminal
Navigate to the `src` directory of the project.
```bash
cd path/to/Carrental/src
```

### Step 2: Compile the Entire Project
Run the Java compiler to compile the `Main.java` file along with all the supporting models, services, and UI packages.
```bash
javac -d . *.java models/*.java services/*.java ui/*.java
```
*(Note: If you are using PowerShell on Windows, use backslashes `\` instead of `/`)*

### Step 3: Launch the Application
Once compilation finishes successfully (with no errors), launch the app by running the main entry point:
```bash
java Main
```

---

## 📸 Usage Guide
1. **Vehicle Fleet**: Click over the available luxury vehicles. Hovering over them reveals hardware specs rendered with custom mathematical Java Graphic Vectors.
2. **Rent A Car**: Click on any available car card to auto-fill the Rental Form. Provide the required realistic data (including Driving License).
3. **Manage Returns**: To check a car back into the system, you must provide both the exact **Vehicle ID** AND the renter's authentic **Driving License**. Inputting the "Actual Days Kept" will trigger the system to dynamically compute late fees if applicable, and generate a final digital checkout invoice.

---
*Built from the ground up for academic excellence and visual superiority.*
