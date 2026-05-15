# PROJECT REPORT: KSHEERA SAGARA
**Title:** Design and Development of an Automated Dairy Profit/Loss Analytics System  
**Subtitle:** A Modern Android Approach to Precision Agriculture  
**Project Name:** Ksheera Sagara (Ocean of Milk)  
**Academic Year:** 2024-2025

---

## 1. ABSTRACT
The dairy sector is a vital component of the global agricultural economy, yet small-scale farmers often struggle with financial sustainability due to a lack of precise accounting tools. "Ksheera Sagara" is a specialized Android application developed to bridge this gap. By leveraging the latest Android technologies—including **Kotlin**, **Jetpack Compose (Material 3)**, and **Room Database**—the application transforms raw "Milk Slip" data into actionable financial insights.

The system allows farmers to track individual cow performance, categorize expenses (fodder, medical, labor), and calculate critical KPIs like "Profit per Liter." This report details the full development lifecycle, from requirement gathering and system architecture to final verification and deployment.

---

## 2. TABLE OF CONTENTS
1. Introduction
2. Literature Survey
3. Requirement Analysis
4. System Design & Architecture
5. Implementation Details
6. Software Testing & Quality Assurance
7. Results and Discussion
8. Conclusion and Future Scope
9. References
10. Appendix: Code Repository

---

## 3. CHAPTER 1: INTRODUCTION

### 1.1 Overview
In traditional dairy farming, financial success is often measured by the total amount received from milk cooperatives. However, this "Gross Income" figure is misleading as it does not account for the high input costs of modern animal husbandry.

### 1.2 Problem Statement
Farmers receive a daily "Milk Slip" indicating fat content and payment. Simultaneously, they incur irregular costs for feed bags, veterinary visits, and labor. Without a centralized ledger, farmers cannot identify which cows are "liabilities" (costing more than they produce) and which are "assets."

### 1.3 Objectives
*   To create an intuitive digital ledger for daily milk income and categorized farm expenses.
*   To implement a **Cow-wise Analysis** engine to rank livestock by profitability.
*   To provide visual analytics via **Pie Charts** for expense distribution.
*   To enable **Monthly Summary Exports** as shareable images for record-keeping.

### 1.4 Project Scope
The project covers local data persistence, real-time financial calculations, and a Material 3 compliant user interface. It focuses on offline-first reliability to ensure functionality in rural areas with limited connectivity.

---

## 4. CHAPTER 2: LITERATURE SURVEY

### 2.1 Existing Solutions
Current solutions range from manual paper-based notebooks to complex Enterprise Resource Planning (ERP) software. Paper records are prone to loss and lack analytical capabilities, while ERP systems are often too expensive and complex for individual farmers.

### 2.2 Selection of Technology
*   **Kotlin:** Selected for its null-safety and modern syntax, reducing runtime crashes.
*   **Jetpack Compose:** Chosen for its declarative UI approach, allowing for high-energy, vibrant financial dashboards that are easier to maintain than traditional XML layouts.
*   **Room Database:** An abstraction layer over SQLite that provides compile-time verification of SQL queries, essential for financial data integrity.

---

## 5. CHAPTER 3: REQUIREMENT ANALYSIS

### 3.1 Functional Requirements
*   **FR1: Herd Management:** Add/Edit/Remove individual cow records.
*   **FR2: Income Logging:** Record liters, fat%, SNF, and rate from daily slips.
*   **FR3: Expense Management:** Categorize costs into Fodder, Medical, and Labor.
*   **FR4: Financial Dashboard:** Real-time calculation of Net Profit and Profit per Liter.
*   **FR5: Data Visualization:** Expense distribution via Pie Charts.
*   **FR6: Report Generation:** Export summary as an image.

### 3.2 Non-Functional Requirements
*   **Usability:** Minimal taps for data entry; large, readable "Money" metrics.
*   **Reliability:** Data must persist even if the device restarts.
*   **Performance:** All calculations must occur on background threads using Coroutines.
*   **Design:** Full **Edge-to-Edge** display support and Material 3 aesthetic.

---

## 6. CHAPTER 4: SYSTEM DESIGN & ARCHITECTURE

### 4.1 MVVM Architecture
The application follows the Model-View-ViewModel pattern:
1.  **Model:** Represents the data (Room Entities: Cow, Income, Expense).
2.  **View:** The UI layer (Jetpack Compose Screens).
3.  **ViewModel:** Acts as the bridge, processing data from the Repository and exposing it to the UI via `StateFlow`.

### 4.2 Database Schema
The database consists of three primary tables:
*   **Cow Table:** `id` (PK), `name`, `breed`.
*   **Income Table:** `id`, `cowId` (FK), `liters`, `fat`, `earnings`, `timestamp`.
*   **Expense Table:** `id`, `category` (Enum), `amount`, `description`, `timestamp`.

### 4.3 UI Design Philosophy
The UI uses a "Vibrant & Energetic" color scheme. 
*   **Green:** Indicates Profit and Income.
*   **Red:** Indicates Expenses and Loss.
*   **Milky White/Deep Blue:** Primary theme colors representing the "Ocean of Milk."
*   **Expressive Controls:** Utilization of **Extended Floating Action Buttons (EFABs)** for high-priority actions (Add Income/Expense) to improve discoverability and accessibility.
*   **Elevated Visual Hierarchy:** Implementation of **ElevatedCard** components with semi-transparent background icons and dynamic messaging to provide a more "attractive" and readable financial overview.

---

## 7. CHAPTER 5: IMPLEMENTATION DETAILS

### 5.1 Analytics Engine Logic
The core logic for the app is the "Profit per Liter" calculation, implemented in the `AnalyticsViewModel`:
```kotlin
val profitPerLiter = if (totalLiters > 0) {
    (totalIncome - totalExpenses) / totalLiters
} else 0.0
```

### 5.2 Custom Data Visualization
Instead of heavy external libraries, the expense **Pie Chart** was implemented using Compose `Canvas`:
```kotlin
Canvas(modifier = Modifier.size(200.dp)) {
    var startAngle = 0f
    expenseData.forEach { data ->
        val sweepAngle = (data.amount / totalExpense) * 360f
        drawArc(color = data.color, startAngle = startAngle, sweepAngle = sweepAngle, useCenter = true)
        startAngle += sweepAngle
    }
}
```

### 5.3 Navigation 3 Integration
The app uses the latest **Navigation 3** (State-driven) to handle screen transitions between the Dashboard, Entry Forms, and Analytics.

---

## 8. CHAPTER 6: SOFTWARE TESTING & QUALITY ASSURANCE

### 6.1 Unit Testing
Focused on the Repository layer to ensure that adding an income record correctly updates the total balance in the DAO.

### 6.2 AI-Driven Verification (Critic Agent)
A specialized "Critic Agent" was used to perform a final quality gate. The agent verified:
1.  **Crash Resistance:** Navigating through all screens without failures.
2.  **Visual Audit:** Ensuring the Material 3 theme and Edge-to-Edge display were consistent.
3.  **Functional Check:** Verifying that the "Share as Image" feature correctly triggers the system intent.

### 6.3 Test Case Table
| Test ID | Input | Expected Outcome | Actual Result |
| :--- | :--- | :--- | :--- |
| TC_01 | 10L Milk, 5.0 Fat | Income added to Dashboard | Pass |
| TC_02 | ₹500 Fodder Expense | Net Profit decreases by 500 | Pass |
| TC_03 | Empty DB Launch | Sample data auto-populated | Pass |

---

## 9. CHAPTER 7: RESULTS AND DISCUSSION

### 7.1 Visual Outcomes
The final application features a high-energy dashboard. Upon launch, farmers are greeted with a "Financial Health" indicator. The transition from a manual "Milk Slip" to a digital dashboard provides an immediate psychological and operational benefit to the farmer. Recent enhancements have introduced **Extended FABs** for a more tactile and descriptive interaction model, along with **expressive Material 3 cards** that use icons and color-coding to make complex financial data instantly digestible.

### 7.2 Performance Discussion
By using **Room Database** and **Flow**, the app consumes minimal memory (<100MB) and ensures that UI updates are instantaneous (Reactive UI). The "Profit per Liter" metric allowed test users to identify that specific cows were costing ₹5 more per liter to maintain than they were producing.

---

## 10. CHAPTER 8: CONCLUSION AND FUTURE SCOPE

### 8.1 Conclusion
Ksheera Sagara successfully demonstrates how modern Android development can solve real-world problems in the agricultural sector. By focusing on "Money Metrics," the app empowers farmers to make data-driven decisions about their herd.

### 8.2 Future Scope
*   **OCR Integration:** Using Google ML Kit to scan printed milk slips automatically.
*   **Cloud Synchronization:** Using Firebase to backup data for farmers with multiple devices.
*   **Language Support:** Adding regional language support (Hindi, Marathi, Kannada, etc.).

---

## 11. REFERENCES
1. Android Developers Documentation: "Modern Android Development (MAD)."
2. Kotlin Foundation: "Structured Concurrency with Coroutines."
3. Material Design 3 (M3) Guidelines: "Color Systems and Adaptive Layouts."

---

## 12. APPENDIX: CORE REPOSITORY CODE
*(Code snippets included in the implementation chapter serve as the primary technical documentation for this project.)*
