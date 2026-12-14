# HabitFlow - Android Application

HabitFlow is a fully featured Android application built using **Java** and **XML** for Android Application Development (Assignment 2). It helps users track daily habits, establish healthy routines, and monitor personal growth.

---

## 📱 Implemented Screens & Features

1. **Splash Screen** (`SplashActivity`)
   - Displays the app logo/name and subtitle.
   - Automatically navigates to the Login screen after a 5-second delay.
2. **Login Screen** (`LoginActivity`)
   - Allows users to sign in with email/username and password.
   - Includes validation for empty inputs and minimum password length.
   - Provides navigation links to Registration, Forgot Password, and Dashboard.
3. **Registration Screen** (`RegisterActivity`)
   - Collects user details (Name, Email, Password, Confirm Password).
   - Validates that passwords match and meet security requirements.
4. **Forgot Password Screen** (`ForgotPasswordActivity`)
   - Accepts email input and simulates sending password recovery instructions.
5. **Reset Password Screen** (`ResetPasswordActivity`)
   - Accepts a new password and confirmation with validation.
6. **Landing / Dashboard Screen** (`DashboardActivity`)
   - Displays main modules as interactive cards in a `GridLayout`: Habits, Goals, Analytics, Reminders, Settings, and Profile.
   - **Navigation Drawer**: Side menu (`DrawerLayout` & `NavigationView`) providing quick access to Dashboard, Daily Habits, Profile, and Logout.
   - **Option Menu**: Action bar menu with Search, Settings, and About dialog.
7. **Daily Habits Screen** (`HabitsActivity`)
   - Pre-populated list of good daily habits (Hydration, Meditation, Exercise, Reading, Sleep, Nutrition) with checkboxes.
   - **Popup Menu**: Quick action menu ("Options" button).
   - **Context Menu**: Long-click context menu on habit items (View Details, Share Habit, Set Reminder).
8. **Profile Screen** (`ProfileActivity`)
   - Displays user information and statistics using `LinearLayout`.
   - Includes a Logout option that clears the activity task stack and returns to Login.

---

## 🛠️ Mandatory Technical Requirements Met

- **Resources**: Uses default `strings.xml`, light theme `colors.xml`, and dark mode night-mode `colors.xml`.
- **Layouts Demonstrated**: `ConstraintLayout`, `GridLayout`, and `LinearLayout`.
- **Input Controls**: Appropriate `EditText` inputs (`textEmailAddress`, `textPassword`, `textPersonName`, `text`).
- **Event Handling & Validation**: Button click listeners and input validation across authentication and recovery screens.
- **Activity Navigation**: Explicit `Intent` navigation between all 8 activities.
- **Advanced UI (Menus)**: Navigation Drawer, Option Menu, Popup Menu, and Context Menu implemented.

---

## 🚀 Navigation Flow

```
Splash Screen (5s auto-launch) 
  ├──> Login Screen 
        ├──> Registration Screen ──> Dashboard
        ├──> Forgot Password Screen ──> Reset Password ──> Login
        └──> Dashboard Screen (via Login success)
              ├──> Navigation Drawer (Dashboard, Habits, Profile, Logout)
              ├──> Option Menu (Search, Settings, About)
              ├──> Daily Habits Module ──> Habits Screen (Popup & Context Menus)
              └──> Profile Screen ──> Logout (Clears stack -> Login)
```

---

## 📋 Build & Execution

- **Language**: Java + XML
- **IDE**: Android Studio
- **Build Status**: Verified successfully with Gradle (`app:assembleDebug`).
