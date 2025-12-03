package ca.utoronto.utm.paint.model.Visitor;

import javafx.scene.canvas.GraphicsContext;

public interface StringElement {
    /**
     * This interface represents the Element of the Visitor design pattern.
     * This class calls on accept.
     * Each class implementing this interface must have a method that accepts
     * attributes of StringingVisitor.
     * @author hakimpo8
     */
        public String accept(StringingVisitor writer, String s);
    }

