package ca.utoronto.utm.paint.controller;
import ca.utoronto.utm.paint.model.PaintModel;
import ca.utoronto.utm.paint.model.Point;
import ca.utoronto.utm.paint.model.PolylineCommand;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

public class PolylineManipulatorStrategy extends ShapeManipulatorStrategy{

    private PolylineCommand polylineCommand;
    private PolylineCommand track;

    PolylineManipulatorStrategy(PaintModel paintModel) {super(paintModel);

    this.polylineCommand = new PolylineCommand();

   this.addCommand(polylineCommand);}

   @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getButton() == MouseButton.PRIMARY){
       this.polylineCommand.add(new Point((int)e.getX(), (int)e.getY()));
    }
        else {this.polylineCommand = new PolylineCommand();
        this.addCommand(polylineCommand);}
    this.track = new PolylineCommand();
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        if (this.polylineCommand.getPoints().size() > 0) {
            this.track.clear();
            this.track.add(this.polylineCommand.getPoints().getLast());
        this.track.add(new Point((int)e.getX(), (int)e.getY()));
        this.addCommand(track);
        }


    }}