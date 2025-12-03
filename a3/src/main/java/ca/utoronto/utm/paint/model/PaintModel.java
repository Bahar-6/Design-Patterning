package ca.utoronto.utm.paint.model;

import java.util.ArrayList;
import java.util.Observable;
import java.util.Observer;

import ca.utoronto.utm.paint.model.Visitor.DrawingVisitor;
import ca.utoronto.utm.paint.model.Visitor.StringVisitor;
import ca.utoronto.utm.paint.model.Visitor.StringingVisitor;
import javafx.scene.canvas.GraphicsContext;

public class PaintModel extends Observable implements Observer {

	public void addCommand(PaintCommand command){
		this.commands.add(command);
		command.addObserver(this);
		this.setChanged();
		this.notifyObservers();
	}
	
	private final ArrayList<PaintCommand> commands = new ArrayList<PaintCommand>();
    private DrawingVisitor artist=new DrawingVisitor();
    private StringingVisitor writer= new StringingVisitor();

    /**
     * Uses artist to visit each command and paint each shape described by the commands
     * attributes.
     * @author hakimpo8
     */
	public void visitAllDraw(GraphicsContext g) {
		for(PaintCommand command: this.commands){
            command.accept(this.artist,g);
		}
	}
	
	/**
	 * We Observe our model components, the PaintCommands
	 */
	@Override
	public void update(Observable o, Object arg) {
		this.setChanged();
		this.notifyObservers();
	}

    /**
     * Uses writer to visit each command and write their string
     * to be saved.
     * @author hakimpo8
     * */
    public String visitAllWrite(){
        String s = "";
        for(PaintCommand command: this.commands){
            s+=command.accept(this.writer, s);
        }
        return s;
    }

    /**
     * @return the PaintFileFormat String for this model
     */
    public String getPaintFileString(){
        String s = "";
        s+="Paint Save File Version 1.0\n";
        for(PaintCommand command: this.commands){
            if (command instanceof CircleCommand){
                s+="Circle\n";
                s+=command.toString();
                Point center = ((CircleCommand) command).getCentre();
                s+="\tcenter:(" + center.x + "," + center.y + ")\n";
                s+="\tradius:" + ((CircleCommand) command).getRadius() +"\n";
                s+="End Circle\n";
            }
            else if (command instanceof PolylineCommand){
                s+="Polyline\n";
                s+=command.toString();
                s+="\tpoints\n";
                for (Point point:((PolylineCommand) command).getPoints()){
                    s+="\t\tpoint:(" + point.x + "," + point.y +")\n";
                }
                s+="\tend points\n";
                s+="End Polyline\n";
            }
            else if (command instanceof RectangleCommand){
                s+="Rectangle\n";
                s+=command.toString();
                Point p1 = ((RectangleCommand) command).getP1();
                Point p2 = ((RectangleCommand) command).getP2();
                s+="\tp1:(" + p1.x + "," + p1.y + ")\n";
                s+="\tp2:(" + p2.x + "," + p2.y + ")\n";
                s+="End Rectangle\n";
            }
            else{
                s+="Squiggle\n";
                s+=command.toString();
                s+="\tpoints\n";
                for (Point point:((SquiggleCommand)command).getPoints()){
                    s+="\t\tpoint:(" + point.x + "," + point.y +")\n";}
                    s+="\tend points\n";
                s+="End Squiggle\n";
            }
        }
        s+="End Paint Save File";
        return s;
    }
}
