package game3d.objects;

import java.util.ArrayList;
import java.util.List;
import javax.media.j3d.Appearance;
import javax.media.j3d.Shape3D;
import javax.vecmath.Point3f;
import com.sun.j3d.utils.geometry.GeometryInfo;
import com.sun.j3d.utils.geometry.NormalGenerator;

public class DogHouse extends Shape3D {

    public DogHouse(Appearance app) {
        
        List<Point3f> allCoords = new ArrayList<Point3f>();
        List<Integer> stripCountsList = new ArrayList<Integer>();

        // paredes
        addBox(allCoords, stripCountsList, 0f, 0.5f, 0f, 1.0f, 1.0f, 1.5f);

        // telhado
        float roofY = 1.0f; // altura onde comeca o telhado
        float peakY = 1.5f; // altura do bico
        float w = 0.5f;     // metade da largura
        float d = 0.75f;    // metade da profundidade

        // triangulo da frente
        allCoords.add(new Point3f(-w, roofY, d)); // canto esq
        allCoords.add(new Point3f( w, roofY, d)); // canto dir
        allCoords.add(new Point3f( 0, peakY, d)); // bico
        stripCountsList.add(3);

        // triangulo de tras
        allCoords.add(new Point3f( w, roofY, -d)); // canto dir fundo
        allCoords.add(new Point3f(-w, roofY, -d)); // canto esq fundo
        allCoords.add(new Point3f( 0, peakY, -d)); // bico fundo
        stripCountsList.add(3); 

        // telhado lado esquerdo (retangulo inclinado)
        allCoords.add(new Point3f(-w, roofY,  d));
        allCoords.add(new Point3f( 0, peakY,  d));
        allCoords.add(new Point3f( 0, peakY, -d));
        allCoords.add(new Point3f(-w, roofY, -d));
        stripCountsList.add(4); // este ja e quadrado de novo

        // telhado lado direito (retangulo inclinado)
        allCoords.add(new Point3f( 0, peakY,  d));
        allCoords.add(new Point3f( w, roofY,  d));
        allCoords.add(new Point3f( w, roofY, -d));
        allCoords.add(new Point3f( 0, peakY, -d));
        stripCountsList.add(4);


        // --- configurar o geometryinfo ---
        
        GeometryInfo gi = new GeometryInfo(GeometryInfo.POLYGON_ARRAY);
        
        // passar os pontos todos
        gi.setCoordinates(allCoords.toArray(new Point3f[0]));

        // passar a lista de contagens (mistura de 3 e 4)
        int[] strips = new int[stripCountsList.size()];
        for(int i=0; i<strips.length; i++) strips[i] = stripCountsList.get(i);
        gi.setStripCounts(strips);

        // gerar luz e sombras
        NormalGenerator ng = new NormalGenerator();
        ng.generateNormals(gi);

        this.setGeometry(gi.getGeometryArray());
        this.setAppearance(app);
    }

    // a mesma funcao de antes mas agora atualiza tambem os stripcounts
    private void addBox(List<Point3f> coords, List<Integer> strips, float x, float y, float z, float w, float h, float d) {
        float hw = w/2; float hh = h/2; float hd = d/2;
        Point3f[] boxPoints = {
            new Point3f(x-hw, y-hh, z+hd), new Point3f(x+hw, y-hh, z+hd), new Point3f(x+hw, y+hh, z+hd), new Point3f(x-hw, y+hh, z+hd), // frente
            new Point3f(x+hw, y-hh, z-hd), new Point3f(x-hw, y-hh, z-hd), new Point3f(x-hw, y+hh, z-hd), new Point3f(x+hw, y+hh, z-hd), // tras
            new Point3f(x-hw, y-hh, z-hd), new Point3f(x-hw, y-hh, z+hd), new Point3f(x-hw, y+hh, z+hd), new Point3f(x-hw, y+hh, z-hd), // esq
            new Point3f(x+hw, y-hh, z+hd), new Point3f(x+hw, y-hh, z-hd), new Point3f(x+hw, y+hh, z-hd), new Point3f(x+hw, y+hh, z+hd), // dir
            new Point3f(x-hw, y+hh, z+hd), new Point3f(x+hw, y+hh, z+hd), new Point3f(x+hw, y+hh, z-hd), new Point3f(x-hw, y+hh, z-hd), // topo (teto interior)
            new Point3f(x-hw, y-hh, z-hd), new Point3f(x+hw, y-hh, z-hd), new Point3f(x+hw, y-hh, z+hd), new Point3f(x-hw, y-hh, z+hd)  // fundo
        };
        for(Point3f p : boxPoints) {
            coords.add(p);
        }
        // adicionar seis faces de 4 pontos cada
        for(int i=0; i<6; i++) strips.add(4);
    }
}
