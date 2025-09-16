
-----

### `README.md`

# Unit Test Generator

The Unit Test Generator is a powerful web application that leverages the Gemini API to automatically generate unit tests for your code. By integrating with GitHub, it allows you to easily select files from your repositories and get instant, AI-generated test cases, streamlining your development workflow.

## ✨ Features

  * **GitHub OAuth2 Integration:** Securely log in using your GitHub account.
  * **Repository Browser:** Browse and select any repository from your GitHub account.
  * **File Selector:** Navigate through your repository's files and folders to choose the specific code file you want to test.
  * **AI-Powered Test Generation:** Uses the cutting-edge Gemini API to generate comprehensive and relevant unit tests based on your code snippet.
  * **Modern Technology Stack:** Built with a robust Spring Boot backend and a dynamic React frontend.

## 🚀 Technologies Used

**Backend:**

  * **Spring Boot:** The powerful Java framework for building robust, production-grade applications.
  * **Spring Security:** Handles all aspects of authentication and authorization, including GitHub OAuth.
  * **GitHub API:** Used to fetch the user's repositories and file contents.
  * **Gemini API:** The core AI engine for generating unit tests.
  * **Maven:** Dependency management and build tool.

**Frontend:**

  * **React:** A modern JavaScript library for building user interfaces.
  * **Vite:** A fast and lightweight build tool for modern web development.
  * **Material-UI (MUI):** A popular React UI library for creating a beautiful and responsive user interface.
  * **Axios:** A promise-based HTTP client for making API calls to the Spring Boot backend.

## 🏁 Getting Started

Follow these instructions to set up and run the project on your local machine.

### Prerequisites

  * **Java Development Kit (JDK) 21 or later**
  * **Node.js and npm** (comes with Node.js)
  * **Maven**
  * **A GitHub Account**
  * **A Gemini API Key**

### Backend Setup

1.  **Clone the repository:**

    ```bash
    git clone https://github.com/Piyushkharapkar/Unit_Test_Generator.git
    cd unit-test-generator
    ```

2.  **Create a GitHub OAuth App:**

      * Go to your GitHub **Developer settings -\> OAuth Apps**.
      * Click **New OAuth App**.
      * Set the **Application name** (e.g., `Unit Test Generator`).
      * Set the **Homepage URL** to `http://localhost:5173/login`.
      * Set the **Authorization callback URL** to `http://localhost:8083/login/oauth2/code/github`.
      * Click **Register application**. Note down your `Client ID` and `Client Secret`.

3.  **Get a Gemini API Key:**

      * Go to the [Google AI Studio](https://ai.google.dev/).
      * Create an API key for the Gemini API.

4.  **Configure Environment Variables:**

      * In the root of your project, create a file named `.env`.
      * Add your credentials to this file:

    <!-- end list -->

    ```
    GITHUB_CLIENT_ID=your_github_client_id
    GITHUB_CLIENT_SECRET=your_github_client_secret
    GEMINI_API_KEY=your_gemini_api_key
    ```

5.  **Run the Backend:**

      * Navigate to the backend directory: `cd [your-backend-folder-name]`
      * Run the application using Maven:
        ```bash
        mvn spring-boot:run
        ```
      * The backend will start on `http://localhost:8083`.

### Frontend Setup

1.  **Navigate to the frontend directory:**

    ```bash
    cd Unit_Test_Generator-UI
    ```

2.  **Install dependencies:**

    ```bash
    npm install
    ```

3.  **Run the Frontend:**

    ```bash
    npm run dev
    ```

      * The frontend will start on `http://localhost:5173`.

## 🎨 Usage

1.  Open your browser and go to `http://localhost:5173`.
2.  Click the "Login with GitHub" button.
3.  Authorize the application on GitHub.
4.  You will be redirected to the dashboard, where a list of your repositories will be loaded.
5.  Select a repository to see its files.
6.  Click on a file to view its content and generate unit tests using the Gemini API.
