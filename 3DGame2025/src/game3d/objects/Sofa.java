package game3d.objects;

import java.util.ArrayList;
import java.util.List;
import javax.media.j3d.Appearance;
import javax.media.j3d.Shape3D;
import javax.vecmath.Point3f;
import com.sun.j3d.utils.geometry.GeometryInfo;
import com.sun.j3d.utils.geometry.NormalGenerator;

public class Sofa extends Shape3D {

    public Sofa(Appearance app) {

    	List<Point3f> allCoords = new ArrayList<Point3f>();

        //assento
        addBox(allCoords, 0f, 0.25f, 0f, 2.0f, 0.5f, 1.0f);

        //encosto 
        addBox(allCoords, 0f, 0.75f, 0.4f, 2.0f, 0.8f, 0.2f);

        //braco esquerdo
        addBox(allCoords, -0.9f, 0.5f, 0f, 0.2f, 0.5f, 1.0f);

        //braco direito
        addBox(allCoords, 0.9f, 0.5f, 0f, 0.2f, 0.5f, 1.0f);

        // --- geometryinfo ---
        
        GeometryInfo gi = new GeometryInfo(GeometryInfo.POLYGON_ARRAY);
        
        Point3f[] coordsArray = allCoords.toArray(new Point3f[0]);
        gi.setCoordinates(coordsArray);

        // definir os stripcounts

     // definir os stripcounts
        int numFaces = (6 * 4); // 4 caixas, 6 faces cada = 24 faces no total
        int[] stripCounts = new int[numFaces];
        for(int i=0; i<numFaces; i++) {
            stripCounts[i] = 4; // cada poligono tem 4 vertices
        }
        gi.setStripCounts(stripCounts);

        //normais
        NormalGenerator ng = new NormalGenerator();
        ng.generateNormals(gi);

        this.setGeometry(gi.getGeometryArray());
        this.setAppearance(app);
    }

    //criar os pontos
    private void addBox(List<Point3f> coords, float x, float y, float z, float w, float h, float d) {
        float hw = w/2; // meia largura
        float hh = h/2; // meia altura
        float hd = d/2; // meia profundidade

        Point3f[] boxPoints = {
            // frente
            new Point3f(x-hw, y-hh, z+hd), new Point3f(x+hw, y-hh, z+hd),
            new Point3f(x+hw, y+hh, z+hd), new Point3f(x-hw, y+hh, z+hd),
            // tras
            new Point3f(x+hw, y-hh, z-hd), new Point3f(x-hw, y-hh, z-hd),
            new Point3f(x-hw, y+hh, z-hd), new Point3f(x+hw, y+hh, z-hd),
            // esquerda
            new Point3f(x-hw, y-hh, z-hd), new Point3f(x-hw, y-hh, z+hd),
            new Point3f(x-hw, y+hh, z+hd), new Point3f(x-hw, y+hh, z-hd),
            // direita
            new Point3f(x+hw, y-hh, z+hd), new Point3f(x+hw, y-hh, z-hd),
            new Point3f(x+hw, y+hh, z-hd), new Point3f(x+hw, y+hh, z+hd),
            // topo
            new Point3f(x-hw, y+hh, z+hd), new Point3f(x+hw, y+hh, z+hd),
            new Point3f(x+hw, y+hh, z-hd), new Point3f(x-hw, y+hh, z-hd),
            // fundo
            new Point3f(x-hw, y-hh, z-hd), new Point3f(x+hw, y-hh, z-hd),
            new Point3f(x+hw, y-hh, z+hd), new Point3f(x-hw, y-hh, z+hd)
        };

        for(Point3f p : boxPoints) coords.add(p);
    }
}
