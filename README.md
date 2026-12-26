# 🐱 Британец: Дневник кота

Android-приложение для трекинга событий жизни британской короткошёрстной кошки.

## 🏗 Этап А: Каркас, тема, навигация (текущий)

### Что реализовано:
- ✅ Полная структура проекта (Clean Architecture + MVVM)
- ✅ Material 3 тема в палитре «британской голубой» (серо-голубой + медный акцент)
- ✅ Тёмная тема
- ✅ Нижняя навигация: Главная · Дневник · Статистика · Здоровье · Профиль
- ✅ FAB (кнопка «+») для быстрого добавления событий
- ✅ Room database с 7 таблицами (events, cat_profiles, members, weight, reminders, food_brands, food_templates)
- ✅ Domain models с sealed class EventDetails
- ✅ Hilt DI (DatabaseModule, NetworkModule, RepositoryModule)
- ✅ Repository pattern (EventRepository, CatProfileRepository)
- ✅ Пустые экраны с базовой структурой
- ✅ Локализация (ru + en)
- ✅ Launcher icon (силуэт британца)

### Структура экранов:
- **HomeScreen** — карточка кота, индикатор последнего кормления, быстрые плитки, лента событий дня
- **DiaryScreen** — дневник с группировкой по дням
- **StatisticsScreen** — графики и аналитика (placeholder)
- **HealthScreen** — вес, напоминания, здоровье (placeholder)
- **ProfileScreen** — профиль кота, участники, настройки (placeholder)

---

## 🚀 Инструкция по запуску

### Требования
- Android Studio Ladybug (2024.2.x) или новее
- JDK 17
- Android SDK 35
- Kotlin 2.0.20

### Шаги:

1. **Клонируйте проект** и откройте в Android Studio

2. **Настройте Firebase:**
   - Создайте проект в [Firebase Console](https://console.firebase.google.com)
   - Включите Authentication (Google + Email/Password)
   - Создайте Firestore Database (в режиме production)
   - Создайте Storage bucket
   - Скачайте `google-services.json` и замените placeholder в `app/google-services.json`

3. **Google Sign-In:**
   - В Firebase Console → Authentication → Sign-in method → включите Google
   - Добавьте SHA-1 fingerprint вашего debug/release keystore
   - Получите `Web client ID` и добавьте в `strings.xml` (или `local.properties`)

4. **Sync Gradle** — Android Studio автоматически подтянет зависимости

5. **Запустите** на эмуляторе (API 26+) или реальном устройстве

### Что нужно настроить вручную:
| Файл | Что сделать |
|------|------------|
| `app/google-services.json` | Заменить на реальный из Firebase Console |
| `AndroidManifest.xml` | Проверить `applicationId` совпадает с Firebase |
| Firestore Rules | Скопировать из документации (этап Г) |

---

## 📁 Структура проекта

```
app/src/main/java/com/britcat/diary/
├── App.kt                          # @HiltAndroidApp
├── di/                             # Hilt DI модули
│   ├── DatabaseModule.kt
│   ├── NetworkModule.kt
│   └── RepositoryModule.kt
├── data/
│   ├── local/
│   │   ├── AppDatabase.kt          # Room database
│   │   ├── dao/                    # DAOs (EventDao, CatProfileDao, ...)
│   │   └── entity/                 # Room entities
│   ├── mapper/                     # Entity ↔ Domain mappers
│   └── repository/                 # Repository implementations
├── domain/
│   ├── model/                      # Domain models (Event, CatProfile, ...)
│   └── repository/                 # Repository interfaces
├── ui/
│   ├── theme/                      # Material 3 тема (Color, Theme, Type, Shape)
│   ├── navigation/                 # Navigation Compose (NavGraph, Screen, BottomNavBar)
│   ├── home/                       # HomeScreen + ViewModel + UiState
│   ├── diary/                      # DiaryScreen
│   ├── statistics/                 # StatisticsScreen
│   ├── health/                     # HealthScreen
│   └── profile/                    # ProfileScreen
├── notifications/
│   └── FCMService.kt              # Firebase Messaging (placeholder)
└── util/
    ├── DateUtils.kt               # Утилиты для работы с датами
    └── IdGenerator.kt             # Генератор UUID
```

---

## 🎨 Дизайн-система

### Палитра «Британская голубая»:
| Роль | Светлая тема | Тёмная тема |
|------|-------------|-------------|
| Primary | #7C8DA6 (серо-голубой) | #A8B8D0 |
| Secondary | #3B4252 (графит) | #C8CDD6 |
| Tertiary (акцент) | #E0863B (медный) | #F0A050 |
| Background | #F5F3EF (кремовый) | #1A1D24 (графит) |
| Surface | #F5F3EF | #1A1D24 |

### Скругления: 8 → 12 → 16 → 20 → 28 dp
### Минимальная зона касания: 48 dp

---

## 📋 План этапов

| Этап | Описание | Статус |
|------|----------|--------|
| **А** | Каркас, тема, навигация, Hilt, Room | ✅ Готово |
| **Б** | События кормления и лотка, CRUD, FAB | ⏳ Следующий |
| **В** | Аналитика, графики Vico, инсайты, экспорт | 🔜 |
| **Г** | Auth, Firestore sync, WorkManager | 🔜 |
| **Д** | Приглашения, роли, участники | 🔜 |
| **Е** | Push, виджет, напоминания, вес, достижения | 🔜 |

---

## 🧪 Тестирование

Unit-тесты (Stage Б+):
- `GetStatisticsUseCaseTest`
- `GetInsightsUseCaseTest`
- `HomeViewModelTest`
- `EventViewModelTest`

UI-тесты (Stage Б+):
- `HomeScreenTest`
- `AddFeedingScreenTest`

---

## 📝 Лицензия

Приватный проект.
