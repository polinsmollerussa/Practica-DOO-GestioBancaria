# Explicació de la Pràctica: DOO — Gestió Bancària

## 1. Disseny Orientat a Objectes (DOO) — Anàlisi Gramatical (Mètode Booch)

### 1.1 Anàlisi de l'Enunciat

Aplicant el **mètode Booch** a l'enunciat de l'aplicació de gestió bancària:

#### Substantius → Classes / Atributs

| Substantiu | Rol |
|---|---|
| sistema | context general, no és classe |
| productes | classe abstracta → Compte, FonsInversio, CarteraValors |
| clients | **Classe: Client** |
| banc | context general |
| comptes bancaris | **Classe: Compte** (abstracta) |
| fons d'inversió | **Classe: FonsInversio** |
| carteres de valors | **Classe: CarteraValors** |
| número de compte | **Atribut** de Compte |
| data d'obertura | **Atribut** de Compte, FonsInversio |
| saldo | **Atribut** de Compte |
| tipus d'interès | **Atribut** de Compte |
| comptes corrents | **Classe: CompteCorrent** |
| comptes a termini | **Classe: CompteTermini** |
| targetes de crèdit | **Classe: TargetaCredit** |
| nombre de mesos | **Atribut** de CompteTermini |
| empleats | **Classe: Empleat** |
| DNI | **Atribut** de Persona |
| nom | **Atribut** de Persona |
| adreça | **Atribut** de Persona |
| telèfon | **Atribut** de Persona |
| sucursal | **Classe: Sucursal** |
| identificador | **Atribut** de Sucursal |
| nom (fons) | **Atribut** de FonsInversio |
| import | **Atribut** de FonsInversio |
| rendibilitat | **Atribut** de FonsInversio |
| data venciment | **Atribut** de FonsInversio, CompteTermini |
| valors | **Classe: Valor** |
| nom del valor | **Atribut** de Valor |
| nombre de títols | **Atribut** de Valor |
| preu de cotització | **Atribut** de Valor |
| tipus (targeta) | **Atribut** de TargetaCredit |
| número (targeta) | **Atribut** de TargetaCredit |
| titular | **Atribut** de TargetaCredit |
| data de caducitat | **Atribut** de TargetaCredit |

#### Verbs → Mètodes

| Verb de l'enunciat | Mètode resultant |
|---|---|
| gestionar productes | `afegirCompte()`, `eliminarCompte()` a Client |
| tenir targetes | `afegirTargeta()`, `getTargetes()` a CompteCorrent |
| emmagatzemar informació | getters/setters de totes les classes |
| obrir compte | `Compte()` constructor |
| calcular venciment | `calcularDataVenciment()` a CompteTermini |
| ingressar / retirar | `ingressar()`, `retirar()` a Compte |
| calcular benefici | `calcularBeneficiEsperat()` a FonsInversio |
| calcular valor cartera | `calcularValorTotal()` a CarteraValors |

#### Adjectius → Atributs / Tipus

| Adjectiu | Aplicació |
|---|---|
| "corrent" | Subclasse CompteCorrent |
| "a termini" | Subclasse CompteTermini |
| "bancaris" | Context de la classe Compte |
| "associats" | Relació entre objectes (agregació/composició) |

---

### 1.2 Identificació de Classes, Atributs i Relacions

**Classes identificades:** `Persona`, `Client`, `Empleat`, `Sucursal`, `Compte`, `CompteCorrent`, `CompteTermini`, `TargetaCredit`, `FonsInversio`, `CarteraValors`, `Valor`.

**Classe abstracta `Persona`:**  
S'ha identificat que `Client` i `Empleat` comparteixen els atributs DNI, nom, adreça i telèfon. En lloc de duplicar-los, s'aplica el principi de **herència** i es crea la superclasse abstracta `Persona`.

**Classe abstracta `Compte`:**  
`CompteCorrent` i `CompteTermini` comparteixen número de compte, data d'obertura, saldo i tipus d'interès. Es crea la superclasse abstracta `Compte` amb els mètodes abstractes `ingressar()` i `retirar()`.

---

### 1.3 Explicació i Justificació de les Relacions

#### Herència (Generalització)
- `Persona → Client` i `Persona → Empleat`: Ambdós comparteixen atributs personals. La herència evita duplicació de codi (principi DRY).
- `Compte → CompteCorrent` i `Compte → CompteTermini`: Els dos tipus de compte comparteixen els mateixos atributs base però tenen comportament i atributs addicionals específics.

#### Associació (1..*)
- `Client` ↔ `Compte`: Un client pot tenir un o més comptes. Els comptes saben a quin client pertanyen (referència bidireccional).
- `Empleat` → `Sucursal` (N..1): Molts empleats treballen a una sucursal. La sucursal existeix independentment dels empleats.

#### Agregació (0..*)
- `CompteCorrent` ↔ `TargetaCredit`: Les targetes s'associen al compte, però teòricament podrien existir de forma independent (la targeta té el seu propi número i titular).
- `CompteCorrent` ↔ `FonsInversio`: Els fons d'inversió s'associen al compte però la seva gestió és independent.

#### Composició (0..* i 1..*)
- `CompteCorrent` ↔ `CarteraValors`: Una cartera de valors no té sentit sense el compte corrent al qual pertany. Si s'elimina el compte, s'elimina la cartera (cicle de vida compartit).
- `CarteraValors` ↔ `Valor`: Els valors individuals (accions, etc.) no existeixen per si sols fora de la cartera. Formen part integral d'ella.

### 1.4 Tipus de Relacions NO aparegudes

| Tipus de Relació | Per què no apareix |
|---|---|
| **Dependència** (`uses`) | No hi ha cap classe que només "faci servir" una altra puntualment en un mètode sense tenir-ne una referència permanent |
| **Interfície** (`implements`) | No s'han definit interfícies. Es podria afegir una interfície `Producte` o `Operable` per als comptes, però no és necessari en aquest disseny bàsic |
| **Classe associació** | No hi ha atributs propis de la relació entre dues classes (com podria ser "data d'associació" de Targeta amb Compte) |

---

## 2. Diagrama de Classes

El diagrama de classes s'ha generat amb **Mermaid**, un llenguatge de diagrames integrat a Markdown. Es pot visualitzar directament a:
- **GitHub**: renderitza automàticament els blocs Mermaid.
- **VS Code**: amb l'extensió "Markdown Preview Mermaid Support".
- **draw.io**: important el codi Mermaid.

El fitxer `diagrames/diagrama_classes.md` conté el diagrama complet amb totes les classes, atributs, mètodes, visibilitat (`+` públic, `-` privat, `#` protegit) i les relacions.

---

## 3. Implementació del Codi Java

L'esquelet de les classes Java s'ha implementat a la carpeta `src/banc/` amb:
- **Atributs** amb la visibilitat correcta (`private`, `protected`, `public`).
- **Constructors** amb tots els paràmetres necessaris.
- **Getters i setters** per a tots els atributs.
- **Mètodes específics** de cada classe (p. ex. `calcularDataVenciment()`, `calcularValorTotal()`).
- **Mètodes abstractes** a les classes abstractes (`ingressar()`, `retirar()` a `Compte`).
- **Implementació de les relacions** mediante atributs de tipus List i referències a objectes.

### Com s'implementen les relacions en Java:

| Relació UML | Implementació Java |
|---|---|
| Herència | `class Client extends Persona` |
| Associació 1 a molts | `private List<Compte> comptes;` a Client |
| Associació N a 1 | `private Sucursal sucursal;` a Empleat |
| Agregació | `private List<TargetaCredit> targetes;` a CompteCorrent |
| Composició | `private List<CarteraValors> carteres;` a CompteCorrent (i CarteraValors gestiona el cicle de vida dels Valor) |
| Classe abstracta | `public abstract class Compte` |

---

## 4. Documentació JavaDoc

La documentació JavaDoc s'ha afegit a totes les classes i mètodes amb:
- **`@author`**: Nom de l'autor.
- **`@version`**: Versió de la classe.
- **`@param`**: Descripció de cada paràmetre dels mètodes.
- **`@return`**: Descripció del valor de retorn.
- **`@see`**: Referència a classes relacionades.
- **`{@link}`**: Enllaços a altres classes dins de la documentació.

### Generació de l'HTML JavaDoc

Per generar la documentació HTML, s'executa la següent comanda des de la carpeta arrel del projecte:

```bash
javadoc -d docs -sourcepath src -subpackages banc -encoding UTF-8 -charset UTF-8 -docencoding UTF-8
```

Paràmetres:
- `-d docs`: directori de sortida.
- `-sourcepath src`: on trobar el codi font.
- `-subpackages banc`: genera la doc de tot el paquet `banc` i subpaquets.
- `-encoding UTF-8`: codificació dels fitxers font per a suport de caràcters catalans.

---

## 5. Diagrames de Comportament

### 5.1 Diagrama de Casos d'Ús
**Fitxer:** `diagrames/diagrama_casos_us.md`  
**Escenari:** Gestió general del sistema bancari.  
Mostra tots els actors (Client i Empleat) i les funcionalitats que cada un pot realitzar, com consultar saldo, ingressar/retirar diners, sol·licitar targetes o gestionar comptes.

### 5.2 Diagrama de Seqüència
**Fitxer:** `diagrames/diagrama_sequencia.md`  
**Escenari:** Contractació d'un Fons d'Inversió.  
Mostra l'ordre temporal dels missatges entre els objectes: Client → Empleat → CompteCorrent → FonsInversio, incloent el camí alternatiu en cas de saldo insuficient.

### 5.3 Diagrama de Comunicació
**Fitxer:** `diagrames/diagrama_comunicacio.md`  
**Escenari:** Afegir una Targeta de Crèdit a un Compte Corrent.  
Mostra les relacions entre objectes i els missatges numerats (1, 1.1, 2, 3, 3.1, 4). Inclou la representació PlantUML equivalent per poder generar el diagrama visual.

### 5.4 Diagrama d'Activitat
**Fitxer:** `diagrames/diagrama_activitat.md`  
**Escenari:** Retirada de diners d'un compte corrent.  
Mostra el flux de decisions: existència del compte → saldo suficient → descomptar → registrar → confirmar.

### Eina Utilitzada
Tots els diagrames (excepte el de comunicació) s'han creat amb **Mermaid**, integrat als fitxers Markdown. Mermaid permet:
- Versionar els diagrames com a codi (al git).
- Visualitzar-los directament a GitHub sense eines addicionals.
- Editar-los fàcilment amb VS Code.

Per al diagrama de comunicació s'utilitza la notació **PlantUML**, que es pot renderitzar en línia a [plantuml.com](https://www.plantuml.com) o amb draw.io.

---

## 6. Patrons de Disseny

### 6.1 Què són els Patrons de Disseny?

Els **patrons de disseny** (Design Patterns) són solucions reutilitzables i provades per a problemes recurrents que apareixen durant el disseny de programari orientat a objectes. No són codi complet ni bibliotèques, sinó **plantilles de solució** que descriuen com resoldre un problema en un context determinat.

Foren popularitzats pel llibre **"Design Patterns: Elements of Reusable Object-Oriented Software"** (1994) del **Gang of Four (GoF)**: Erich Gamma, Richard Helm, Ralph Johnson i John Vlissides.

### 6.2 Objectiu dels Patrons de Disseny

L'objectiu principal és **millorar la qualitat del programari** proporcionant:
- Solucions testades i provades per problemes comuns.
- Un vocabulari comú entre desenvolupadors per comunicar-se més eficientment.
- Flexibilitat i facilitat d'extensió del codi.
- Reducció de l'acoblament entre classes (baix acoblament, alta cohesió).

### 6.3 Avantatges i Inconvenients

| Avantatges | Inconvenients |
|---|---|
| Solucions provades i ben documentades | Poden afegir complexitat innecessària en sistemes simples |
| Milloren la comunicació entre l'equip | Requereixen un aprenentatge inicial |
| Faciliten el manteniment i escalabilitat | Si s'apliquen malament, empitjoren el disseny |
| Redueixen el temps de disseny | Sobreenginyeria (over-engineering) si s'apliquen indiscriminadament |
| Promouen la reutilització de codi | No sempre existeix el patró adequat per a cada problema |

### 6.4 Patrons de Disseny més Utilitzats Actualment

Els patrons del GoF es classifiquen en tres categories:

#### Patrons Creacionals (com es creen els objectes)

| Patró | Descripció | Ús actual |
|---|---|---|
| **Singleton** | Garanteix que una classe només tingui una instància | Molt usat (gestor de connexió BD, logger) |
| **Factory Method** | Defineix una interfície per crear objectes però deixa que les subclasses decideixin quina classe instanciar | Molt usat en frameworks |
| **Abstract Factory** | Crea famílies d'objectes relacionats sense especificar les seves classes concretes | Usat en UI toolkits |
| **Builder** | Separa la construcció d'un objecte complex de la seva representació | Molt usat (p. ex. `StringBuilder`, constructors de peticions HTTP) |
| **Prototype** | Clona objectes existents sense fer-los dependents de la seva classe | Menys comú |

#### Patrons Estructurals (com s'organitzen les classes)

| Patró | Descripció | Ús actual |
|---|---|---|
| **Adapter** | Converteix la interfície d'una classe en una altra que el client espera | Molt usat en integracions |
| **Decorator** | Afegeix funcionalitats a un objecte dinàmicament | Molt usat (p. ex. fluxos d'entrada/sortida Java) |
| **Facade** | Proporciona una interfície simplificada a un sistema complex | Molt usat en APIs |
| **Composite** | Compon objectes en estructures d'arbre | Usat en GUIs i sistemes de fitxers |
| **Proxy** | Proporciona un substitut per controlar l'accés a un objecte | Molt usat (lazy loading, seguretat) |

#### Patrons de Comportament (com es comuniquen les classes)

| Patró | Descripció | Ús actual |
|---|---|---|
| **Observer** | Defineix una dependència un-a-molts de manera que quan un objecte canvia d'estat, tots els seus dependents en són notificats | Molt usat (events, MVC) |
| **Strategy** | Defineix una família d'algorismes, encapsula cadascun i els fa intercanviables | Molt usat |
| **Command** | Encapsula una petició com a objecte | Usat en undo/redo, cues de peticions |
| **Iterator** | Proporciona una manera d'accedir seqüencialment als elements d'un col·lecció | Estàndard en Java (interfície Iterable) |
| **Template Method** | Defineix l'esquelet d'un algorisme en una operació, deixant que les subclasses redefinisquen certs passos | Molt usat en frameworks |
| **MVC (Model-View-Controller)** | Separa la lògica de negoci, la presentació i el control | Estàndard en aplicacions web i mòbils |

#### Patrons més populars el 2024-2025

Més enllà del GoF clàssic, els patrons més usats en el desenvolupament modern són:
1. **Repository Pattern** — abstracció de l'accés a dades (molt usat amb Spring Boot).
2. **Dependency Injection (DI)** — injecció de dependències en lloc de crear-les (fonamental a Spring, Angular).
3. **CQRS** (Command Query Responsibility Segregation) — separació d'operacions de lectura i escriptura.
4. **Event Sourcing** — emmagatzemar l'historial d'events en lloc de l'estat actual.
5. **Circuit Breaker** — gestió de fallades en microserveis.
