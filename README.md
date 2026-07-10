# 🍽️ MealMate

MealMate este o aplicație web dezvoltată cu **Spring Boot**, destinată gestionării rețetelor culinare și planurilor de masă. Aplicația permite utilizatorilor să organizeze rețete, ingrediente și categorii, precum și să creeze planuri de masă personalizate.

---

# 📌 Descriere

Scopul aplicației este de a ajuta utilizatorii să își organizeze mesele zilnice sau săptămânale într-un mod eficient și intuitiv.

Platforma oferă funcționalități pentru:

- administrarea rețetelor
- administrarea ingredientelor
- administrarea categoriilor
- gestionarea planurilor de masă
- gestionarea recenziilor
- autentificare și autorizare pe bază de roluri

---

# 🛠️ Tehnologii utilizate

- Java 21
- Spring Boot
- Spring MVC
- Spring Security
- Spring Data JPA
- Hibernate
- PostgreSQL
- Thymeleaf
- Bootstrap 5
- Maven
- SLF4J / Logback
- JUnit 5
- Mockito

---

# 🗄️ Modelul bazei de date

## Entități

- User
- Role
- Profile
- Recipe
- Ingredient
- Category
- MealPlan
- Review

## Relații

- User ↔ Profile (One-to-One)
- User → MealPlan (One-to-Many)
- Category → Recipe (One-to-Many)
- User → Review (One-to-Many)
- Recipe → Review (One-to-Many)
- User ↔ Role (Many-to-Many)
- Recipe ↔ Ingredient (Many-to-Many)
- MealPlan ↔ Recipe (Many-to-Many)

---

# 📊 ER Diagram

<img width="1536" height="1024" alt="571003872-bb803050-a891-4b93-82f9-82f7cb1cd9c2" src="https://github.com/user-attachments/assets/015193a1-1740-4234-b50c-5d32cec276d8" />


---

# ✨ Funcționalități

## Utilizator

- Înregistrare
- Autentificare / Delogare
- Vizualizare profil
- Gestionare profil
- Vizualizare rețete
- Căutare rețete
- Filtrare după categorie
- Filtrare după dificultate
- Filtrare după timp de preparare
- Vizualizare detalii rețetă
- Creare plan de masă
- Editare plan de masă
- Ștergere plan de masă
- Adăugare rețete în plan
- Adăugare recenzii
- Vizualizare recenzii

## Administrator

- CRUD Rețete
- CRUD Categorii
- CRUD Ingrediente
- Gestionare utilizatori
- Gestionare roluri
- Ștergere recenzii

---

# 🔐 Securitate

Aplicația utilizează **Spring Security** pentru:

- autentificare
- autorizare
- protecția rutelor
- roluri:
  - USER
  - ADMIN

---

# ✅ Validare

Sunt utilizate validări atât pe partea de backend, cât și în formularele Thymeleaf.

Exemple:

- câmpuri obligatorii
- lungime minimă/maximă
- email valid
- valori numerice valide

---

# 📄 Logging

Aplicația utilizează SLF4J / Logback pentru înregistrarea acțiunilor importante.

---

# 📑 Paginare și sortare

Sunt implementate:

- paginare
- sortare
- afișarea listelor într-o manieră eficientă

---

# 🧪 Testare

Proiectul conține teste unitare realizate folosind:

- JUnit 5
- Mockito

---

# ▶️ Rulare proiect

## Cerințe

- Java 21
- Maven
- PostgreSQL

## Clonare

```bash
git clone https://github.com/USERNAME/MealMate.git
```

## Configurare baza de date

Se creează o bază de date PostgreSQL.

Exemplu:

```
mealmate
```

Se configurează fișierul:

```
application.properties
```

## Pornire aplicație

```bash
mvn spring-boot:run
```

Aplicația va fi disponibilă la:

```
http://localhost:8080
```

---

# 📷 Capturi de ecran

Se recomandă adăugarea capturilor pentru:

- Home
- Login
- Recipes
- Categories
- Ingredients
- Meal Plans

---

# 👨‍💻 Autor

Proiect realizat în cadrul disciplinei **Advanced Web-Based Development**.
