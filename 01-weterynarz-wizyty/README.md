# System wizyt u weterynarza

Aplikacja Spring Boot przygotowana jako wzorzec pod zaliczenie z Zaawansowanego Programowania Obiektowego.

## Cel aplikacji

Aplikacja umożliwia umawianie wizyt u weterynarza. System sprawdza, czy wybrany lekarz nie ma już wizyty w podanym terminie.

## Co działa

* Dodawanie lekarzy.
* Wyświetlanie listy lekarzy.
* Umawianie wizyt.
* Wyświetlanie listy wizyt.
* Relacja: jedna wizyta należy do jednego lekarza.
* Algorytm wykrywania kolizji terminów.
* Test jednostkowy algorytmu.
* REST API do obsługi wizyt.
* Swagger UI do testowania endpointów.
* Spring Security.
* Rola użytkownika `USER`.
* Rola administratora `ADMIN`.
* Panel użytkownika.
* Panel administratora.
* Strona błędu braku dostępu.

## Konta testowe

### Użytkownik

Login:

```text
user
```

Hasło:

```text
user
```

Użytkownik może:

* wejść do panelu użytkownika,
* umówić swoją wizytę,
* zobaczyć swoje wizyty.

### Administrator

Login:

```text
admin
```

Hasło:

```text
admin
```

Administrator może:

* wejść do panelu administratora,
* zobaczyć wszystkie wizyty,
* zobaczyć wszystkich lekarzy,
* zarządzać lekarzami.

## Najważniejsze adresy

```text
/                         strona główna
/user/panel               panel użytkownika
/user/visits              moje wizyty
/user/visits/new          formularz umawiania wizyty użytkownika
/admin/panel              panel administratora
/admin/visits             wszystkie wizyty
/admin/doctors            wszyscy lekarze
/doctors                  zarządzanie lekarzami
/api/visits               REST API wizyt
/swagger-ui/index.html    Swagger UI
/h2-console               konsola H2
```

## Najważniejszy algorytm

Algorytm znajduje się w klasie `VisitService`.

Aplikacja sprawdza, czy wybrany lekarz ma już wizytę w podanym przedziale czasu.

Kolizja występuje, gdy:

```text
istniejący początek < nowy koniec
i
istniejący koniec > nowy początek
```

Przykład kolizji:

```text
Istniejąca wizyta: 10:00 - 10:30
Nowa wizyta:       10:15 - 10:45
```

Przykład bez kolizji:

```text
Istniejąca wizyta: 10:00 - 10:30
Nowa wizyta:       10:30 - 11:00
```

## Najważniejsze klasy

### Model

* `Doctor` - encja lekarza.
* `Visit` - encja wizyty.

### Repository

* `DoctorRepository` - dostęp do danych lekarzy.
* `VisitRepository` - dostęp do danych wizyt.

### Service

* `DoctorService` - logika związana z lekarzami.
* `VisitService` - logika związana z wizytami i sprawdzaniem kolizji.

### Controller HTML

* `HomeController` - strona główna i strona braku dostępu.
* `DoctorController` - widoki lekarzy.
* `VisitController` - ogólne widoki wizyt.
* `UserPanelController` - panel użytkownika.
* `AdminPanelController` - panel administratora.

### REST API

* `VisitRestController` - endpointy REST dla wizyt.
* `RestExceptionHandler` - obsługa błędów REST API.

### Security

* `SecurityConfig` - konfiguracja Spring Security, logowania i ról.

### Testy

* `VisitServiceTest` - test algorytmu kolizji terminów.

## Technologie

* Java 21
* Spring Boot
* Spring Web
* Thymeleaf
* Spring Data JPA
* H2 Database
* Spring Security
* Springdoc OpenAPI / Swagger
* JUnit
* Maven

## Jak uruchomić

W folderze aplikacji:

```powershell
.\mvnw.cmd spring-boot:run
```

Aplikacja działa pod adresem:

```text
http://localhost:8080
```

## Jak uruchomić testy

```powershell
.\mvnw.cmd test
```
