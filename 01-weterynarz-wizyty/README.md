# ZPO Vet App

Prosta aplikacja Spring Boot do umawiania wizyt u weterynarza.

## Co działa

- Strona główna aplikacji.
- Dodawanie lekarzy.
- Wyświetlanie listy lekarzy.
- Umawianie wizyt.
- Wyświetlanie listy wizyt.
- Relacja: jedna wizyta należy do jednego lekarza.
- Sprawdzanie kolizji terminów wizyt.

## Najważniejszy algorytm

Algorytm znajduje się w klasie `VisitService`.

Aplikacja sprawdza, czy wybrany lekarz ma już wizytę w podanym przedziale czasu.

Kolizja występuje, gdy:

```text
istniejący początek < nowy koniec
i
istniejący koniec > nowy początek