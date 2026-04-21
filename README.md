# Flashcard System

CSA311 Бие даалт №1 — Flashcard суралцах систем

## Ажиллуулах

```bash
# Build хийх
mvn package

# Ажиллуулах
java -jar target/flashcard-1.0-SNAPSHOT.jar cards.txt
java -jar target/flashcard-1.0-SNAPSHOT.jar cards.txt --order worst-first --repetitions 3
java -jar target/flashcard-1.0-SNAPSHOT.jar cards.txt --order recent-mistakes-first --invertCards
java -jar target/flashcard-1.0-SNAPSHOT.jar --help
```

## Cards файлын формат

`|` тэмдэгтээр асуулт болон хариултыг тусгаарлана:

```
What is 2+2? | 4
Capital of Mongolia | Ulaanbaatar
# Энэ мөр тайлбар
```

## Сонголтууд

| Сонголт | Тайлбар |
|---|---|
| `--help` | Тусламжийн мэдээлэл |
| `--order random` | Санамсаргүй дараалал (default) |
| `--order worst-first` | Хамгийн их алдсан карт эхэнд |
| `--order recent-mistakes-first` | Өмнөх тойрогт алдсан карт эхэнд |
| `--repetitions <n>` | Нэг картыг n удаа зөв хариулах шаардлага |
| `--invertCards` | Асуулт, хариултыг сольж харуулах |

## Амжилтууд

- 🏆 **SPEED** — 5 секундээс доош хугацаанд зөв хариуллаа
- 🏆 **CORRECT** — Тойрогт бүх картыг зөв хариуллаа
- 🏆 **REPEAT** — Нэг картад 5-аас олон удаа хариуллаа
- 🏆 **CONFIDENT** — Нэг картад 3-аас олон удаа зөв хариуллаа

## Файлын бүтэц

```
src/main/java/com/flashcard/
├── Main.java                      ← Командын мөрийн оролт
├── Card.java                      ← Нэг карт
├── CardOrganizer.java             ← Interface
├── RandomSorter.java
├── WorstFirstSorter.java
├── RecentMistakesFirstSorter.java
├── AchievementTracker.java
├── CardLoader.java                ← Файл уншигч
└── FlashcardApp.java              ← Үндсэн логик
```
