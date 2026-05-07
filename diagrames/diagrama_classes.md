# Diagrama de Classes — Gestió Bancària (UML / Mermaid)

```mermaid
classDiagram
    direction TB

    class Persona {
        <<abstract>>
        #String dni
        #String nom
        #String adreca
        #String telefon
        +getDni() String
        +getNom() String
        +getAdreca() String
        +getTelefon() String
        +setDni(dni: String) void
        +setNom(nom: String) void
        +setAdreca(adreca: String) void
        +setTelefon(telefon: String) void
        +toString() String
    }

    class Client {
        -List~Compte~ comptes
        +Client(dni, nom, adreca, telefon)
        +getComptes() List~Compte~
        +afegirCompte(compte: Compte) void
        +eliminarCompte(compte: Compte) boolean
        +toString() String
    }

    class Empleat {
        -Sucursal sucursal
        +Empleat(dni, nom, adreca, telefon, sucursal)
        +getSucursal() Sucursal
        +setSucursal(sucursal: Sucursal) void
        +toString() String
    }

    class Sucursal {
        -int identificador
        -String adreca
        -List~Empleat~ empleats
        +Sucursal(identificador, adreca)
        +getIdentificador() int
        +getAdreca() String
        +getEmpleat() List~Empleat~
        +afegirEmpleat(empleat: Empleat) void
        +setIdentificador(id: int) void
        +setAdreca(adreca: String) void
        +toString() String
    }

    class Compte {
        <<abstract>>
        #String numeroCompte
        #LocalDate dataObertura
        #double saldo
        #double tipusInteres
        #Client client
        +Compte(numeroCompte, dataObertura, saldo, tipusInteres, client)
        +getNumeroCompte() String
        +getDataObertura() LocalDate
        +getSaldo() double
        +getTipusInteres() double
        +getClient() Client
        +ingressar(quantitat: double) void*
        +retirar(quantitat: double) boolean*
        +toString() String
    }

    class CompteCorrent {
        -List~TargetaCredit~ targetes
        -List~FonsInversio~ fonsInversio
        -List~CarteraValors~ carteres
        +CompteCorrent(numeroCompte, dataObertura, saldo, tipusInteres, client)
        +getTargetes() List~TargetaCredit~
        +afegirTargeta(targeta: TargetaCredit) void
        +eliminarTargeta(targeta: TargetaCredit) boolean
        +getFonsInversio() List~FonsInversio~
        +afegirFonsInversio(fons: FonsInversio) void
        +getCarteres() List~CarteraValors~
        +afegirCartera(cartera: CarteraValors) void
        +ingressar(quantitat: double) void
        +retirar(quantitat: double) boolean
        +toString() String
    }

    class CompteTermini {
        -int mesosObertura
        +CompteTermini(numeroCompte, dataObertura, saldo, tipusInteres, client, mesosObertura)
        +getMesosObertura() int
        +setMesosObertura(mesos: int) void
        +calcularDataVenciment() LocalDate
        +ingressar(quantitat: double) void
        +retirar(quantitat: double) boolean
        +toString() String
    }

    class TargetaCredit {
        -String tipus
        -String numero
        -String titular
        -LocalDate dataCaducitat
        +TargetaCredit(tipus, numero, titular, dataCaducitat)
        +getTipus() String
        +getNumero() String
        +getTitular() String
        +getDataCaducitat() LocalDate
        +setTipus(tipus: String) void
        +setNumero(numero: String) void
        +setTitular(titular: String) void
        +setDataCaducitat(data: LocalDate) void
        +esVigent() boolean
        +toString() String
    }

    class FonsInversio {
        -String nom
        -double import_
        -double rendibilitat
        -LocalDate dataObertura
        -LocalDate dataVenciment
        +FonsInversio(nom, import_, rendibilitat, dataObertura, dataVenciment)
        +getNom() String
        +getImport() double
        +getRendibilitat() double
        +getDataObertura() LocalDate
        +getDataVenciment() LocalDate
        +calcularBeneficiEsperat() double
        +toString() String
    }

    class CarteraValors {
        -String nom
        -List~Valor~ valors
        +CarteraValors(nom)
        +getNom() String
        +getValors() List~Valor~
        +afegirValor(valor: Valor) void
        +eliminarValor(valor: Valor) boolean
        +calcularValorTotal() double
        +toString() String
    }

    class Valor {
        -String nom
        -int nombreTitols
        -double preuCotitzacio
        +Valor(nom, nombreTitols, preuCotitzacio)
        +getNom() String
        +getNombreTitols() int
        +getPreuCotitzacio() double
        +setNom(nom: String) void
        +setNombreTitols(n: int) void
        +setPreuCotitzacio(preu: double) void
        +calcularValorMercat() double
        +toString() String
    }

    %% HERÈNCIA (Generalització)
    Persona <|-- Client : herència
    Persona <|-- Empleat : herència

    %% HERÈNCIA (Generalització)
    Compte <|-- CompteCorrent : herència
    Compte <|-- CompteTermini : herència

    %% ASSOCIACIÓ: Client té Comptes (1 a molts)
    Client "1" o-- "1..*" Compte : té

    %% ASSOCIACIÓ: Empleat treballa a Sucursal (N a 1)
    Empleat "1..*" --> "1" Sucursal : treballa a

    %% AGREGACIÓ: CompteCorrent pot tenir TargetesCredit
    CompteCorrent "1" o-- "0..*" TargetaCredit : té associada

    %% AGREGACIÓ: CompteCorrent pot tenir FonsInversio
    CompteCorrent "1" o-- "0..*" FonsInversio : gestiona

    %% COMPOSICIÓ: CompteCorrent conté CarteraValors
    CompteCorrent "1" *-- "0..*" CarteraValors : conté

    %% COMPOSICIÓ: CarteraValors conté Valors
    CarteraValors "1" *-- "1..*" Valor : composta per
```

## Explicació de les Relacions

| Relació | Classes | Tipus | Cardinalitat | Justificació |
|---|---|---|---|---|
| Herència | `Persona` → `Client` | Generalització | 1:1 | Client és una persona amb comptes |
| Herència | `Persona` → `Empleat` | Generalització | 1:1 | Empleat és una persona del banc |
| Herència | `Compte` → `CompteCorrent` | Generalització | 1:1 | CompteCorrent és un Compte específic |
| Herència | `Compte` → `CompteTermini` | Generalització | 1:1 | CompteTermini és un Compte específic |
| Associació | `Client` ↔ `Compte` | Associació (agregació feble) | 1..* | Un client té 1 o més comptes |
| Associació | `Empleat` → `Sucursal` | Associació | N..1 | Molts empleats treballen a una sucursal |
| Agregació | `CompteCorrent` ↔ `TargetaCredit` | Agregació | 0..* | Les targetes poden existir sense el compte |
| Agregació | `CompteCorrent` ↔ `FonsInversio` | Agregació | 0..* | Els fons poden existir independentment |
| Composició | `CompteCorrent` ↔ `CarteraValors` | Composició | 0..* | La cartera no existeix sense el compte |
| Composició | `CarteraValors` ↔ `Valor` | Composició | 1..* | Els valors no existeixen fora de la cartera |

## Tipus de relacions NO aparegudes

- **Dependència (`uses`)**: No hi ha cap classe que només usi una altra de forma puntual sense referència.
- **Interfície (`implements`)**: No s'han definit interfícies en aquest disseny bàsic.
- **Classe associació**: No hi ha atributs propis de la relació entre dues classes.
