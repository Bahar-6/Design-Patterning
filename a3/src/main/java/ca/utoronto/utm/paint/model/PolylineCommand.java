package ca.utoronto.utm.paint.model;

import ca.utoronto.utm.paint.model.Visitor.DrawingVisitor;
import javafx.scene.canvas.GraphicsContext;
import ca.utoronto.utm.paint.model.Visitor.StringingVisitor;
import java.util.ArrayList;

/**
 * The purpose of this class is to create commands so that polylines are
 * created in the paint program.
 * @author hakimpo8
 */
public class PolylineCommand extends PaintCommand{
    private final ArrayList<Point> points=new ArrayList<Point>();

    /**
     * The purpose of this method is to clear out all points that the commands
     * points parameter holds.
     * @author hakimpo8
     */
    public void clear(){
        this.points.clear();
        this.setChanged();
        this.notifyObservers();
    }

    public void add(Point p){
        this.points.add(p);
        this.setChanged();
        this.notifyObservers();
    }
    public ArrayList<Point> getPoints(){ return this.points; }

    /**
     * Since PolylineCommand is an Element, it must take in the accept method
     * so that the visitor DrawingVisitor may visit it.
     * This method calls on drawingVisit.
     * @param artist
     * @author hakimpo8
     */
    public void accept(DrawingVisitor artist, GraphicsContext g) {
        artist.drawingVisit(this, g);
    }

    /**
     * Since PolylineCommand is an Element, it must take in the accept method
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
