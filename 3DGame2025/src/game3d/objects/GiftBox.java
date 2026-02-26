package game3d.objects;

import javax.media.j3d.*;
import javax.vecmath.*;

public class GiftBox extends Shape3D {

    public GiftBox(Appearance app) {
        QuadArray cubo = new QuadArray(24, 
                GeometryArray.COORDINATES | 
                GeometryArray.NORMALS | 
                GeometryArray.TEXTURE_COORDINATE_2);

        // mudei os y: o que era -0.5 passou a 0.0 e o que era 0.5 passou a 1.0
        Point3f[] coords = {
            // frente
            new Point3f(-0.5f, 0.0f,  0.5f), new Point3f( 0.5f, 0.0f,  0.5f),
            new Point3f( 0.5f, 1.0f,  0.5f), new Point3f(-0.5f, 1.0f,  0.5f),
            // tras
            new Point3f( 0.5f, 0.0f, -0.5f), new Point3f(-0.5f, 0.0f, -0.5f),
            new Point3f(-0.5f, 1.0f, -0.5f), new Point3f( 0.5f, 1.0f, -0.5f),
            // direita
            new Point3f( 0.5f, 0.0f,  0.5f), new Point3f( 0.5f, 0.0f, -0.5f),
            new Point3f( 0.5f, 1.0f, -0.5f), new Point3f( 0.5f, 1.0f,  0.5f),
            // esquerda
            new Point3f(-0.5f, 0.0f, -0.5f), new Point3f(-0.5f, 0.0f,  0.5f),
            new Point3f(-0.5f, 1.0f,  0.5f), new Point3f(-0.5f, 1.0f, -0.5f),
            // cima (tudo a 1.0)
            new Point3f(-0.5f, 1.0f,  0.5f), new Point3f( 0.5f, 1.0f,  0.5f),
            new Point3f( 0.5f, 1.0f, -0.5f), new Point3f(-0.5f, 1.0f, -0.5f),
            // baixo (tudo a 0.0)
            new Point3f(-0.5f, 0.0f, -0.5f), new Point3f( 0.5f, 0.0f, -0.5f),
            new Point3f( 0.5f, 0.0f,  0.5f), new Point3f(-0.5f, 0.0f,  0.5f)
        };
        cubo.setCoordinates(0, coords);

        TexCoord2f t0 = new TexCoord2f(0.0f, 0.0f);
        TexCoord2f t1 = new TexCoord2f(1.0f, 0.0f);
        TexCoord2f t2 = new TexCoord2f(1.0f, 1.0f);
        TexCoord2f t3 = new TexCoord2f(0.0f, 1.0f);

        for (int i = 0; i < 24; i += 4) {
            cubo.setTextureCoordinate(0, i,   t0);
            cubo.setTextureCoordinate(0, i+1, t1);
            cubo.setTextureCoordinate(0, i+2, t2);
            cubo.setTextureCoordinate(0, i+3, t3);
        }

        Vector3f nFrente = new Vector3f( 0f,  0f,  1f);
        Vector3f nTras   = new Vector3f( 0f,  0f, -1f);
        Vector3f nDir    = new Vector3f( 1f,  0f,  0f);
        Vector3f nEsq    = new Vector3f(-1f,  0f,  0f);
        Vector3f nCima   = new Vector3f( 0f,  1f,  0f);
        Vector3f nBaixo  = new Vector3f( 0f, -1f,  0f);

        for(int i=0;  i<4;  i++) cubo.setNormal(i, nFrente);
        for(int i=4;  i<8;  i++) cubo.setNormal(i, nTras);
        for(int i=8;  i<12; i++) cubo.setNormal(i, nDir);
        for(int i=12; i<16; i++) cubo.setNormal(i, nEsq);
        for(int i=16; i<20; i++) cubo.setNormal(i, nCima);
        for(int i=20; i<24; i++) cubo.setNormal(i, nBaixo);

        this.setGeometry(cubo);
        this.setAppearance(app);
    }
}