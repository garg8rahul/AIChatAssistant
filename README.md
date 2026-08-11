# 🤖 AI Chat Assistant

An AI-powered Android chat application built with modern Android development practices.  
The application provides a ChatGPT-like conversational interface and communicates with an AI backend through OpenRouter.

## 📱 Screenshots

### Chat Screen

![AI Chat Assistant](screenshots/chat_screen.png)

---

## ✨ Features

- 💬 AI-powered conversational chat
- 🎨 Modern Jetpack Compose UI
- 🔄 Loading / typing indicator
- ❌ Failed message handling
- 🔁 Retry failed messages
- ⏱️ Message timestamps
- 💾 Local chat history using Room Database
- 🌐 REST API communication using Retrofit
- 🔐 API key management using `local.properties`
- 🧩 Dependency Injection using Hilt
- ⚡ Kotlin Coroutines for asynchronous operations
- 🔄 State management using StateFlow
- 🏗️ Clean Architecture
- 📦 Repository pattern
- 🛡️ Error handling for network/server failures

---

## 🛠️ Tech Stack

| Technology | Usage |
|---|---|
| Kotlin | Primary programming language |
| Jetpack Compose | UI development |
| MVVM | Presentation architecture |
| Clean Architecture | Application architecture |
| Hilt | Dependency Injection |
| Coroutines | Asynchronous programming |
| StateFlow | UI state management |
| Retrofit | Network communication |
| Room | Local database |
| OpenRouter | AI API |
| Gson / Kotlin Serialization | JSON handling |

---

## 🏗️ Architecture

The project follows **Clean Architecture + MVVM**.

```text
                    ┌─────────────────────┐
                    │      Compose UI     │
                    │    ChatScreen       │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │     ViewModel       │
                    │   ChatViewModel     │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │   Domain Layer      │
                    │                     │
                    │  ChatRequest        │
                    │  ChatMessage        │
                    │  AIRepository       │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │     Data Layer      │
                    │                     │
                    │ AIRepositoryImpl    │
                    │ Retrofit API        │
                    │ Room Database       │
                    │ DAO / Entity        │
                    └──────────┬──────────┘
                               │
                 ┌─────────────┴─────────────┐
                 ▼                           ▼
        ┌─────────────────┐        ┌─────────────────┐
        │ OpenRouter API  │        │   Room Database │
        └─────────────────┘        └─────────────────┘

Layers
Presentation

Responsible for UI and UI state.

presentation/
├── MainActivity
├── ChatScreen
├── ChatUiState
├── ChatViewModel
└── components/
Domain

Contains business models and repository contracts.

domain/
├── model/
│   ├── ChatMessage
│   └── ChatRequest
└── repo/
    └── AIRepository
Data

Handles API and local database operations.

data/
├── local/
│   ├── dao/
│   ├── entity/
│   └── db/
├── remote/
│   ├── api/
│   ├── dto/
│   └── interceptor/
├── mapper/
└── repoImplementation/
🔄 Message Flow

When the user sends a message:

User
 │
 ▼
Compose UI
 │
 ▼
ChatViewModel
 │
 ▼
AIRepository
 │
 ├──────────────► Room
 │                  │
 │                  ▼
 │             Save message
 │
 ▼
Retrofit
 │
 ▼
OpenRouter API
 │
 ▼
AI Response
 │
 ▼
Repository
 │
 ├──────────────► Room
 │
 ▼
StateFlow
 │
 ▼
Compose UI
🔐 API Key Configuration

The API key is not stored in the source code.

The project reads the key from local.properties and exposes it through BuildConfig.

1. Add your API key to local.properties
GEMINI_API_KEY=YOUR_API_KEY

Do not commit local.properties to Git.

2. .gitignore

The project contains:

/local.properties

Therefore your API key remains local and is not uploaded to GitHub.

3. BuildConfig

The application accesses the key through:

BuildConfig.GEMINI_API_KEY
🚀 Getting Started
Clone the repository
git clone https://github.com/garg8rahul/AIChatAssistant.git
Open the project

Open the project in Android Studio.

Configure API key

Create/update:

local.properties

and add:

GEMINI_API_KEY=YOUR_API_KEY
Build and run

Sync Gradle and run the application on an emulator or physical Android device.

📂 Project Structure
AIChatAssistant
│
├── app
│   │
│   └── src/main/java/com/rahulgarg/aichatassistant
│       │
│       ├── data
│       │   ├── local
│       │   ├── remote
│       │   ├── mapper
│       │   └── repoImplementation
│       │
│       ├── di
│       │
│       ├── domain
│       │   ├── model
│       │   └── repo
│       │
│       ├── presentation
│       │   ├── ui
│       │   └── viewmodel
│       │
│       └── utils
│
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradle/
└── README.md
🧪 Error Handling

The application handles common API failures such as:

No internet connection
HTTP/server errors
Unexpected exceptions
Failed message state
Retry failed messages

Message states are represented using:

enum class MessageStatus {
    SENDING,
    SENT,
    FAILED
}
🎯 Future Improvements

Planned improvements include:

 Streaming AI responses
 Markdown rendering
 Code block support
 Copy message
 Share message
 Delete conversation
 Multiple conversations
 Conversation search
 Dark mode
 Voice input
 Text-to-speech
 Offline-first improvements
 Unit tests
 UI tests
 Pagination for conversations
 Better retry mechanism
 AI model selection
 RAG-based document Q&A
📚 What This Project Demonstrates

This project demonstrates practical usage of modern Android development concepts:

Kotlin
Jetpack Compose
MVVM
Clean Architecture
Hilt / Dependency Injection
Kotlin Coroutines
StateFlow
Retrofit
Room
Repository Pattern
DTO → Domain → Entity mapping
Error handling
UI state management
Secure API configuration
Git / GitHub workflow

👨‍💻 Author

Rahul Garg

Senior Android Developer

Technologies

Kotlin · Jetpack Compose · MVVM · Clean Architecture · Coroutines · Flow · Hilt · Retrofit · Room · AI

⭐ If you find this project useful

Feel free to explore the code and use it as a reference for modern Android development.


### One important correction

Your current README says:

```properties
GEMINI_API_KEY=YOUR_API_KEY

but the project communicates with OpenRouter.

If the actual key you're using is an OpenRouter API key, I strongly recommend changing the naming everywhere to:

OPENROUTER_API_KEY

and:

BuildConfig.OPENROUTER_API_KEY