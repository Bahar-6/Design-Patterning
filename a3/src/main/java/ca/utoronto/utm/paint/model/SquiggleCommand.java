package ca.utoronto.utm.paint.model;
import ca.utoronto.utm.paint.model.Visitor.DrawingVisitor;
import javafx.scene.canvas.GraphicsContext;
import java.util.ArrayList;
import ca.utoronto.utm.paint.model.Visitor.StringingVisitor;

public class SquiggleCommand extends PaintCommand {
	private final ArrayList<Point> points=new ArrayList<Point>();
	
	public void add(Point p){ 
		this.points.add(p);
		this.setChanged();
		this.notifyObservers();
	}
	public ArrayList<Point> getPoints(){ return this.points; }

    /**
     * Since SquiggleCommand is an Element, it must take in the accept method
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


