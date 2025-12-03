package ca.utoronto.utm.paint.model.Visitor;

import ca.utoronto.utm.paint.model.*;
import javafx.scene.canvas.GraphicsContext;

public class StringingVisitor {
    public String stringVisit(CircleCommand command, String s){
        s+="Circle\n";
        s+=command.toString();
        Point center = command.getCentre();
        s+="\tcenter:(" + center.x + "," + center.y + ")\n";
        s+="\tradius:" + command.getRadius() +"\n";
        s+="End Circle\n";
        return s;
    }

    public String stringVisit(PolylineCommand command, String s){
        s+="Polyline\n";
        s+=command.toString();
        s+="\tpoints\n";
        for (Point point:command.getPoints()){
            s+="\t\tpoint:(" + point.x + "," + point.y +")\n";
        }
        s+="\tend points\n";
        s+="End Polyline\n";
        return s;
    }

    public String stringVisit(RectangleCommand command, String s){
        s+="Rectangle\n";
        s+=command.toString();
        Point p1 = command.getP1();
        Point p2 = command.getP2();
        s+="\tp1:(" + p1.x + "," + p1.y + ")\n";
        s+="\tp2:(" + p2.x + "," + p2.y + ")\n";
        s+="End Rectangle\n";
        return s;
    }

    public String stringVisit(SquiggleCommand command, String s){
        s+="Squiggle\n";
        s+=command.toString();
        s+="\tpoints\n";
        for (Point point:command.getPoints()){
            s+="\t\tpoint:(" + point.x + "," + point.y +")\n";}
        s+="\tend points\n";
        s+="End Squiggle\n";
        return s;
    }
}
