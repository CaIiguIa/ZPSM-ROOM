# Szczegółowe instrukcje do zadań

## **ZADANIE 1: Zbuduj Room (15 minut)**

### **Krok 1: Uzupełnij NoteDao.kt**

Otwórz plik: `app/src/main/java/com/example/roomworkshop/data/dao/NoteDao.kt`

**Co należy zrobić:**

1. **Dodaj metodę `getAllNotes()`**
   ```kotlin
   @Query("SELECT ...")
   fun getAllNotes(): Flow<List<Note>>
   ```

2. **Dodaj metodę `insert()`**
   ```kotlin
   @Insert
   suspend fun insert(note: Note)
   ```

3. **Dodaj metodę `delete()`**
   ```kotlin
   @Delete
   suspend fun delete(note: Note)
   ```

**Wskazówki:**
- `@Query` wymaga zapytania SQL w cudzysłowie
- `Flow<List<Note>>` automatycznie emituje zmiany
- `suspend fun` można wywołać tylko w coroutine
- `@Insert` i `@Delete` generują SQL automatycznie

### **Krok 2: Uzupełnij AppDatabase.kt**

Otwórz plik: `app/src/main/java/com/example/roomworkshop/data/database/AppDatabase.kt`

**Co należy zrobić:**

1. **Dodaj adnotację @Database**
   ```kotlin
   @Database(
       entities = [Note::class],
       version = 1,
       exportSchema = false
   )
   ```

2. **Dodaj metodę noteDao()**
   ```kotlin
   abstract fun noteDao(): NoteDao
   ```

3. **Uzupełnij metodę getDatabase()**
   ```kotlin
   return INSTANCE ?: synchronized(this) {
       val instance = Room.databaseBuilder(
           context.applicationContext,
           AppDatabase::class.java,
           "note_database"
       ).build()
       INSTANCE = instance
       instance
   }
   ```

**Wskazówki:**
- `entities = [Note::class]` mówi które tabele mamy w bazie
- `version = 1` to wersja schematu bazy danych
- `Room.databaseBuilder()` tworzy rzeczywistą implementację

### **Sprawdź czy Zadanie 1 działa:**

1. Kliknij "Build" → "Make Project"
2. Nie powinno być błędów kompilacji
3. Jeśli są błędy - sprawdź składnię i importy

---

## **ZADANIE 2: Obserwuj zmiany (15 minut)**

### **Krok 1: Uzupełnij NoteViewModel.kt**

Otwórz plik: `app/src/main/java/com/example/roomworkshop/ui/NoteViewModel.kt`

**Co należy zrobić:**

1. **Uzupełnij blok `init`**
   ```kotlin
   init {
       viewModelScope.launch {
           repository.getAllNotes().collect { notesList ->
               _notes.value = notesList
           }
       }
   }
   ```

2. **Uzupełnij metodę `addNote()`**
   ```kotlin
   fun addNote(text: String) {
       if (text.isBlank()) return
       
       viewModelScope.launch {
           _isLoading.value = true
           repository.insert(Note(text = text))
           _isLoading.value = false
       }
   }
   ```

3. **Uzupełnij metodę `deleteNote()`**
   ```kotlin
   fun deleteNote(note: Note) {
       viewModelScope.launch {
           repository.delete(note)
       }
   }
   ```

**Wskazówki:**
- `viewModelScope.launch { }` uruchamia coroutine
- `collect { }` odbiera każdą emisję z Flow
- `_notes.value =` aktualizuje LiveData
- Flow automatycznie emituje gdy dane się zmienią

### **Sprawdź czy Zadanie 2 działa:**

1. Uruchom aplikację na emulatorze/urządzeniu
2. Spróbuj dodać notatkę
3. Sprawdź czy notatka pojawia się na liście
4. Spróbuj usunąć notatkę
5. Restart aplikacji - notatki powinny być zachowane

---

## **Jak uruchomić aplikację:**

1. **Otwórz Android Studio**
2. **File → Open** → wybierz folder `android-room-workshop`
3. **Poczekaj na sync Gradle** (pasek postępu na dole)
4. **Podłącz urządzenie lub uruchom emulator**
5. **Kliknij zieloną strzałkę (Run)**

---

## **Rozwiązywanie problemów:**

### **Problem: "Unresolved reference"**
**Rozwiązanie:** Sprawdź importy na górze pliku. Użyj Alt+Enter na czerwonym kodzie.

### **Problem: "Cannot access database on the main thread"**
**Rozwiązanie:** Sprawdź czy używasz `suspend fun` i `viewModelScope.launch { }`

### **Problem: "Missing @Query annotation"**
**Rozwiązanie:** Sprawdź składnię adnotacji @Query("SELECT ...")

### **Problem: Aplikacja się crashuje**
**Rozwiązanie:** 
1. Sprawdź Logcat w Android Studio
2. Upewnij się że wszystkie TODO zostały uzupełnione
3. Porównaj z plikami rozwiązań w folderze `rozwiazania/`
