# 🚀 Instrukcja uruchomienia projektu PAM-ROOM Workshop

## Wymagania systemowe

- **Android Studio** Hedgehog (2023.1.1) lub nowszy
- **JDK** 17 lub nowszy
- **Android SDK** API 24+ (Android 7.0)
- **Kotlin** 1.9+

## Instalacja i uruchomienie

### Krok 1: Pobierz projekt
```bash
git clone <repository-url>

# Lub rozpakuj folder ZIP
```

### Krok 2: Otwórz w Android Studio
1. Uruchom **Android Studio**
2. Kliknij **"Open"** lub **"File → Open"**
3. Wybierz folder `android-room-workshop`
4. Poczekaj na synchronizację Gradle (może potrwać kilka minut przy pierwszym uruchomieniu)

### Krok 3: Skonfiguruj emulator/urządzenie
1. **Emulator**: Tools → AVD Manager → Create Virtual Device (API 24+)
2. **Urządzenie**: Podłącz przez USB z włączonym "USB Debugging"

### Krok 4: Uruchom aplikację
1. Kliknij zieloną strzałkę **"Run"** lub naciśnij **Shift+F10**
2. Wybierz urządzenie docelowe
3. Aplikacja się skompiluje i uruchomi

##  Rozwiązywanie problemów

### Problem: "android.useAndroidX property is not enabled"
**Rozwiązanie:**
1. ✅ Plik `gradle.properties` już zawiera `android.useAndroidX=true`
2. Jeśli nadal błąd: File → Invalidate Caches and Restart
3. Sprawdź czy Android Studio ma najnowszą wersję

### Problem: "Gradle sync failed"
**Rozwiązanie:**
1. File → Invalidate Caches and Restart
2. Sprawdź połączenie internetowe
3. Tools → SDK Manager → sprawdź czy masz najnowsze SDK

### Problem: "Cannot resolve symbol Room"
**Rozwiązanie:**
1. Sprawdź czy wszystkie TODO zostały uzupełnione
2. Build → Clean Project
3. Build → Rebuild Project

### Problem: "App keeps crashing"
**Rozwiązanie:**
1. Sprawdź Logcat (na dole Android Studio)
2. Upewnij się że implementacja w plikach zadań jest kompletna
3. Porównaj z plikami w folderze `rozwiazania/`

### Problem: "Gradle build too slow"
**Rozwiązanie:**
1. File → Settings → Build → Gradle → Offline work ✓
2. Dodaj w gradle.properties: `org.gradle.daemon=true`

## 📚 Struktura projektu

```
android-room-workshop/
├── app/src/main/java/com/example/roomworkshop/
│   ├── data/
│   │   ├── entity/Note.kt           # ✅ Gotowe
│   │   ├── dao/NoteDao.kt          # 📝 ZADANIE 1
│   │   └── database/AppDatabase.kt  # 📝 ZADANIE 1
│   ├── repository/NoteRepository.kt # ✅ Gotowe
│   └── ui/
│       ├── MainActivity.kt          # ✅ Gotowe
│       ├── NoteAdapter.kt           # ✅ Gotowe
│       └── NoteViewModel.kt         # 📝 ZADANIE 2
├── rozwiazania/                     # ✅ Pełne rozwiązania
└── README_ZADANIA.md               # 📖 Szczegółowe instrukcje
```

## 🎯 Zadania do wykonania

1. **Zadanie 1**: Uzupełnij `NoteDao.kt` i `AppDatabase.kt`
2. **Zadanie 2**: Uzupełnij `NoteViewModel.kt`

Szczegółowe instrukcje znajdziesz w pliku `README_ZADANIA.md`

## 🔧 Komendy Gradle (opcjonalnie)

```bash
# Kompilacja
./gradlew build

# Uruchomienie testów
./gradlew test

# Czyszczenie
./gradlew clean

# Install na urządzenie
./gradlew installDebug
```

## 📞 Wsparcie

W razie problemów:
1. Sprawdź plik `README_ZADANIA.md` - szczegółowe instrukcje
2. Zajrzyj do folderu `rozwiazania/` - kompletne rozwiązania
3. Zapytaj prowadzącego
4. Sprawdź Logcat w Android Studio

---
**Powodzenia z warsztatem! 🎉**
