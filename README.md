# Maze Game | jMonkeyEngine

## Over het project

Voor de module **Java Advanced** aan de Erasmushogeschool Brussel heb ik een interactief 3D-doolhofspel ontwikkeld met Java en jMonkeyEngine.

Het doel van het spel is om vanuit een vaste startpositie de uitgang van het doolhof te bereiken, zonder door muren te bewegen.

Met dit project wilde ik kennismaken met 3D-gameontwikkeling en ontdekken hoe een game-engine binnen Java gebruikt kan worden.

## Gebruikte technologieën

- **Java:** programmeertaal
- **jMonkeyEngine:** open-source 3D-game-engine
- **IntelliJ IDEA:** ontwikkelomgeving

## Functionaliteiten

- Een 3D-doolhof opgebouwd vanuit een tweedimensionale array
- Een bestuurbare speler, voorgesteld door een blauwe bol
- Toetsenbordbesturing
- Botsingsdetectie om beweging door muren te voorkomen
- Een camera met een schuin bovenaanzicht
- Belichting voor een duidelijkere 3D-weergave
- Een beginscherm en overwinningsscherm
- Automatische detectie wanneer de speler de uitgang bereikt

## Besturing

| Toets | Actie |
|---|---|
| Enter | Spel starten |
| W / Z | Vooruit |
| S | Achteruit |
| A / Q | Links |
| D | Rechts |

## Technische werking

De applicatie is opgebouwd rond de klasse `SimpleApplication` van jMonkeyEngine.

Het doolhof wordt gegenereerd vanuit een tweedimensionale array van 7 × 7 vakjes. Op basis van deze array worden de muren, de speler en de uitgang in de 3D-wereld geplaatst.

De beweging van de speler wordt verwerkt via de game loop. Daarbij controleert een zelfgeschreven methode of de speler zich naar een bepaalde positie mag verplaatsen.

Voor de belichting worden `AmbientLight` en `DirectionalLight` gebruikt. Hierdoor krijgen de objecten meer diepte en wordt het doolhof duidelijker weergegeven.

Het spel kent drie toestanden: `START`, `PLAYING` en `WON`. Zodra de speler de uitgang bereikt, verschijnt het overwinningsscherm.

## Persoonlijke evaluatie

Dit project was een leerrijke kennismaking met 3D-gameontwikkeling in Java. Ik heb ervaring opgedaan met het opbouwen van een 3D-omgeving en het combineren van verschillende onderdelen van een game-engine.

Tijdens de ontwikkeling kwam ik verschillende technische uitdagingen tegen. Vooral het correct instellen van de belichting, de camerabesturing, de botsingsdetectie en de toetsenbordbesturing vergde heel wat experimenteren en bijsturen.

Een van de grootste moeilijkheden was de implementatie van een first-personcamera. Ondanks verschillende pogingen is het niet gelukt om deze correct te laten functioneren. Uiteindelijk heb ik gekozen voor een schuin bovenaanzicht als alternatief.

Ook het afstemmen van de beweging op de botsingsdetectie was een uitdaging. De speler moest zich vlot kunnen verplaatsen zonder door muren te bewegen.

Ondanks deze moeilijkheden ben ik tevreden met het eindresultaat. Het project heeft mij een beter inzicht gegeven in de werking van jMonkeyEngine en de complexiteit van 3D-gameontwikkeling.

Ik zou jMonkeyEngine aanbevelen aan Java-ontwikkelaars die geïnteresseerd zijn in 3D-ontwikkeling, al vraagt de technologie enige tijd om ermee vertrouwd te raken.

## Gebruik van AI


Tijdens dit project heb ik Microsoft Copilot ingezet als technisch hulpmiddel. AI ondersteunde mij bij het begrijpen van jMonkeyEngine, het analyseren van programmeerproblemen en het verkennen van mogelijke oplossingen.
Copilot werd geenszins gebruikt om volledige codebases te genereren of mijn eigen programmeerwerk te vervangen. De aangereikte suggesties werden kritisch geëvalueerd, getest en waar nodig aangepast. Hierbij stond centraal dat ik de gebruikte code, de achterliggende logica en de gemaakte keuzes zelfstandig kon begrijpen en toelichten.


## Bronnen (APA 7)

jMonkeyEngine. (z.d.-a). *Camera*. jMonkeyEngine Documentation. [https://wiki.jmonkeyengine.org/docs/3.10/reference/core/renderer/camera/](https://wiki.jmonkeyengine.org/docs/3.10/reference/core/renderer/camera/)

jMonkeyEngine. (z.d.-b). *Head-up display (HUD)*. jMonkeyEngine Documentation. [https://wiki.jmonkeyengine.org/docs/3.10/reference/core/ui/hud/](https://wiki.jmonkeyengine.org/docs/3.10/reference/core/ui/hud/)

jMonkeyEngine. (z.d.-c). *Hello SimpleApplication*. jMonkeyEngine Documentation. [https://wiki.jmonkeyengine.org/docs/3.10/reference/tutorials/beginner/hello_simpleapplication/](https://wiki.jmonkeyengine.org/docs/3.10/reference/tutorials/beginner/hello_simpleapplication/)

jMonkeyEngine. (z.d.-d). *How to use materials*. jMonkeyEngine Documentation. [https://wiki.jmonkeyengine.org/docs/3.10/reference/core/material/how_to_use_materials/](https://wiki.jmonkeyengine.org/docs/3.10/reference/core/material/how_to_use_materials/)

jMonkeyEngine. (z.d.-e). *Input handling*. jMonkeyEngine Documentation. [https://wiki.jmonkeyengine.org/docs/3.10/reference/core/input/input_handling/](https://wiki.jmonkeyengine.org/docs/3.10/reference/core/input/input_handling/)

jMonkeyEngine. (z.d.-f). *Light and shadow*. jMonkeyEngine Documentation. [https://wiki.jmonkeyengine.org/docs/3.10/reference/core/light/light_and_shadow/](https://wiki.jmonkeyengine.org/docs/3.10/reference/core/light/light_and_shadow/)

jMonkeyEngine. (z.d.-g). *SimpleApplication*. jMonkeyEngine Documentation. [https://wiki.jmonkeyengine.org/docs/3.10/reference/core/app/simpleapplication/](https://wiki.jmonkeyengine.org/docs/3.10/reference/core/app/simpleapplication/)

jMonkeyEngine. (z.d.-h). *Spatial: Node vs Geometry*. jMonkeyEngine Documentation. [https://wiki.jmonkeyengine.org/docs/3.10/reference/core/scene/spatial/](https://wiki.jmonkeyengine.org/docs/3.10/reference/core/scene/spatial/)

jMonkeyEngine. (z.d.-i). *The scene graph*. jMonkeyEngine Documentation. [https://wiki.jmonkeyengine.org/docs/3.10/reference/tutorials/concepts/the_scene_graph/](https://wiki.jmonkeyengine.org/docs/3.10/reference/tutorials/concepts/the_scene_graph/)

Microsoft. (2026). Microsoft Copilot https://copilot.microsoft.com/

## Auteur

**Wesley Romain**  
Toegepaste Informatica  
Erasmushogeschool Brussel  
Vak: Java Advanced
