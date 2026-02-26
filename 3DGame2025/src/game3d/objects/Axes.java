package game3d.objects;

import javax.media.j3d.Appearance;
import javax.media.j3d.ColoringAttributes;
import javax.media.j3d.LineArray;
import javax.media.j3d.LineAttributes;
import javax.media.j3d.Shape3D;
import javax.vecmath.Color3f;
import javax.vecmath.Point3f;

public class Axes extends Shape3D {

	public Axes(Color3f color, int thickness, float length) {
		
		LineArray la = new LineArray(6, LineArray.COORDINATES);
		
		//X
		la.setCoordinate(0, new Point3f(0f, 0f, 0f));
		la.setCoordinate(1, new Point3f(length, 0f, 0f));
		
		//Y
		la.setCoordinate(2, new Point3f(0f, 0f, 0f));
		la.setCoordinate(3, new Point3f(0f, length, 0f));
		
		//Z
		la.setCoordinate(4, new Point3f(0f, 0f, 0f));
		la.setCoordinate(5, new Point3f(0f, 0f, length));

		this.setGeometry(la);
		
		Appearance app = new Appearance();
		app.setColoringAttributes(new ColoringAttributes(color, ColoringAttributes.SHADE_FLAT));
		app.setLineAttributes(new LineAttributes(thickness, LineAttributes.PATTERN_SOLID, true));
		
		this.setAppearance(app);
	}

}
