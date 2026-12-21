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

        // Stel de bewegingssnelheid van de camera in
        flyCam.setMoveSpeed(15);

        // Plaats de camera boven de vloer
        // In het midden, vanboven, 30 eenheden op de z-as (resultaat: je ziet de vloer)
        cam.setLocation(new Vector3f(0, 20, 30));

        // Laat de camera naar het midden van de vloer kijken
        cam.lookAt(Vector3f.ZERO, Vector3f.UNIT_Y);
    }


}
