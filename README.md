# L1FU21 Programozás 5. Beadandó
# FileShare - Fájlmegosztó webalkalmazás
Ez a webalkalmazás egy egyszerű megvalósítása egy fájlmegosztó webalkalmazásnak (mint például MediaFire, MEGA). 
Az alkalmazásban lehetőség van fájlokat feltölteni, illetve megosztani más felhasználókkal.
A projekt alap szintű jogköröket használ (user, admin). Az admin ranggal rendelkező felhasználók látják az összes feltöltött fájlt, és joguk van eltávolítani őket.

# Oldalak

## Regisztrációs oldal

<img width="1919" height="961" alt="image" src="https://github.com/user-attachments/assets/03742ca7-1623-49d0-87c7-4d356798c70e" />

## Bejelentkezés

<img width="1919" height="962" alt="image" src="https://github.com/user-attachments/assets/9b16341a-34ea-43ad-b615-024234e3578e" />

## Főoldal

<img width="1919" height="962" alt="image" src="https://github.com/user-attachments/assets/d1cce04d-d651-4d0c-9b89-f4e18bd842fc" />

[Admin ranggal a fejléc kap egy extra "Admin felület" gombot]
<img width="1919" height="961" alt="image" src="https://github.com/user-attachments/assets/b217b121-e78a-46ab-81a1-101073fb5a2f" />

## Fájl feltöltő oldal

<img width="1919" height="961" alt="image" src="https://github.com/user-attachments/assets/bf821ccd-c9dc-4405-9df4-1521ada282e0" />

## Admin felület
Ez csak akkor jelenik meg, ha a felhasználó admin ranggal rendelkezik

<img width="1919" height="960" alt="image" src="https://github.com/user-attachments/assets/a02613a4-64f0-4678-b386-ee34a5280a3f" />

# Egyéb információk
Az alkalmazás alapbóL legenerál egy fiókot, amibe az "admin" felhasználónévvel és "admin123" jelszóval lehet bejelentkezni.
Ha valamilyen oknál fogva nem generálja le, a database/schema.sql fájlban megtalálható a generáló szkript.

# Használt eszközök

- Spring Boot
- Thymeleaf
- MySQL
