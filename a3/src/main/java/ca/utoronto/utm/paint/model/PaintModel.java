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
        String a = "";
        for(PaintCommand command: this.commands){
            s+=command.accept(this.writer, a);
        }
        return s;
    }


    }
