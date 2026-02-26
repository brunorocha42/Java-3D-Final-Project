package game3d.objects;

import javax.media.j3d.Appearance;
import javax.media.j3d.Group;
import javax.media.j3d.Transform3D;
import javax.media.j3d.TransformGroup;
import javax.vecmath.Vector3f;
import com.sun.j3d.utils.geometry.Cylinder;


public class ChristmasTree extends Group {

    public ChristmasTree(float trunkRadius, float trunkHeight, float coneRadius, float coneHeight, Appearance trunkApp, Appearance coneApp) {
        
        Cylinder trunk = new Cylinder(trunkRadius, trunkHeight, Cylinder.GENERATE_NORMALS | Cylinder.GENERATE_TEXTURE_COORDS, trunkApp);

        // posicionar o tronco
        
        Transform3D trunkTrans = new Transform3D();
        trunkTrans.setTranslation(new Vector3f(0.0f, trunkHeight / 2.0f, 0.0f));
        TransformGroup tgTrunk = new TransformGroup(trunkTrans);
        tgTrunk.addChild(trunk);
        
        this.addChild(tgTrunk);

        // aqui usamos o Cone2 que tambem tem de estar no pacote game3d.objects
        Cone2 cone = new Cone2(30, coneHeight, coneRadius, coneApp);

        // posicionar o cone
        // sobe a altura do tronco para ficar pousado em cima dele
        Transform3D coneTrans = new Transform3D();
        coneTrans.setTranslation(new Vector3f(0.0f, trunkHeight, 0.0f));
        TransformGroup tgCone = new TransformGroup(coneTrans);
        tgCone.addChild(cone);

        this.addChild(tgCone);
    }
}