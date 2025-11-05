# How I Used Artificial Intelligence in This Project
## 1. Project Planning and Function Design

I used AI (ChatGPT) to help me organize and list all the necessary composable functions for this app. Each function’s role and interaction logic were clearly outlined by AI before I started coding, which helped me design a clean architecture for navigation and UI structure.

## 2. Debugging and UI Refinement

After implementing the main logic, I used AI to help debug several issues (for example, unresolved references and incorrect route setups).

## 3. Information and Content Generation

I used AI to research and compile real data for the app’s content — including Boston’s famous museums, parks, restaurants, and universities.

## 4. Navigation Logic and Stack Management

AI assisted me in understanding and refining Jetpack Compose navigation, including how to pass arguments using routes like navigate(route + "/{id}"), how to implement popUpTo() for stack control, and how to disable the back button after returning to the Home screen.

# Where AI Misunderstood Navigation Behavior

## 1. Incorrect Use of popUpTo
Initially, AI suggested adding popUpTo() when navigating from Categories to List, which caused the app to skip back directly to Home instead of returning to Categories.
I later corrected this by keeping normal forward navigation between pages and only using popUpTo(inclusive = true) when returning from Detail to Home.
