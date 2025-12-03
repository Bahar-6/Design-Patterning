package ca.utoronto.utm.paint.controller;
import ca.utoronto.utm.paint.model.PaintModel;
import ca.utoronto.utm.paint.model.Point;
import ca.utoronto.utm.paint.model.PolylineCommand;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

/**
 * The purpose of this class is to create PolylineCommand instances so that PaintModel
 * instances can create polylines.
 * @author hakimpo8
 */
public class PolylineManipulatorStrategy extends ShapeManipulatorStrategy{

    private PolylineCommand polylineCommand;
    private PolylineCommand track;

    /**
     * Holds a paintModel to add its created PolylineCommands to so that they are drawn.
     * The purpose of this class is to create PolylineCommand instances so that PaintModel
     * instances can create polylines.
     * @param paintModel
     * @author hakimpo8
     */
    PolylineManipulatorStrategy(PaintModel paintModel) {super(paintModel);

    this.polylineCommand = new PolylineCommand();
   this.addCommand(polylineCommand);
    this.track= new PolylineCommand();
    this.addCommand(this.track);}

   @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getButton() == MouseButton.PRIMARY){
       this.polylineCommand.add(new Point((int)e.getX(), (int)e.getY()));
    }
        else {this.polylineCommand = new PolylineCommand();
        this.addCommand(polylineCommand);}
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        if (this.polylineCommand.getPoints().size() > 0) {
            this.track.clear();
            this.track.add(this.polylineCommand.getPoints().getLast());
        this.track.add(new Point((int)e.getX(), (int)e.getY()));
        }


    }}