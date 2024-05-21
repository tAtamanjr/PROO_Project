package DiffusionSimulator.Framework;

import org.dyn4j.geometry.Polygon;
import org.dyn4j.geometry.Vector2;
import org.dyn4j.geometry.Circle;
import org.dyn4j.geometry.Shape;

import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.awt.geom.Line2D;

import static java.awt.Color.ORANGE;

import java.awt.Graphics2D;
import java.awt.Color;

public final class Graphics2DRenderer {
	public static void render(Graphics2D g, Shape shape, double scale, Color color) {
		if (shape == null) return;

		if (color == null) color = ORANGE;
		
		if (shape instanceof Circle) Graphics2DRenderer.render(g, (Circle) shape, scale, color);
		if (shape instanceof Polygon) Graphics2DRenderer.render(g, (Polygon) shape, scale, color);
	}

	public static void render(Graphics2D g, Circle circle, double scale, Color color) {
		double radius = circle.getRadius();
		Vector2 center = circle.getCenter();
		
		double radius2 = 2.0 * radius;
		Ellipse2D.Double c = new Ellipse2D.Double(
			(center.x - radius) * scale,
			(center.y - radius) * scale,
			radius2 * scale,
			radius2 * scale);

		g.setColor(color);
		g.fill(c);
		g.setColor(getOutlineColor(color));
		g.draw(c);

		Line2D.Double l = new Line2D.Double(
				center.x * scale,
				center.y * scale,
				(center.x + radius) * scale,
				center.y * scale);
		g.draw(l);
	}

	public static void render(Graphics2D g, Polygon polygon, double scale, Color color) {
		Vector2[] vertices = polygon.getVertices();
		int l = vertices.length;

		Path2D.Double p = new Path2D.Double();
		p.moveTo(vertices[0].x * scale, vertices[0].y * scale);
		for (int i = 1; i < l; i++) {
			p.lineTo(vertices[i].x * scale, vertices[i].y * scale);
		}
		p.closePath();

		g.setColor(color);
		g.fill(p);
		g.setColor(getOutlineColor(color));
		g.draw(p);

		p = new Path2D.Double();
		p.moveTo(polygon.getCenter().x * scale, polygon.getCenter().y * scale);
		p.lineTo(vertices[0].x * scale, vertices[0].y * scale);
		g.draw(p);
	}

	private static Color getOutlineColor(Color color) {
		Color oc = color.darker();
		return new Color(oc.getRed(), oc.getGreen(), oc.getBlue(), color.getAlpha());
	}
}
