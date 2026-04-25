# 🦖 DinoQuiz — Quiz de Dinosaurios para Android

Una aplicación móvil Android interactiva de quiz sobre dinosaurios, desarrollada con **Kotlin** y **Jetpack Compose**, siguiendo la arquitectura **MVVM** y **Material Design 3**.

---

## 📱 Capturas de Pantalla

La app incluye 3 pantallas principales:
1. **Pantalla de Bienvenida** — Introducción con animaciones de entrada
2. **Pantalla del Quiz** — Preguntas con opciones, temporizador y barra de progreso
3. **Pantalla de Resultados** — Puntaje final con estadísticas y mensaje de desempeño

---

## 🏗️ Estructura del Proyecto

```
app/src/main/java/com/dinoquiz/app/
├── MainActivity.kt                  # Activity principal, punto de entrada
├── data/
│   ├── model/
│   │   └── Question.kt             # Data classes (Question, QuizState, AnswerState)
│   └── QuizRepository.kt           # Repositorio con 15 preguntas de dinosaurios
├── viewmodel/
│   └── QuizViewModel.kt            # ViewModel con lógica del quiz y temporizador
└── ui/
    ├── theme/
    │   ├── Color.kt                # Paleta de colores (naturaleza/dinosaurios)
    │   ├── Type.kt                 # Tipografía personalizada
    │   └── Theme.kt                # Tema Material 3 (claro/oscuro)
    ├── navigation/
    │   └── NavGraph.kt             # Navegación con transiciones animadas
    ├── screens/
    │   ├── WelcomeScreen.kt        # Pantalla de bienvenida
    │   ├── QuizScreen.kt           # Pantalla principal del quiz
    │   └── ResultScreen.kt         # Pantalla de resultados
    └── components/
        ├── AnswerOption.kt         # Componente de opción con animaciones
        └── QuizProgressBar.kt      # Barra de progreso y temporizador
```

---

## 🎯 Características

### Funcionalidad Principal
- ✅ 15 preguntas de opción múltiple sobre dinosaurios
- ✅ 4 opciones de respuesta por pregunta
- ✅ Feedback visual animado (verde = correcto, rojo = incorrecto)
- ✅ Explicación de la respuesta correcta después de responder
- ✅ Navegación fluida entre preguntas

### Sistema de Puntuación
- ✅ Puntaje acumulado en tiempo real
- ✅ Pantalla final con estadísticas detalladas
- ✅ Mensaje personalizado según desempeño
- ✅ Opción de reiniciar el quiz

### Diseño UI/UX
- ✅ Material Design 3
- ✅ Paleta de colores naturaleza/dinosaurios
- ✅ Animaciones suaves (transiciones, feedback, entrada)
- ✅ Botones grandes y amigables (mobile-first)
- ✅ Soporte para modo claro y oscuro
- ✅ Edge-to-edge display

### Plus
- ✅ Temporizador de 15 segundos por pregunta
- ✅ Barra de progreso del quiz
- ✅ Barra de temporizador con cambio de color
- ✅ Preguntas mezcladas aleatoriamente

### Arquitectura
- ✅ MVVM (Model-View-ViewModel)
- ✅ StateFlow para manejo reactivo del estado
- ✅ Separación clara de lógica y UI
- ✅ Navigation Compose con transiciones
- ✅ Código limpio y documentado

---

## 🚀 Instrucciones para Correr la App

### Requisitos
- **Android Studio** Hedgehog (2023.1.1) o superior
- **JDK** 17 o superior
- **Android SDK** 34
- **Dispositivo/Emulador** con Android 8.0 (API 26) o superior

### Pasos

1. **Clonar el repositorio:**
   ```bash
   git clone https://github.com/Owgod-Kraken/APP-QUIZ-.git
   ```

2. **Abrir en Android Studio:**
   - File → Open → Seleccionar la carpeta del proyecto
   - Esperar a que Gradle sincronice las dependencias

3. **Ejecutar la app:**
   - Seleccionar un dispositivo/emulador
   - Click en ▶️ Run 'app'
   - O usar: `./gradlew installDebug`

4. **Build APK:**
   ```bash
   ./gradlew assembleDebug
   ```
   El APK estará en: `app/build/outputs/apk/debug/app-debug.apk`

---

## 🛠️ Tecnologías Utilizadas

| Tecnología | Versión | Uso |
|---|---|---|
| Kotlin | 1.9.22 | Lenguaje principal |
| Jetpack Compose | BOM 2024.01 | UI declarativa |
| Material Design 3 | Latest | Componentes y tema |
| Navigation Compose | 2.7.6 | Navegación entre pantallas |
| ViewModel | 2.7.0 | Gestión de estado MVVM |
| StateFlow | Coroutines | Estado reactivo |
| Gradle KTS | 8.5 | Build system |

---

## 📦 Dependencias Principales

```kotlin
// Compose BOM (gestión unificada de versiones)
implementation(platform("androidx.compose:compose-bom:2024.01.00"))
implementation("androidx.compose.material3:material3")
implementation("androidx.compose.animation:animation")

// ViewModel + State
implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
implementation("androidx.lifecycle:lifecycle-runtime-compose:2.7.0")

// Navigation
implementation("androidx.navigation:navigation-compose:2.7.6")
```

---

## 🧠 Arquitectura MVVM

```
┌─────────────┐     ┌──────────────┐     ┌────────────────┐
│   UI Layer  │ ──→ │  ViewModel   │ ──→ │  Repository    │
│  (Compose)  │ ←── │  (StateFlow) │ ←── │  (Data Source) │
└─────────────┘     └──────────────┘     └────────────────┘
```

- **UI Layer**: Pantallas Compose que observan el estado
- **ViewModel**: Lógica del quiz, temporizador, y manejo de estado
- **Repository**: Fuente de datos (preguntas hardcoded)

---

## 📄 Licencia

Este proyecto es de uso educativo y libre.
