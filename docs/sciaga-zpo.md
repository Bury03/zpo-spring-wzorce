# Ściąga ZPO

## Najważniejszy schemat Spring Boot

1. Tworzę encję w pakiecie model.
2. Tworzę repozytorium w pakiecie epository.
3. Tworzę serwis w pakiecie service.
4. W serwisie piszę logikę biznesową.
5. Tworzę kontroler w pakiecie controller.
6. Tworzę widok HTML w esources/templates.
7. Testuję formularz i zapis do bazy.

## Rola poszczególnych warstw

### Model

Encja opisuje dane i tabelę w bazie.

Przykład: Doctor, Visit, Car, Reservation.

### Repository

Repository daje gotowe metody do pracy z bazą:

- indAll()
- indById()
- save()
- deleteById()

### Service

Service zawiera logikę aplikacji.

To tutaj powinien być algorytm punktowany na zaliczeniu.

### Controller

Controller obsługuje adresy stron i formularze.

### Templates

Pliki HTML pokazują dane i wysyłają formularze.

## Algorytm kolizji terminów

Kolizja terminów występuje, gdy:

istniejący start < nowy koniec

oraz

istniejący koniec > nowy start

Ten schemat pasuje do wizyt, rezerwacji sal, wypożyczalni aut, hoteli i innych systemów rezerwacyjnych.
