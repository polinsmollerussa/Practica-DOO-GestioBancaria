# Diagrama d'Activitat — Retirada de Diners d'un Compte Corrent

## Descripció
El diagrama d'activitat mostra el flux de treball (workflow) de l'operació de **retirada de diners** d'un compte corrent. Inclou les decisions i camins alternatius possibles.

```mermaid
flowchart TD
    A([Inici]) --> B[Client demana retirada de diners]
    B --> C[Sistema comprova que el compte existeix]
    C --> D{El compte existeix?}

    D -- No --> E[Mostrar error: compte no trobat]
    E --> Z([Fi])

    D -- Sí --> F[Sistema obté el saldo actual]
    F --> G{Saldo >= Quantitat sol·licitada?}

    G -- No --> H[Mostrar error: saldo insuficient]
    H --> Z

    G -- Sí --> I[Descomptar la quantitat del saldo]
    I --> J[Registrar l'operació al sistema]
    J --> K[Mostrar confirmació al client]
    K --> L[Lliurar els diners al client]
    L --> Z

    style A fill:#4CAF50,color:#fff,stroke:#388E3C
    style Z fill:#F44336,color:#fff,stroke:#D32F2F
    style E fill:#FF9800,color:#fff,stroke:#F57C00
    style H fill:#FF9800,color:#fff,stroke:#F57C00
    style K fill:#2196F3,color:#fff,stroke:#1565C0
```

## Explicació del Flux

| Pas | Descripció |
|---|---|
| **Inici** | El client inicia la sol·licitud de retirada indicant l'import |
| **Verificació del compte** | El sistema comprova que el número de compte existeix a la base de dades |
| **Verificació de saldo** | Es comprova si el saldo actual és suficient per a la quantitat demanada |
| **Descomptar saldo** | Si tot és correcte, es crida `retirar(quantitat)` al CompteCorrent |
| **Registre** | L'operació queda registrada al sistema per auditoria |
| **Confirmació** | Es mostra un tiquet/confirmació al client |
| **Lliurament** | Es lliuren els diners físicament (caixers) o es confirma la transferència |

## Notes UML
- El **node inicial** (cercle negre) representa el punt d'inici del flux.
- El **node final** (cercle amb contorn) representa el punt d'acabament.
- Els **rombes de decisió** (`{}`) representen bifurcacions en el flux d'activitat.
- Les **accions** (rectangles) representen passos o tasques del procés.
