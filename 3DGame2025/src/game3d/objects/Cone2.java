package game3d.objects; // Confirmei pelo teu print que deve ser este o package

import javax.media.j3d.Appearance;
import javax.media.j3d.GeometryArray;
import javax.media.j3d.Shape3D;
import javax.media.j3d.TriangleFanArray;
import javax.vecmath.Point3f;

import com.sun.j3d.utils.geometry.GeometryInfo;
import com.sun.j3d.utils.geometry.NormalGenerator;

public class Cone2 extends Shape3D {

    public Cone2(int n, float h, float r, Appearance app) {
        
        int fanCounts = n + 2;
        
        // Duas tiras: uma para o cone, outra para a base
        int[] stripVertexCounts = { fanCounts, fanCounts }; 

        TriangleFanArray geom = new TriangleFanArray(fanCounts * 2, GeometryArray.COORDINATES, stripVertexCounts);

        // --- CORREÇÃO AQUI ---
        // Usar parênteses retos [] para criar o array
        Point3f[] coords = new Point3f[fanCounts * 2]; 

        // --- Parte 1: O Cone (Laterais) ---
        coords[0] = new Point3f(0.0f, h, 0.0f); // Topo
        
        double ang = 2.0 * Math.PI / n;
        for (int i = 0; i < n; i++) {
            float x = (float) (r * Math.cos(-ang * i));
            float z = (float) (r * Math.sin(-ang * i));
            coords[i + 1] = new Point3f(x, 0, z);
        }
        coords[n + 1] = new Point3f(coords[1]); // Fechar cone

        // --- Parte 2: A Base (Tampa) ---
        int offset = fanCounts;
        coords[offset] = new Point3f(0.0f, 0.0f, 0.0f); // Centro da base

        // Loop invertido para a normal apontar para baixo
        for (int i = 0; i < n; i++) {
            float x = (float) (r * Math.cos(-ang * (n - i))); 
            float z = (float) (r * Math.sin(-ang * (n - i)));
            coords[offset + i + 1] = new Point3f(x, 0, z);
        }
        coords[offset + n + 1] = new Point3f(coords[offset + 1]); // Fechar base

        geom.setCoordinates(0, coords);

        // Gerar normais
        GeometryInfo gi = new GeometryInfo(geom);
        NormalGenerator ng = new NormalGenerator();
        ng.setCreaseAngle(Math.toRadians(45)); 
        ng.generateNormals(gi);

        this.setGeometry(gi.getGeometryArray());
        this.setAppearance(app);
    }
}