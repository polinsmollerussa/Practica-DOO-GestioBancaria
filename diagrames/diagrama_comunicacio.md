# Diagrama de Comunicació — Afegir Targeta de Crèdit a un Compte Corrent

## Descripció
El diagrama de comunicació (també anomenat **diagrama de col·laboració** en UML 1.x) mostra les **relacions estructurals** entre els objectes i la **numeració seqüencial** dels missatges intercanviats. A diferència del diagrama de seqüència, aquí s'emfatitza qui envia missatges a qui (topologia de la comunicació), no el temps.

> **Nota sobre l'eina:** Mermaid no suporta diagrames de comunicació UML nativament. A continuació es presenta la representació textual del diagrama i la seva descripció completa per poder-lo dibuixar amb **draw.io** o **PlantUML**.

---

## Representació Textual dels Missatges

**Escenari:** Un Empleat afegeix una nova TargetaCredit al CompteCorrent d'un Client.

**Objectes participants:**
- `:Empleat` (e)
- `:Client` (c)
- `:CompteCorrent` (cc)
- `:TargetaCredit` (tc)

**Flux de missatges numerats:**

```
1. e → cc : getClient()
   └─ 1.1 cc → c : (retorna dades del Client)

2. e → tc : new TargetaCredit(tipus, numero, titular, dataCaducitat)
   └─ (crea l'objecte TargetaCredit)

3. e → cc : afegirTargeta(tc)
   └─ 3.1 cc → tc : (emmagatzema la referència a la llista de targetes)

4. cc → e : (confirmació: targeta afegida correctament)
```

---

## Diagrama Visual (per a draw.io)

Per dibuixar-lo manualment a **draw.io**:

1. Crea 4 rectangles amb els noms:
   - `e : Empleat`
   - `c : Client`
   - `cc : CompteCorrent`
   - `tc : TargetaCredit`
2. Connecta'ls amb línies (no fletxes dirigides — en comunicació les línies representen els canals de comunicació).
3. Afegeix **etiquetes** a les línies amb la numeració i el nom del missatge:
   - Línia `e ↔ cc`: etiqueta `1: getClient()` i `3: afegirTargeta(tc)` i `4: confirmació`
   - Línia `cc ↔ c`: etiqueta `1.1: retorna dades`
   - Línia `e ↔ tc`: etiqueta `2: new TargetaCredit(...)`
   - Línia `cc ↔ tc`: etiqueta `3.1: emmagatzemar`

---

## Diferències respecte el Diagrama de Seqüència

| Característica | Diagrama de Seqüència | Diagrama de Comunicació |
|---|---|---|
| **Èmfasi** | Ordre temporal dels missatges | Relacions estructurals i canals |
| **Representació del temps** | Eix vertical (de dalt a baix) | Numeració dels missatges |
| **Topologia** | Lineal (objectes en columnes) | Lliure (objectes posicionats) |
| **Utilitat** | Entendre el flux pas a pas | Entendre qui es comunica amb qui |

---

## Equivalent PlantUML

```
@startuml
object "e : Empleat" as e
object "c : Client" as c
object "cc : CompteCorrent" as cc
object "tc : TargetaCredit" as tc

e --> cc : 1: getClient()
cc --> c : 1.1: retorna dades
e --> tc : 2: new TargetaCredit(...)
e --> cc : 3: afegirTargeta(tc)
cc --> tc : 3.1: emmagatzemar referència
cc --> e : 4: confirmació
@enduml
```
