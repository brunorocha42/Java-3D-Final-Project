package game3d.objects;

import javax.media.j3d.Appearance;
import javax.media.j3d.ColoringAttributes;
import javax.media.j3d.PointArray;
import javax.media.j3d.PointAttributes;
import javax.media.j3d.Shape3D;
import javax.vecmath.Color3f;
import javax.vecmath.Point3f;

public class ViewPosition extends Shape3D {
	public ViewPosition(Point3f pos, Color3f color, int size) {

		PointArray geom = new PointArray(1, PointArray.COORDINATES);
		geom.setCoordinate(0, pos);

		Appearance app = new Appearance();
		app.setColoringAttributes(new ColoringAttributes(color, ColoringAttributes.SHADE_FLAT));
		app.setPointAttributes(new PointAttributes(size, true));

		this.setGeometry(geom);
		this.setAppearance(app);
	}
}