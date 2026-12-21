package be.wesley.mazegame;

import com.jme3.app.SimpleApplication;
import com.jme3.material.Material;
import com.jme3.math.ColorRGBA;
import com.jme3.scene.Geometry;
import com.jme3.scene.shape.Box;
import com.jme3.math.Vector3f;

/**
 * Shared game code. Keep platform APIs in their launcher modules.
 */
public class Main extends SimpleApplication {
    // Vloer is 20 eenheden breed (zie later)
    // Ieder vakje wordt dus ongeveer 2,86 eenheden breed (want 7 kolommen).
    private static final float CELL_SIZE = 20f / 7f;

    @Override
    public void simpleInitApp() {

        // STAP 1: Vorm van de vloer maken.

        Box floorBox = new Box(10, 0.2f, 10);

        // STAP 2: Een 3D-object maken.
        // Box beschrijft enkel vorm en afmetingen, geometry maakt er een object van die we in onze wereld kunnen gebruiken
        // "Floor" is de naam die we aan ons object geven

        Geometry floor = new Geometry("Floor", floorBox);

        // STAP 3: materiaal maken
        // Beantwoordt vraag: hoe ziet ons object eruit?
        // Assetmanager beheert de materialen in onze game = assetmanager, path
        Material material = new Material(assetManager, "Common/MatDefs/Misc/Unshaded.j3md");

        // Kleur materiaal = groen
        material.setColor("Color", ColorRGBA.Gray);

        // Koppel groen materiaal aan ons vloerobject
        floor.setMaterial(material);

        // Voeg de vloer toe aan onze 3D-wereld
        rootNode.attachChild(floor);

        // 2D-Array
        // 1 = muur
        // 2 = startpunt
        // 3 = uitgang

        int[][] maze = {
                {1, 1, 1, 1, 1, 1, 1},
                {2, 0, 0, 0, 1, 0, 1},
                {1, 0, 1, 0, 1, 0, 1},
                {1, 0, 1, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 0, 0, 0, 0, 3},
                {1, 1, 1, 1, 1, 1, 1}
        };

        // Buitenste lus (itereert over de rijen)
        for (int row = 0; row < maze.length ; row++) {
            //Binnenste lus (itereert over de kolommen)
            for (int col = 0; col < maze[row].length; col++) {
                if (maze[row][col] == 1){
                    // Vloer loopt van -10 tot 10 (20 breed)
                    // Willen het midden van elk vakje dus col +0,5f * de grootte van elk vakje, maar beginnen van positie -10 (translatie)
                    float x = (col + 0.5f) * CELL_SIZE - 10f;

                    // Ook in diepte centreren van muren
                    float z = (row + 0.5f) * CELL_SIZE - 10f;

                    CreateWall(x , z);
                }
            }
        }

        // Stel de bewegingssnelheid van de camera in
        flyCam.setMoveSpeed(15);

        // Plaats de camera boven de vloer
        // In het midden, vanboven, 30 eenheden op de z-as (resultaat: je ziet de vloer)
        cam.setLocation(new Vector3f(0, 20, 30));

        // Laat de camera naar het midden van de vloer kijken
        cam.lookAt(Vector3f.ZERO, Vector3f.UNIT_Y);

    }

    private void CreateWall(float x, float z)
    {
        // STAP 1: vorm muur maken.
        Box wallBox = new Box(CELL_SIZE / 2f, 1.5f, CELL_SIZE / 2f);

        // STAP 2: maak 3D-object van muur.
        Geometry wall = new Geometry("Wall", wallBox);

        // STAP 3: maak materiaal aan en voeg toe
        Material wallMaterial = new Material(
                assetManager,
                "Common/MatDefs/Misc/Unshaded.j3md"
        );

        wallMaterial.setColor("Color", ColorRGBA.DarkGray);

        wall.setMaterial(wallMaterial);

        // Plaats de muur boven op de vloer
        // 1,5 muurhoogte, 0,2 vloerhoogte (anders in de grond)
        wall.setLocalTranslation(x, 1.7f, z);

        // STAP 4: voeg toe aan onze 3D-wereld
        rootNode.attachChild(wall);

    }


}
