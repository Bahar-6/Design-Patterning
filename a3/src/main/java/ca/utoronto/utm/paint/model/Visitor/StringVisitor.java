package ca.utoronto.utm.paint.model.Visitor;

import ca.utoronto.utm.paint.model.CircleCommand;
import ca.utoronto.utm.paint.model.PolylineCommand;
import ca.utoronto.utm.paint.model.RectangleCommand;
import ca.utoronto.utm.paint.model.SquiggleCommand;
import javafx.scene.canvas.GraphicsContext;

public interface StringVisitor {
    /**
     * Supposed to represent the Visitor interface of the well known design
     * pattern Visitor.
     * This interface creates a stringVisit method for each class of PaintCommand.
     * @author hakimpo8
     */
        public String stringVisit(CircleCommand shape, String s);
        public String stringVisit(PolylineCommand shape, String s);
        public String stringVisit(RectangleCommand shape, String s);
        public String stringVisit(SquiggleCommand shape, String s);
}
