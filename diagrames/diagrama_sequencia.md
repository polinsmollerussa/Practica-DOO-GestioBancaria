# Diagrama de Seqüència — Contractar Fons d'Inversió

## Descripció
El diagrama de seqüència mostra l'ordre temporal dels missatges entre objectes quan un **Client** vol contractar un **Fons d'Inversió** des del seu compte corrent. Intervenen: el Client, l'Empleat, el CompteCorrent i el FonsInversio.

```mermaid
sequenceDiagram
    actor C as Client
    actor E as Empleat
    participant CC as CompteCorrent
    participant FI as FonsInversio

    C->>E: Sol·licita contractar Fons d'Inversió
    E->>CC: getClient() — verifica titular
    CC-->>E: retorna dades del Client
    E->>CC: getSaldo() — comprova saldo disponible
    CC-->>E: retorna saldo actual

    alt Saldo suficient
        E->>FI: new FonsInversio(nom, import, rendibilitat, dataObertura, dataVenciment)
        FI-->>E: Objecte FonsInversio creat
        E->>CC: afegirFonsInversio(FonsInversio)
        CC-->>E: Fons afegit correctament
        E-->>C: Confirmació de contractació
    else Saldo insuficient
        E-->>C: Error: saldo insuficient
    end
```

## Explicació del Flux

1. **El Client** sol·licita a l'**Empleat** contractar un fons d'inversió indicant l'import i el fons desitjat.
2. **L'Empleat** consulta al **CompteCorrent** les dades del titular per validar la identitat.
3. **L'Empleat** consulta el saldo disponible del compte.
4. Si hi ha saldo suficient:
   - Es crea un nou objecte **FonsInversio** amb els paràmetres indicats.
   - S'associa el fons al compte corrent amb `afegirFonsInversio()`.
   - Es confirma la contractació al client.
5. Si el saldo és insuficient, s'informa al client de l'error.

## Notes UML
- Les **línies de vida** (lifelines) representen els objectes participants al llarg del temps.
- Les **fletxes sòlides** (`->>`) representen crides de missatge (invocació de mètodes).
- Les **fletxes discontínues** (`-->>`) representen respostes/retorns de valors.
- El bloc **alt/else** representa una condició alternativa (equivalent a un `if/else`).
