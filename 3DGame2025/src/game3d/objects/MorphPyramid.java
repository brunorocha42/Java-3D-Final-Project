package game3d.objects;

import javax.media.j3d.GeometryArray;
import javax.vecmath.Point3f;
import com.sun.j3d.utils.geometry.GeometryInfo;
import com.sun.j3d.utils.geometry.NormalGenerator;

public class MorphPyramid {

    // Método estático: não precisas de fazer "new MorphPyramid()"
    public static GeometryArray createGeometry(float h) {
        
        // Tamanho da base (0.25f para ser pequena, 1.0f seria grande)
        float b = 0.25f; 
        
        Point3f[] coords = { 
            new Point3f(-b, 0f, b),   // 0: Canto esquerdo-frente
            new Point3f(b, 0f, b),    // 1: Canto direito-frente
            new Point3f(b, 0f, -b),   // 2: Canto direito-tras
            new Point3f(-b, 0f, -b),  // 3: Canto esquerdo-tras
            new Point3f(0f, h, 0f)    // 4: Topo (altura variavel)
        };
        
        int[] coordIndices = {
            0, 1, 2,  // Base 1
            0, 2, 3,  // Base 2
            0, 1, 4,  // Frente
            1, 2, 4,  // Direita
            2, 3, 4,  // Tras
            3, 0, 4   // Esquerda
        };
        
        // Gerar geometria e normais (luz)
        GeometryInfo gi = new GeometryInfo(GeometryInfo.TRIANGLE_ARRAY);
        gi.setCoordinates(coords);
        gi.setCoordinateIndices(coordIndices);
        
        NormalGenerator ng = new NormalGenerator();
        ng.generateNormals(gi);
        
        return gi.getGeometryArray();
    }
}