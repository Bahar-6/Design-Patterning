package ca.utoronto.utm.paint.model.Visitor;

import ca.utoronto.utm.paint.model.*;
import javafx.scene.canvas.GraphicsContext;

import java.util.ArrayList;
/**
 * Since PolylineCommand is an Element, it must take in the accept method
 * so that the visitor DrawingVisitor may visit it.
 * This class calls on drawingVisit for each different type of PaintCommand.
 * @author hakimpo8
 */

public class DrawingVisitor implements  DrawVisitor {

    @Override
    public void drawingVisit(CircleCommand circle, GraphicsContext g) {
            int x =((CircleCommand) circle).getCentre().x;
            int y = ((CircleCommand)circle).getCentre().y;
            int radius =((CircleCommand) circle).getRadius();
        if(circle.isFill()){
                g.setFill(circle.getColor());
                g.fillOval(x-radius, y-radius, 2*radius, 2*radius);
            } else {
                g.setStroke(circle.getColor());
                g.strokeOval(x-radius, y-radius, 2*radius, 2*radius);
            }
        }

    @Override
    public void drawingVisit(PolylineCommand shape, GraphicsContext g) {
            ArrayList<Point> points = shape.getPoints();
            g.setStroke(shape.getColor());
            for(int i=0;i<points.size()-1;i++){
                Point p1 = points.get(i);
                Point p2 = points.get(i+1);

                g.strokeLine(p1.x, p1.y, p2.x, p2.y);
            }

        }

    @Override
    public void drawingVisit(RectangleCommand shape, GraphicsContext g) {
        Point topLeft = shape.getTopLeft();
        Point dimensions = shape.getDimensions();
        if(shape.isFill()){
            g.setFill(shape.getColor());
            g.fillRect(topLeft.x, topLeft.y, dimensions.x, dimensions.y);
        } else {
            g.setStroke(shape.getColor());
            g.strokeRect(topLeft.x, topLeft.y, dimensions.x, dimensions.y);
        }
    }

    @Override
    public void drawingVisit(SquiggleCommand shape, GraphicsContext g) {
        ArrayList<Point> points = shape.getPoints();
        g.setStroke(shape.getColor());
        for(int i=0;i<points.size()-1;i++){
            Point p1 = points.get(i);
            Point p2 = points.get(i+1);

            g.strokeLine(p1.x, p1.y, p2.x, p2.y);
        }
    }}

