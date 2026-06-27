# Ściąga ZPO

## Najważniejszy schemat Spring Boot

1. Tworzę encję w pakiecie model.
2. Tworzę repozytorium w pakiecie 
epository.
3. Tworzę serwis w pakiecie service.
4. W serwisie piszę logikę biznesową.
5. Tworzę kontroler w pakiecie controller.
6. Tworzę widok HTML w 
esources/templates.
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

## Elementy punktowane na zaliczeniu

### Baza danych

Tworzę encje w pakiecie `model`.

Przykład:

* `Doctor`
* `Visit`

Relacje zapisuję przez adnotacje JPA, np.:

```java
@ManyToOne
private Doctor doctor;
```

### UI

Widoki HTML tworzę w folderze:

```text
src/main/resources/templates
```

Kontrolery HTML oznaczam przez:

```java
@Controller
```

### Algorytm backendowy

Algorytm powinien być w klasie z pakietu `service`.

Przykład:

```text
VisitService sprawdza kolizję terminów wizyt.
```

Nie powinno się pisać ważnej logiki tylko w HTML-u albo JavaScripcie.

### REST API

REST controller oznaczam przez:

```java
@RestController
```

Przykład endpointów:

```text
GET /api/visits
POST /api/visits
```

### Swagger

Swagger działa pod adresem:

```text
/swagger-ui/index.html
```

### Testy

Testuję głównie algorytm z serwisu.

Przykład:

```text
VisitServiceTest sprawdza, czy aplikacja blokuje wizytę kolidującą z inną wizytą.
```

### Security

Spring Security konfiguruję w klasie `SecurityConfig`.

Typowy podział:

```text
/user/**  -> USER
/admin/** -> ADMIN
```

Użytkownik widzi swoje dane, a administrator widzi wszystko.

### Panel użytkownika i administratora

Panel użytkownika powinien zawierać funkcje dostępne dla zwykłego użytkownika.

Przykład:

```text
/user/panel
/user/visits
/user/visits/new
```

Panel administratora powinien zawierać funkcje administracyjne.

Przykład:

```text
/admin/panel
/admin/visits
/admin/doctors
```

Najważniejsza zasada:

```text
USER widzi swoje dane.
ADMIN widzi wszystkie dane.
```
