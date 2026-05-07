# Gestió Bancària — Pràctica DOO

Pràctica de Disseny Orientat a Objectes (DOO) per a una aplicació de gestió bancària. Inclou l'anàlisi gramatical (mètode Booch), el diagrama de classes UML, l'esquelet de les classes en Java amb JavaDoc, i els diagrames de comportament UML.

## 📁 Estructura del Projecte

```
Practica/
├── src/
│   └── banc/
│       ├── Persona.java          # Classe abstracta base
│       ├── Client.java           # Hereta de Persona
│       ├── Empleat.java          # Hereta de Persona
│       ├── Sucursal.java         # Sucursal bancària
│       ├── Compte.java           # Classe abstracta de compte
│       ├── CompteCorrent.java    # Hereta de Compte
│       ├── CompteTermini.java    # Hereta de Compte
│       ├── TargetaCredit.java    # Targeta de crèdit
│       ├── FonsInversio.java     # Fons d'inversió
│       ├── CarteraValors.java    # Cartera de valors
│       └── Valor.java            # Valor borsari individual
├── diagrames/
│   ├── diagrama_classes.md       # Diagrama de classes (Mermaid)
│   ├── diagrama_casos_us.md      # Diagrama de casos d'ús (Mermaid)
│   ├── diagrama_sequencia.md     # Diagrama de seqüència (Mermaid)
│   ├── diagrama_activitat.md     # Diagrama d'activitat (Mermaid)
│   └── diagrama_comunicacio.md   # Diagrama de comunicació (PlantUML/draw.io)
├── docs/                         # Documentació JavaDoc generada (HTML)
├── EXPLICACIO_PRACTICA.md        # Explicació completa de la pràctica
└── README.md                     # Aquest fitxer
```

## 🏛️ Jerarquia de Classes

```
Persona (abstracta)
├── Client          → té 1..* Compte
└── Empleat         → treballa a 1 Sucursal

Compte (abstracta)
├── CompteCorrent   → té 0..* TargetaCredit
│                   → té 0..* FonsInversio
│                   → conté 0..* CarteraValors
└── CompteTermini

CarteraValors       → composta per 1..* Valor
```

## 🔗 Relacions UML

| Relació | Tipus | Entre |
|---|---|---|
| Herència | Generalització | `Persona` → `Client`, `Empleat` |
| Herència | Generalització | `Compte` → `CompteCorrent`, `CompteTermini` |
| Associació | 1 a molts | `Client` ↔ `Compte` |
| Associació | Molts a 1 | `Empleat` → `Sucursal` |
| Agregació | 0 a molts | `CompteCorrent` ↔ `TargetaCredit`, `FonsInversio` |
| Composició | 0 a molts | `CompteCorrent` ↔ `CarteraValors` |
| Composició | 1 a molts | `CarteraValors` ↔ `Valor` |

## 📖 Documentació JavaDoc

Per generar la documentació HTML des de la carpeta arrel del projecte:

```bash
javadoc -d docs -sourcepath src -subpackages banc -encoding UTF-8 -charset UTF-8 -docencoding UTF-8
```

La documentació es generarà a la carpeta `docs/` i es pot obrir amb qualsevol navegador web.

## 🛠️ Eines Utilitzades

- **Llenguatge**: Java (JDK 11+)
- **Documentació**: JavaDoc
- **Diagrames**: Mermaid (integrat a Markdown, compatible amb GitHub i VS Code)
- **Diagrama de comunicació**: PlantUML / draw.io

## 👤 Autor

- **Estudiant**: [El teu nom]
- **Assignatura**: Programació Orientada a Objectes
- **Curs**: [Curs acadèmic]
- **Data**: Maig 2026
