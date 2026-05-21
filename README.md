# Mini projet Spring Boot - Gestion des habilitations (PostgreSQL)

Ce projet illustre un mini backend proche d'un besoin d'entreprise dans le domaine **gestion d'identité / habilitations**.

## Fonctionnalités 

- création d'un utilisateur
- consultation des utilisateurs
- attribution d'un rôle à un utilisateur
- désactivation d'un utilisateur
- authentification HTTP Basic
- base PostgreSQL

## Stack

- Java 17
- Spring Boot 3.5.13
- Spring Web
- Spring Data JPA
- Spring Security
- PostgreSQL
- Maven

## Préparer PostgreSQL

Créer une base :

```sql
CREATE DATABASE habilitationsdb;
```

Le projet lit la connexion depuis ces variables d'environnement :

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

Valeurs par défaut si rien n'est défini :

- `jdbc:postgresql://localhost:5432/habilitationsdb`
- `postgres`
- `postgres`

## Lancer dans VS Code (Windows)

Dans le terminal PowerShell de VS Code :

```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/habilitationsdb"
$env:DB_USERNAME="exemple_user"
$env:DB_PASSWORD="exemple_mot_de_passe"
mvn spring-boot:run
```

Dans l'invite de commandes (cmd) :

```cmd
set DB_URL=jdbc:postgresql://localhost:5432/habilitationsdb
set DB_USERNAME=exemple_user
set DB_PASSWORD=exemple_mot_de_passe
mvn spring-boot:run
```

L'application démarre par défaut sur :

```text
http://localhost:8080
```

## Comptes de test API

- admin / admin123
- analyste / analyste123

## Endpoints API

### 1. Lister les utilisateurs

```http
GET /api/users
```

### 2. Créer un utilisateur

```http
POST /api/users
Content-Type: application/json

{
  "username": "jean",
  "email": "jean@example.com"
}
```

### 3. Récupérer un utilisateur par id

```http
GET /api/users/1
```

### 4. Attribuer un rôle

```http
POST /api/users/1/roles
Content-Type: application/json

{
  "roleName": "ADMIN"
}
```

### 5. Désactiver un utilisateur

```http
PUT /api/users/1/disable
```

## Exemple avec curl

```bash
curl -u admin:admin123 http://localhost:8080/api/users
```

```bash
curl -u admin:admin123 -X POST http://localhost:8080/api/users -H "Content-Type: application/json" -d "{\"username\":\"jean\",\"email\":\"jean@example.com\"}"
```

## Ce que ce projet montre en entretien

- structure d'une application Spring Boot
- organisation controller / service / repository
- usage de JPA
- sécurité basique
- logique IAM simple
- persistance sur PostgreSQL
