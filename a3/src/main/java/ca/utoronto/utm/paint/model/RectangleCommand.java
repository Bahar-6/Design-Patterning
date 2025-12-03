package ca.utoronto.utm.paint.model;
import ca.utoronto.utm.paint.model.Visitor.DrawingVisitor;
import javafx.scene.canvas.GraphicsContext;
import ca.utoronto.utm.paint.model.Visitor.StringingVisitor;

public class RectangleCommand extends PaintCommand {
	private Point p1,p2;
	public RectangleCommand(Point p1, Point p2){
		this.p1 = p1; this.p2=p2;
		this.setChanged();
		this.notifyObservers();
	}

	public Point getP1() {
		return p1;
	}

	public void setP1(Point p1) {
		this.p1 = p1;
		this.setChanged();
		this.notifyObservers();
	}

	public Point getP2() {
		return p2;
	}

	public void setP2(Point p2) {
		this.p2 = p2;
		this.setChanged();
		this.notifyObservers();
	}

	public Point getTopLeft(){
		return new Point(Math.min(p1.x, p2.x), Math.min(p1.y, p2.y));
	}
	public Point getBottomRight(){
		return new Point(Math.max(p1.x, p2.x), Math.max(p1.y, p2.y));
	}
	public Point getDimensions(){
		Point tl = this.getTopLeft();
		Point br = this.getBottomRight();
		return(new Point(br.x-tl.x, br.y-tl.y));
	}

    /**
     * Since RectangleCommand is an Element, it must take in the accept method
     * so that the visitor DrawingVisitor may visit it.
     * This method calls on drawingVisit.
     * @param artist
     * @author hakimpo8
     */
    @Override
    public void accept(DrawingVisitor artist, GraphicsContext g) {
        artist.drawingVisit(this, g);
    }

    /**
     * Since RectangleCommand is an Element, it must take in the accept method
     * so that the visitor stringVisitor may visit it.
     * This method calls on stringVisit.
     * @param writer
     * @author hakimpo8
     */
    @Override
    public String accept(StringingVisitor writer, String s) {
        return writer.stringVisit(this, s);
    }
}
