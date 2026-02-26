package game3d.objects;

import javax.media.j3d.Appearance;
import javax.media.j3d.ColoringAttributes;
import javax.media.j3d.PolygonAttributes;
import javax.media.j3d.QuadArray;
import javax.media.j3d.Shape3D;
import javax.vecmath.Color3f;
import javax.vecmath.Point3f;

public class Floor_2025 extends Shape3D {
	// This class generates a 3D object that represents a floor composed of mosaic
	// tiles. The constructor parameters allow configuring both the number of tiles
	// and their visual appearance, which can be rendered either as solid or
	// wireframe.
	// This object is particularly useful to include in a 3D scene as a visual
	// reference for the floor plane, helping to provide scale and spatial
	// orientation.

	public Floor_2025(int divisions, float min, float max, Color3f color1, Color3f color2, boolean solid) {

		// Row X
		int m = divisions;
		float a = min;
		float b = max;
		float divX = (b - a) / m;

		// Row Y
		int n = divisions;
		float c = min;
		float d = max;
		float divZ = (d - c) / n;

		int totalCoords = m * n * 4;

		Point3f[] coords = new Point3f[totalCoords];
		Color3f[] colors = new Color3f[totalCoords];

		int index = 0;
		boolean invert = true; // Flag to invert the color
		for (int i = 0; i < m; i++) {
			for (int j = 0; j < n; j++) {
				// Vertex 0
				float x = a + i * divX;
				float z = c + j * divZ;
				float y = 0f;
				coords[index] = new Point3f(x, y, z);
				colors[index] = (invert ? color1 : color2);
				index++;

				// Vertex 1
				x = a + i * divX;
				z = c + (j + 1) * divZ;
				coords[index] = new Point3f(x, y, z);
				colors[index] = (invert ? color1 : color2);
				index++;

				// Vertex 2
				x = a + (i + 1) * divX;
				z = c + (j + 1) * divZ;
				coords[index] = new Point3f(x, y, z);
				colors[index] = (invert ? color1 : color2);
				index++;

				// Vertex 3
				x = a + (i + 1) * divX;
				z = c + j * divZ;
				coords[index] = new Point3f(x, y, z);
				colors[index] = (invert ? color1 : color2);
				index++;

				invert = !invert;
			}
			if (divisions % 2 == 0)
				invert = !invert;
		}

		QuadArray geom = null;

		Appearance app = new Appearance();
		PolygonAttributes pa = new PolygonAttributes();

		if (solid) {
			// Creates the geom informing that has coordinates and vertex colors.
			// Renders the polygons using the colors of the vertices.
			geom = new QuadArray(totalCoords, QuadArray.COORDINATES | QuadArray.COLOR_3);
			geom.setColors(0, colors);
			pa.setPolygonMode(PolygonAttributes.POLYGON_FILL);
			pa.setCullFace(PolygonAttributes.CULL_NONE);
		} else {
			// Creates the geom informing that only has coordinates.
			// Renders the polygon edges only using color1.
			geom = new QuadArray(totalCoords, QuadArray.COORDINATES);
			pa.setPolygonMode(PolygonAttributes.POLYGON_LINE);
			app.setColoringAttributes(new ColoringAttributes(color1, ColoringAttributes.SHADE_FLAT));
		}

		// Add coordinates
		geom.setCoordinates(0, coords);
		// Configure appearance
		app.setPolygonAttributes(pa);

		// Configuration of the Shape3D object
		this.setGeometry(geom);
		this.setAppearance(app);
	}
}
