package ca.utoronto.utm.paint.model;

import javafx.scene.canvas.GraphicsContext;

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

    @Override
    public void execute(GraphicsContext g) {
        ArrayList<Point> points = this.getPoints();
        g.setStroke(this.getColor());
        for(int i=0;i<points.size()-1;i++){
            Point p1 = points.get(i);
            Point p2 = points.get(i+1);

            g.strokeLine(p1.x, p1.y, p2.x, p2.y);
        }

    }}
