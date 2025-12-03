package ca.utoronto.utm.paint.model.Visitor;

import ca.utoronto.utm.paint.model.*;
import javafx.scene.canvas.GraphicsContext;

import java.util.ArrayList;
/**
 * Supposed to represent the Visitor interface of the well known design
 * pattern Visitor.
 * This interface creates a drawingVisit method for each class of PaintCommand.
 * @author hakimpo8
 */
public interface DrawVisitor {
    public void drawingVisit(CircleCommand circle, GraphicsContext g);
    public void drawingVisit(PolylineCommand shape, GraphicsContext g);
    public void drawingVisit(RectangleCommand shape, GraphicsContext g);
    public void drawingVisit(SquiggleCommand shape, GraphicsContext g);
}
