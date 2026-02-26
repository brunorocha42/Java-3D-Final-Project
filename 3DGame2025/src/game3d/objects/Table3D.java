package game3d.objects;

import javax.media.j3d.Appearance;
import javax.media.j3d.Transform3D;
import javax.media.j3d.TransformGroup;
import javax.vecmath.Vector3d;

import com.sun.j3d.utils.geometry.Box;
import com.sun.j3d.utils.geometry.Primitive;

public class Table3D extends TransformGroup {

    public Table3D(float largura, float altura, float profundidade, Appearance app) {
        
        // Flags para texturas e luzes
        int flags = Primitive.GENERATE_NORMALS | Primitive.GENERATE_TEXTURE_COORDS;

        float espessura = altura * 0.05f; 
        float largPerna = largura * 0.07f; 

        //TAMPO SUPERIOR
        Box tampoSup = new Box(largura / 2, espessura / 2, profundidade / 2, flags, app);
        
        Transform3D trTop = new Transform3D();
        trTop.setTranslation(new Vector3d(0.0, altura - (espessura / 2), 0.0));
        TransformGroup tgTop = new TransformGroup(trTop);
        tgTop.addChild(tampoSup);
        this.addChild(tgTop);

        //TAMPO DO MEIO (Prateleira)
        Box tampoMeio = new Box((largura * 0.9f) / 2, espessura / 2, (profundidade * 0.9f) / 2, flags, app);
        
        Transform3D trMid = new Transform3D();
        trMid.setTranslation(new Vector3d(0.0, altura / 2, 0.0));
        TransformGroup tgMid = new TransformGroup(trMid);
        tgMid.addChild(tampoMeio);
        this.addChild(tgMid);

        // PERNAS
        float alturaPerna = altura - espessura;
        
        float posX = (largura / 2) - (largPerna / 2);
        float posZ = (profundidade / 2) - (largPerna / 2);
        
        createLeg(posX, posZ, largPerna, alturaPerna, app, flags);   
        createLeg(-posX, posZ, largPerna, alturaPerna, app, flags);  
        createLeg(posX, -posZ, largPerna, alturaPerna, app, flags);  
        createLeg(-posX, -posZ, largPerna, alturaPerna, app, flags); 
    }

    // Método para criar pernas automaticamente
    private void createLeg(float x, float z, float largura, float altura, Appearance app, int flags) {
        Box perna = new Box(largura / 2, altura / 2, largura / 2, flags, app);
        
        Transform3D tr = new Transform3D();
        tr.setTranslation(new Vector3d(x, altura / 2, z));
        TransformGroup tg = new TransformGroup(tr);
        
        tg.addChild(perna);
        this.addChild(tg);
    }
}