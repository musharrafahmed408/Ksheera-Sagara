# Project Plan

Ksheera Sagara is a "Dairy Profit/Loss Calculator." It is a dedicated financial tool for the cow-owner. The farmer enters their "Milk Slip" data and their "Expense Data" (Feed bags, Vet visits). The app then shows a clear "Profit per Liter" and suggests how to reduce costs. It features Income Log, Expense Log, Profit Dashboard, and Cow-wise Analysis. Uses Room DB for storage and Pie Charts for analytics. Must generate Monthly Financial Summaries as PDF/Image. UI must be Material 3, clean, and focus on money metrics.

## Project Brief

# Ksheera Sagara: Project Brief

**Ksheera Sagara** (Ocean of Milk) is
 a dedicated dairy management and financial tool designed to empower dairy farmers by transforming "Milk Slip" data into actionable business insights. The
 app bridges the gap between raw production numbers and actual profitability, helping farmers manage their herd as a sustainable business.

### Features

*   **Income & Expense Ledger:** Record daily milk slip details (liters, fat/SNF, and earnings) alongside
 categorized farm expenditures like fodder, veterinary bills, and labor.
*   **Financial Health Dashboard:** A real-time visual
 summary of net profit (Income - Expenses) featuring vibrant Material 3 indicators (Green/Red) and a "Profit
 per Liter" metric.
*   **Multi-Cow Analytics:** Compare individual cow performance to identify high-yield animals and
 make data-driven decisions about herd optimization.
*   **Shareable Monthly Summaries:** Generate and export comprehensive financial reports as
 PDF or images to track long-term growth and share with stakeholders.

### High-Level Tech Stack
*   **Kotlin:**
 The core language for modern, safe, and concise Android development.
*   **Jetpack Compose:** A modern toolkit
 for building a vibrant, Material 3-compliant user interface with full edge-to-edge support.
*   **Jet
pack Navigation 3:** A state-driven navigation architecture that simplifies backstack management and supports complex app flows.
*   **Compose
 Material Adaptive:** Utilizes adaptive layout libraries to ensure a seamless user experience across various screen sizes (phones, foldables, and tablets
).
*   **Room Database:** Local data persistence for storing daily entries, allowing for offline access and long-term financial
 history.
*   **Kotlin Coroutines:** For handling asynchronous tasks, such as database operations and report generation, without
 blocking the UI.

## Implementation Steps

### Task_1_DataLayer: Define Room entities (Cow, Income, Expense), DAOs, and a Repository to manage dairy financial data.
- **Status:** COMPLETED
- **Updates:** The coder_agent has successfully implemented the data layer.
- **Acceptance Criteria:**
  - Room database initialized with Cow, Income, and Expense tables
  - Repository provides clean API for data operations
  - Project builds successfully

### Task_2_UI_Navigation: Setup Navigation 3 and build the Material 3 UI for the Dashboard and data entry screens (Income/Expense logs).
- **Status:** COMPLETED
- **Updates:** The coder_agent has successfully implemented the UI and Navigation.
- **Acceptance Criteria:**
  - Navigation 3 setup with Dashboard and entry routes
  - Dashboard displays financial overview (Income, Expense, Net Profit)
  - Entry screens allow saving data to Room DB
  - UI follows Material 3 guidelines and supports Edge-to-Edge

### Task_3_Analytics_Export: Implement Profit/Loss logic, Cow-wise analysis, and PDF/Image export for monthly financial summaries.
- **Status:** COMPLETED
- **Updates:** The coder_agent has successfully implemented analytics and export features.
- **Acceptance Criteria:**
  - Profit per Liter and Net Profit metrics accurately calculated
  - Cow-wise analysis screen shows comparative performance
  - Monthly summary can be exported as PDF or Image
  - Integrated analytics (e.g., Pie Charts) for visual summaries

### Task_4_Finalize_Verify: Refine UI themes with vibrant M3 colors, create an adaptive app icon, and perform a final verification run.
- **Status:** COMPLETED
- **Updates:** The coder_agent finished the final refinement.
The critic_agent has performed the final verification:
- App is stable with no crashes.
- All core features (Dashboard, Income/Expense entry, Analytics, Export) are functional and accurate.
- UI is vibrant Material 3 with full edge-to-edge support.
- Adaptive icon is correctly implemented.
- Sample data provided for a great first-run experience.
The app is ready for release.
- **Acceptance Criteria:**
  - Vibrant Material 3 color scheme implemented (Light/Dark)
  - Adaptive app icon matching 'Ksheera Sagara' theme created
  - Full Edge-to-Edge display verified
  - Final app builds pass, no crashes, and all features meet the brief
- **Duration:** N/A

