package game3d.objects;

import javax.media.j3d.Appearance;
import javax.media.j3d.IndexedTriangleArray; 
import javax.media.j3d.Shape3D;
import javax.vecmath.Point3f;

public class Pyramid extends Shape3D {
    public Pyramid(Appearance app) {

        IndexedTriangleArray geom = new IndexedTriangleArray(5, IndexedTriangleArray.COORDINATES, 18);
        
        Point3f[] coords = { 
                new Point3f(-1f, 0f, 1f),  
                new Point3f(1f, 0f, 1f),   
                new Point3f(1f, 0f, -1f),  
                new Point3f(-1f, 0f, -1f), 
                new Point3f(0f, 1f, 0f)    
        };
        
        geom.setCoordinates(0, coords);
        
        int[] coordIndices = {
                0, 1, 2,
                0, 2, 3,
                0, 1, 4,
                1, 2, 4,
                2, 3, 4,
                3, 0, 4
        };
        
        geom.setCoordinateIndices(0, coordIndices);
        
        this.setGeometry(geom);
        this.setAppearance(app);
    }   
}
