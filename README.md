#  Programowanie Aplikacji Mobilnych - Zadania z ROOM

## Jak uruchomić projekt

### Wymagania:
- Android Studio Hedgehog lub nowszy
- SDK API 24+ (Android 7.0)
- Kotlin 1.9+

### Kroki instalacji:

1. **Sklonuj/pobierz projekt**
   ```bash
   # Lub rozpakuj ZIP i otwórz w Android Studio
   ```

2. **Otwórz w Android Studio**
   - File → Open → wybierz folder `android-room-workshop`
   - Poczekaj na synchronizację Gradle

3. **Uruchom aplikację**
   - Podłącz urządzenie lub uruchom emulator
   - Kliknij "Run" (zielona strzałka)

## Struktura zadań

### **Zadanie 1: Zbuduj Room** (15 min)
**Cel**: Uzupełnij podstawowe komponenty Room

**Pliki do edycji:**
- `NoteDao.kt` - uzupełnij metody DAO
- `AppDatabase.kt` - skonfiguruj bazę danych
- `Note.kt` - sprawdź entity (częściowo gotowe)

**Co należy zrobić:**
- Dodać metody do obsługi danych w DAO
- Skonfigurować Room Database
- Zrozumieć relacje Entity-DAO-Database

### **Zadanie 2: Obserwuj zmiany** (15 min)
**Cel**: Zaimplementuj obserwację danych z użyciem Flow

**Pliki do edycji:**
- `NoteViewModel.kt` - połącz UI z bazą danych

**Co należy zrobić:**
- Skonfigurować obserwację Flow w ViewModelu
- Zrozumieć jak działa reaktywność w Room

## Struktura plików

```
android-room-workshop/
├── app/
│   ├── src/main/java/com/example/roomworkshop/
│   │   ├── data/
│   │   │   ├── entity/Note.kt                 # ✅ Gotowe (Entity)
│   │   │   ├── dao/NoteDao.kt                 # 📝 Zadanie 1
│   │   │   └── database/AppDatabase.kt        # 📝 Zadanie 1
│   │   ├── repository/NoteRepository.kt       # ✅ Gotowe
│   │   ├── ui/
│   │   │   ├── MainActivity.kt                # ✅ Gotowe
│   │   │   ├── NoteAdapter.kt                 # ✅ Gotowe
│   │   │   └── NoteViewModel.kt               # 📝 Zadanie 2
│   │   └── di/DatabaseModule.kt               # ✅ Gotowe
│   └── src/main/res/layout/
│       ├── activity_main.xml                  # ✅ Gotowe
│       └── item_note.xml                      # ✅ Gotowe
├── rozwiazania/                               # ✅ Pełne rozwiązania
│   ├── NoteDao_ROZWIAZANIE.kt
│   ├── AppDatabase_ROZWIAZANIE.kt
│   └── NoteViewModel_ROZWIAZANIE.kt
└── README_ZADANIA.md                          # 📖 Szczegółowe instrukcje
```

## Technologie użyte w projekcie

- **Room** - ORM dla SQLite
- **Coroutines + Flow** - asynchroniczność i reaktywność
- **RxJava** - alternatywne podejście reaktywne
- **ViewModel + LiveData** - zarządzanie stanem UI
- **Material Design** - nowoczesny interfejs

## Dodatkowe materiały

Po skończeniu zadań warto przeczytać:
- [Room documentation](https://developer.android.com/training/data-storage/room)
- [Kotlin Coroutines guide](https://kotlinlang.org/docs/coroutines-guide.html)
- [RxJava wiki](https://github.com/ReactiveX/RxJava/wiki)

## Rozwiązywanie problemów

**Problem**: Aplikacja się nie kompiluje
**Rozwiązanie**: Sprawdź czy wszystkie TODO zostały uzupełnione

**Problem**: Baza danych nie działa
**Rozwiązanie**: Sprawdź konfigurację w AppDatabase.kt

**Problem**: UI się nie odświeża
**Rozwiązanie**: Sprawdź czy Flow jest poprawnie obserwowany w ViewModelu

