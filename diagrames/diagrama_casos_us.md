# Diagrama de Casos d'Ús — Gestió Bancària

## Descripció
El diagrama de casos d'ús mostra les interaccions principals entre els **actors** del sistema (Client i Empleat) i les funcionalitats del sistema bancari. Ens centrem en la gestió d'un compte corrent i els seus productes associats.

```mermaid
flowchart LR
    Client(["👤 Client"])
    Empleat(["👔 Empleat"])

    subgraph Sistema["Sistema de Gestió Bancària"]
        UC1["Consultar saldo del compte"]
        UC2["Ingressar diners"]
        UC3["Retirar diners"]
        UC4["Sol·licitar targeta de crèdit"]
        UC5["Consultar targetes de crèdit"]
        UC6["Contractar fons d'inversió"]
        UC7["Consultar cartera de valors"]
        UC8["Afegir valor a la cartera"]
        UC9["Obrir compte corrent"]
        UC10["Obrir compte a termini"]
        UC11["Consultar dades del client"]
        UC12["Modificar dades del client"]
        UC13["Gestionar empleats"]
        UC14["Gestionar sucursals"]
    end

    Client --> UC1
    Client --> UC2
    Client --> UC3
    Client --> UC4
    Client --> UC5
    Client --> UC6
    Client --> UC7

    Empleat --> UC9
    Empleat --> UC10
    Empleat --> UC11
    Empleat --> UC12
    Empleat --> UC13
    Empleat --> UC14
    Empleat --> UC8
    Empleat --> UC1
```

## Actors del Sistema

| Actor | Rol |
|---|---|
| **Client** | Persona titular de comptes i productes bancaris. Pot consultar i operar els seus productes. |
| **Empleat** | Treballador del banc. Gestiona els clients, comptes i productes. |

## Casos d'ús principals

| ID | Cas d'Ús | Actor | Descripció |
|---|---|---|---|
| UC1 | Consultar saldo | Client / Empleat | Visualitzar el saldo actual d'un compte |
| UC2 | Ingressar diners | Client | Afegir diners al compte corrent |
| UC3 | Retirar diners | Client | Retirar diners del compte corrent |
| UC4 | Sol·licitar targeta | Client | Demanar una nova targeta de crèdit |
| UC5 | Consultar targetes | Client | Veure les targetes associades al compte |
| UC6 | Contractar fons | Client | Contractar un fons d'inversió |
| UC7 | Consultar cartera | Client | Veure els valors de la cartera borsària |
| UC8 | Afegir valor | Empleat | Afegir un valor nou a la cartera |
| UC9 | Obrir compte corrent | Empleat | Crear un nou compte corrent per a un client |
| UC10 | Obrir compte a termini | Empleat | Crear un compte a termini fix |
| UC11 | Consultar dades client | Empleat | Visualitzar informació personal del client |
| UC12 | Modificar dades client | Empleat | Actualitzar les dades d'un client |
| UC13 | Gestionar empleats | Empleat | Alta/Baixa/Modificació d'empleats |
| UC14 | Gestionar sucursals | Empleat | Administrar les sucursals del banc |

> **Nota:** En UML estàndard, els actors es representen com a figures de pal (stick figures) i els casos d'ús com el·lipses dins del rectangle del sistema. Aquest diagrama Mermaid és equivalent semànticament i es pot convertir fàcilment amb draw.io.
