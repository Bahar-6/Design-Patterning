package ca.utoronto.utm.paint.controller;
import ca.utoronto.utm.paint.model.PaintModel;
import ca.utoronto.utm.paint.model.Point;
import ca.utoronto.utm.paint.model.PolylineCommand;
import ca.utoronto.utm.paint.model.SquiggleCommand;
import javafx.scene.input.MouseEvent;

public class PolylineManipulatorStrategy extends ShapeManipulatorStrategy{

   PolylineManipulatorStrategy(PaintModel paintModel) {super(paintModel);}

    private SquiggleCommand squiggleCommand = new SquiggleCommand();

   @Override
    public void mouseClicked(MouseEvent e) {
       this.squiggleCommand.add(new Point((int)e.getX(), (int)e.getY()));
    }

    public void mouseMoved(MouseEvent e) {
       this.squiggleCommand.add(new Point((int)e.getX(), (int)e.getY()));
    }

    @Override
    public void mousePressed(MouseEvent e) {
        this.addCommand(squiggleCommand);
        this.mouseClicked(e);
    }
}

