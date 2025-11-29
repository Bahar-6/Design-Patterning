package ca.utoronto.utm.paint.controller;
import ca.utoronto.utm.paint.model.PaintModel;
import ca.utoronto.utm.paint.model.Point;
import ca.utoronto.utm.paint.model.PolylineCommand;
import ca.utoronto.utm.paint.model.SquiggleCommand;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

public class PolylineManipulatorStrategy extends ShapeManipulatorStrategy{

    private SquiggleCommand squiggleCommand;

    PolylineManipulatorStrategy(PaintModel paintModel) {super(paintModel);

    this.squiggleCommand = new SquiggleCommand();

   this.addCommand(squiggleCommand);}

   @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getButton() == MouseButton.PRIMARY){
       this.squiggleCommand.add(new Point((int)e.getX(), (int)e.getY()));
    }
        else {this.squiggleCommand = new SquiggleCommand();
        this.addCommand(squiggleCommand);}

}}

