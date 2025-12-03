package ca.utoronto.utm.paint.model.Visitor;

import javafx.scene.canvas.GraphicsContext;
/**
 * This interface represents the Element of the Visitor design pattern.
 * This class calls on accept.
 * Each class implementing this interface must have a method that accepts
 * attributes of DrawingVisitor.
 * @author hakimpo8
 */
public interface DrawnElement {
    public void accept(DrawingVisitor artist, GraphicsContext g);
}
