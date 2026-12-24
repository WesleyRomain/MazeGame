package be.wesley.mazegame;

import com.jme3.app.SimpleApplication;
import com.jme3.font.BitmapFont;
import com.jme3.font.BitmapText;
import com.jme3.input.KeyInput;
import com.jme3.input.controls.ActionListener;
import com.jme3.input.controls.KeyTrigger;
import com.jme3.material.Material;
import com.jme3.math.ColorRGBA;
import com.jme3.scene.Geometry;
import com.jme3.scene.Spatial;
import com.jme3.scene.shape.Box;
import com.jme3.math.Vector3f;
import com.jme3.light.AmbientLight;
import com.jme3.light.DirectionalLight;
import com.jme3.scene.shape.Sphere;
import com.jme3.scene.shape.Quad;

/**
 * Shared game code. Keep platform APIs in their launcher modules.
 */
public class Main extends SimpleApplication {

    // ========================================
    // 1. CONSTANTEN EN VARIABELEN
    // ========================================

    // Vastleggen grootte raster
    // Vloer is 20 eenheden breed (zie later)
    // Ieder vakje wordt dus ongeveer 2,86 eenheden breed (want 7 kolommen).
    private static final float CELL_SIZE = 20f / 7f;

    // Bewegingssnelheid van de speler
    private static final float PLAYER_SPEED = 5f;

    // Maze initialiseren (7 kolommen, 7 rijen)
    // 2D-Array
    // 0 = vrije doorgang
    // 1 = muur
    // 2 = startpunt
    // 3 = uitgang
    private final int[][] maze = {
            {1, 1, 1, 1, 1, 1, 1},
            {2, 0, 0, 0, 1, 0, 1},
            {1, 0, 1, 0, 1, 0, 1},
            {1, 0, 1, 0, 0, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 0, 0, 0, 0, 3},
            {1, 1, 1, 1, 1, 1, 1}
    };

    // Speler als variabele opslaan
    private Geometry player;

    // Tekst en achtergrond van start- en winscherm
    private BitmapText screenText;
    private Geometry screenBackground;

    // Bijhouden welke toetsen zijn ingedrukt (true, false)
    private boolean forward, backward, left, right;

    // Mogelijke toestanden van de game
    private enum GameState {
        START,
        PLAYING,
        WON
    }

    // Start in Gamestate start
    private GameState gameState = GameState.START;


    // ========================================
    // 2. INITIALISATIE
    // ========================================

    @Override
    public void simpleInitApp() {

        // Vloer maken
        createFloor();

        // Doolhof opbouwen
        buildMaze();

        // Camera instellen
        setupCamera();

        // Belichting toevoegen
        setupLighting();

        // Standaard camerabesturing uitschakelen
        flyCam.setEnabled(false);

        // Eigen toetsenbordbesturing activeren
        initKeys();

        // Beginscherm tonen
        initScreen();
    }


    // ========================================
    // 3. 3D-WERELD EN DOOLHOF
    // ========================================

    private void buildMaze() {

        // Itereren over het doolhof om muren, speler en uitgang te plaatsen
        // Buitenste lus (itereert over de rijen)
        for (int row = 0; row < maze.length; row++) {

            // Binnenste lus (itereert over de kolommen)
            for (int col = 0; col < maze[row].length; col++) {

                // Vloer loopt van -10 tot 10 (20 breed)
                // Willen het midden van elk vakje dus col + 0,5f * de grootte van elk vakje, maar beginnen van positie -10 (translatie)
                float x = (col + 0.5f) * CELL_SIZE - 10f;

                // Ook in diepte centreren van muren
                float z = (row + 0.5f) * CELL_SIZE - 10f;

                if (maze[row][col] == 1) {

                    // Voeg een muur toe op posities
                    createWall(x, z);

                } else if (maze[row][col] == 2) {

                    // Voeg speler toe op positie in maze met waarde 2
                    createPlayer(x, z);

                } else if (maze[row][col] == 3) {

                    // Voeg een uitgang toe op positie in maze met waarde 3
                    createExit(x, z);
                }
            }
        }
    }

    private void createFloor() {

        // Vorm en afmetingen van de vloer bepalen
        Box floorBox = new Box(10, 0.2f, 10);

        // Geometry aanmaken op basis van de vloer
        // Box beschrijft enkel vorm en afmetingen, geometry maakt er een object van dat we in onze wereld kunnen gebruiken
        // "Floor" is de naam die we aan ons object geven
        Geometry floor = new Geometry("Floor", floorBox);

        // Materiaal voor de vloer aanmaken
        // Beantwoordt vraag: hoe ziet ons object eruit?
        // Assetmanager beheert de materialen in onze game
        Material material = new Material(
                assetManager,
                "Common/MatDefs/Light/Lighting.j3md"
        );

        // Materiaalkleuren activeren: gebruik de kleuren die ikzelf instel voor het berekenen van de belichting
        material.setBoolean("UseMaterialColors", true);

        // Vloerkleur instellen
        ColorRGBA floorColor = new ColorRGBA(0.25f, 0.30f, 0.35f, 1f);

        material.setColor("Diffuse", floorColor); // Diffuse = kleur vloer wanneer er direct licht op valt
        material.setColor("Ambient", floorColor); // Ambient = kleur vloer in interactie met omgevingslicht

        // Koppel materiaal (eigenschappen) aan ons vloerobject
        floor.setMaterial(material);

        // Voeg de vloer toe aan onze 3D-wereld
        rootNode.attachChild(floor);
    }


    private void createWall(float x, float z) {

        // Vorm en afmetingen van de muur bepalen
        Box wallBox = new Box(CELL_SIZE / 2f, 1.5f, CELL_SIZE / 2f);

        // Geometry voor de muur aanmaken
        Geometry wall = new Geometry("Wall", wallBox);

        // Materiaal aanmaken en aan de muur koppelen
        Material wallMaterial = new Material(
                assetManager,
                "Common/MatDefs/Light/Lighting.j3md"
        );

        wallMaterial.setBoolean("UseMaterialColors", true);

        ColorRGBA wallColor = new ColorRGBA(0.65f, 0.68f, 0.72f, 1f);

        wallMaterial.setColor("Diffuse", wallColor);
        wallMaterial.setColor("Ambient", wallColor);

        wall.setMaterial(wallMaterial);

        // Plaats de muur boven op de vloer
        // 1,5 muurhoogte, 0,2 vloerhoogte (anders in de grond)
        wall.setLocalTranslation(x, 1.7f, z);

        // Muur toevoegen aan de 3D-wereld
        rootNode.attachChild(wall);
    }

    private void createExit(float x, float z) {

        // Dunne tegel maken
        Box exitBox = new Box(
                CELL_SIZE / 2f,
                0.05f,
                CELL_SIZE / 2f
        );

        Geometry exit = new Geometry("Exit", exitBox);

        // Materiaal van de uitgang
        Material exitMaterial = new Material(
                assetManager,
                "Common/MatDefs/Misc/Unshaded.j3md"
        );

        exitMaterial.setColor("Color", ColorRGBA.Red);

        exit.setMaterial(exitMaterial);

        // Net boven de vloer plaatsen
        exit.setLocalTranslation(x, 0.25f, z);

        rootNode.attachChild(exit);
    }


    // ========================================
    // 4. SPELER EN COLLISION DETECTION
    // ========================================

    private void createPlayer(float x, float z) {

        // Speler voorstellen als een bol en voorzien van een blauw materiaal
        Sphere playerSphere = new Sphere(16, 16, 0.5f);

        player = new Geometry("Player", playerSphere);

        Material playerMaterial = new Material(
                assetManager,
                "Common/MatDefs/Light/Lighting.j3md"
        );

        playerMaterial.setBoolean("UseMaterialColors", true);
        playerMaterial.setColor("Diffuse", ColorRGBA.Blue);
        playerMaterial.setColor("Ambient", ColorRGBA.Blue);

        player.setMaterial(playerMaterial);

        // Vloer op positie -0.2y tot +0.2y, bovenkant = 0.2y, straal is 0.5, middelpunt dus op 0.7
        player.setLocalTranslation(x, 0.7f, z);

        rootNode.attachChild(player);
    }

    private boolean canMove(float x, float z) {

        float radius = 0.5f;

        // Wereldpositie omzetten naar een kolom en rij
        // Neem het middelpunt, trek af/tel bij de straal (zodat je controleert op de uiterste posities), tel ook 10 bij want kolom/rij begint bij 0
        int colMin = (int) Math.floor((x - radius + 10f) / CELL_SIZE); // meest linkse positie bol
        int colMax = (int) Math.floor((x + radius + 10f) / CELL_SIZE); // meest rechtse positie bol

        int rowMin = (int) Math.floor((z - radius + 10f) / CELL_SIZE); // meest bovenste positie bol
        int rowMax = (int) Math.floor((z + radius + 10f) / CELL_SIZE); // meest onderste positie bol

        // Controleer alle vakjes die de bol raakt
        for (int row = rowMin; row <= rowMax; row++) {
            for (int col = colMin; col <= colMax; col++) {

                // Vallen de vakjes binnen het bereik?
                if (row < 0 || row >= maze.length ||
                        col < 0 || col >= maze[row].length) {
                    return false;
                }

                // Bevat het gecontroleerde vakje een muur? Geef false terug (kan niet bewegen)
                if (maze[row][col] == 1) {
                    return false;
                }
            }
        }

        // Geef true als de gecontroleerde vakjes vrij zijn
        return true;
    }

    private void checkWin() {

        // Huidige positie
        float x = player.getLocalTranslation().x;
        float z = player.getLocalTranslation().z;

        // Positie omzetten naar kolom en rij
        int col = (int) Math.floor((x + 10f) / CELL_SIZE);
        int row = (int) Math.floor((z + 10f) / CELL_SIZE);

        if (row >= 0 && row < maze.length &&
                col >= 0 && col < maze[row].length) {

            // Staat de speler op de uitgang?
            if (maze[row][col] == 3) {

                gameState = GameState.WON;

                showWinScreen();
            }
        }
    }


    // ========================================
    // 5. CAMERA EN BELICHTING
    // ========================================

    private void setupCamera() {

        // Camera instellen voor een bovenaanzicht van het doolhof
        // Stel de bewegingssnelheid van de camera in
        flyCam.setMoveSpeed(15);

        // Recht boven doolhof
        // cam.setLocation(new Vector3f(0, 30, 0));

        // Laat de camera naar het midden van de vloer kijken
        // cam.lookAt(Vector3f.ZERO, Vector3f.UNIT_Z.negate());

        // Alternatief
         cam.setLocation(new Vector3f(3, 30, 15));
         cam.lookAt(Vector3f.ZERO, Vector3f.UNIT_Y);
    }

    private void setupLighting() {

        // Omgevingslicht en gericht licht toevoegen voor meer diepte
        // Omgevingslicht toevoegen: zorgt ervoor dat de donkere zijden zichtbaar blijven.
        AmbientLight ambientLight = new AmbientLight();

        // Sterkte van omgevingslicht
        ambientLight.setColor(ColorRGBA.White.mult(0.25f));

        // Voeg toe aan de 3D-wereld
        rootNode.addLight(ambientLight);

        // Gericht licht: simulatie licht vanuit één richting
        DirectionalLight sun = new DirectionalLight();

        // Licht valt schuin op de muren
        sun.setDirection(new Vector3f(-1, -2, -1).normalizeLocal());

        // Sterkte van gericht licht
        sun.setColor(ColorRGBA.White.mult(1.1f));

        // Voeg toe aan de 3D-wereld
        rootNode.addLight(sun);
    }


    // ========================================
    // 6. GEBRUIKERSINTERFACE
    // ========================================

    private void initScreen() {

        // Achtergrond maken
        Quad backgroundQuad = new Quad(500, 180);

        screenBackground = new Geometry("ScreenBackground", backgroundQuad);

        Material backgroundMaterial = new Material(
                assetManager,
                "Common/MatDefs/Misc/Unshaded.j3md"
        );

        backgroundMaterial.setColor(
                "Color",
                new ColorRGBA(0.05f, 0.05f, 0.05f, 0.9f)
        );

        screenBackground.setMaterial(backgroundMaterial);

        // Achtergrond centreren
        float bgX = (cam.getWidth() - 500) / 2f;
        float bgY = (cam.getHeight() - 180) / 2f;

        screenBackground.setLocalTranslation(bgX, bgY, 0);

        guiNode.attachChild(screenBackground);

        // Tekst maken
        BitmapFont font = assetManager.loadFont(
                "Interface/Fonts/Default.fnt"
        );

        screenText = new BitmapText(font);

        screenText.setSize(30);
        screenText.setColor(ColorRGBA.White);

        guiNode.attachChild(screenText);

        showStartScreen();
    }

    private void showStartScreen() {

        screenText.setText(
                "MAZE GAME\nDruk op ENTER om te starten\n\nGebruik ZQSD/WASD om te bewegen"

        );

        centerText();
    }

    private void showWinScreen() {

        // Achtergrond opnieuw zichtbaar maken
        screenBackground.setCullHint(Spatial.CullHint.Inherit);

        screenText.setText(
                "GEWONNEN!\nJe hebt het doolhof voltooid!"
        );

        centerText();
    }

    private void centerText() {

        float x = (cam.getWidth() - screenText.getLineWidth()) / 2f;
        float y = (cam.getHeight() + screenText.getHeight()) / 2f;

        screenText.setLocalTranslation(x, y, 0);
    }


    // ========================================
    // 7. TOETSENBORDBESTURING
    // ========================================

    private void initKeys() {

        // Toetsenbordbesturing instellen
        // W/Z = vooruit, S = achteruit, A/Q = links, D = rechts
        inputManager.addMapping("Forward", new KeyTrigger(KeyInput.KEY_W));
        inputManager.addMapping("Backward", new KeyTrigger(KeyInput.KEY_S));
        inputManager.addMapping("Left", new KeyTrigger(KeyInput.KEY_A));
        inputManager.addMapping("Right", new KeyTrigger(KeyInput.KEY_D));

        inputManager.addMapping("Start", new KeyTrigger(KeyInput.KEY_RETURN));

        // Luisteren naar actie met 3 parameters: name, boolean (true/false) en tijd sinds vorige frame
        inputManager.addListener((ActionListener) (name, isPressed, tpf) -> {

            switch (name) {

                case "Forward":
                    // Bij indrukken van Z/W wordt forward true, bij loslaten opnieuw false
                    forward = isPressed;
                    break;

                case "Backward":
                    backward = isPressed;
                    break;

                case "Left":
                    left = isPressed;
                    break;

                case "Right":
                    right = isPressed;
                    break;

                case "Start":

                    if (isPressed && gameState == GameState.START) {

                        // Game starten
                        gameState = GameState.PLAYING;

                        // Starttekst verwijderen
                        screenText.setText("");

                        // Achtergrond verbergen
                        screenBackground.setCullHint(Spatial.CullHint.Always);
                    }

                    break;
            }

        }, "Forward", "Backward", "Left", "Right", "Start");
    }


    // ========================================
    // 8. GAME LOOP
    // ========================================

    @Override
    public void simpleUpdate(float tpf) {

        if (gameState != GameState.PLAYING) {
            return;
        }

        // Afstand die een speler per frame aflegt
        float movement = PLAYER_SPEED * tpf;

        // Huidige positie speler
        float x = player.getLocalTranslation().x;
        float z = player.getLocalTranslation().z;

        // Vooruit (Z) - bekeken vanuit loodrechte positie op vlak (camerapositie)
        if (forward && canMove(x, z - movement)) {
            player.move(0, 0, -movement);
        }

        // Achteruit (S) - bekeken vanuit loodrechte positie op vlak (camerapositie)
        if (backward && canMove(x, z + movement)) {
            player.move(0, 0, movement);
        }

        // Links (A)
        if (left && canMove(x - movement, z)) {
            player.move(-movement, 0, 0);
        }

        // Rechts (D)
        if (right && canMove(x + movement, z)) {
            player.move(movement, 0, 0);
        }

        // Controleren of de speler de uitgang bereikt
        checkWin();
    }
}
