package ca.utoronto.utm.paint.model;
import ca.utoronto.utm.paint.model.Visitor.DrawingVisitor;
import javafx.scene.canvas.GraphicsContext;
import ca.utoronto.utm.paint.model.Visitor.StringingVisitor;

public class CircleCommand extends PaintCommand {
	private Point centre;
	private int radius;
    private DrawingVisitor artist;
	
	public CircleCommand(Point centre, int radius){
		this.centre = centre;
		this.radius = radius;
	}
	public Point getCentre() { return centre; }
	public void setCentre(Point centre) { 
		this.centre = centre; 
		this.setChanged();
		this.notifyObservers();
	}
	public int getRadius() { return radius; }
	public void setRadius(int radius) { 
		this.radius = radius; 
		this.setChanged();
		this.notifyObservers();
	}

    /**
     * Since CircleCommand is an Element, it must take in the accept method
     * so that the visitor DrawingVisitor may visit it.
     * This method calls on drawingVisit.
     * @param artist
     * @author hakimpo8
     */
    @Override
    public void accept(DrawingVisitor artist, GraphicsContext g) {
        artist.drawingVisit(this, g);
    }

    /**
     * Since CircleCommand is an Element, it must take in the accept method
     * so that the visitor stringVisitor may visit it.
     * This method calls on stringVisit.
     * @param writer
     * @author hakimpo8
     */
    @Override
    public String accept(StringingVisitor writer, String s) {
        return writer.stringVisit(this, s);
    }
}
