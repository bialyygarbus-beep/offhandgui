# Offhand in GUI (Fabric, Minecraft 1.21.4, client-side)

STATUS: kod NIE byl jeszcze skompilowany ani przetestowany w grze.

## Budowanie
A) GitHub: wrzuc zawartosc folderu do nowego repozytorium (takze ukryty folder .github),
   zakladka Actions -> build, pobierz artefakt offhandgui-jar.
B) Lokalnie: JDK 21 i Gradle 8.11.1, w folderze projektu: gradle build
Wynik: build/libs/offhandgui-1.0.0.jar (nie plik z dopiskiem -sources).

## Instalacja
Zainstaluj Fabric Loader dla 1.21.4 i skopiuj JAR do folderu mods. Fabric API nie jest wymagane.

## Test
1. Ekwipunek/skrzynia, kursor poza slotem, F: zamiana przedmiotow w rekach.
2. Kursor nad slotem, F: zamiana slotu z druga reka (jak w zwyklej grze).
3. Tabliczka, F: zamiana, brak litery "f", okno zostaje otwarte.
4. Tabliczka, Shift+F wpisuje "F", Ctrl+F wpisuje "f".
5. Kowadlo / wyszukiwarka z aktywnym polem tekstowym: F wpisuje litere.
6. Po zamknieciu GUI stan rak sie zgadza.
