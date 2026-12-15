=== Мод Swinline Slay 2026 (Minecraft 1.20.1 Forge) ===

Как собрать готовый .jar файл:
1. Установите JDK 17 (например, Adoptium Temurin 17).
2. Скачайте официальный Forge MDK для 1.20.1 с https://files.minecraftforge.net/
3. Распакуйте Forge MDK в любую папку и замените там папку `src` и файлы `build.gradle`, `settings.gradle`, `gradle.properties` файлами из этого архива.
4. Откройте терминал/командную строку в этой папке и выполните:
   Windows: gradlew.bat build
   Linux/macOS: ./gradlew build
5. Готовый мод появится в папке: build/libs/swinlineslay-1.20.1-1.0.0.jar
6. Скопируйте .jar в папку .minecraft/mods и запускайте Forge 1.20.1!

В игре:
- Откройте вкладку креатива «Swinline Slay 2026» или введите команду:
  /give @p swinlineslay:swinline_statuette
- Нажмите ПКМ, чтобы стрелять смешными какашками!
