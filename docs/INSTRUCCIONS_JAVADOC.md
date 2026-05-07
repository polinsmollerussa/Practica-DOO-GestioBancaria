# Generar JavaDoc

No tens el JDK instal·lat. Per generar la documentació HTML:

## Opció 1: Instal·lar JDK (recomanat)

1. Descarrega JDK des de: https://adoptium.net/
2. Instal·la'l i reinicia el terminal
3. Executa aquesta comanda des de `c:\Users\joelf\Downloads\Practica`:

```bash
javadoc -d docs -sourcepath src -subpackages banc -encoding UTF-8 -charset UTF-8 -docencoding UTF-8 -windowtitle "Gestió Bancària" -author -version
```

## Opció 2: Generar en línia

1. Ves a https://www.javadoc.io/ o usa IntelliJ IDEA / Eclipse
2. Importa els fitxers `.java` de la carpeta `src/banc/`
3. Genera el JavaDoc des del menú `Tools > Generate JavaDoc`

## Opció 3: VS Code amb Extension Pack for Java

1. Instal·la l'extensió "Extension Pack for Java" a VS Code
2. Obre la carpeta `Practica` a VS Code
3. Usa la paleta de comandes: `Java: Generate Documentation`
