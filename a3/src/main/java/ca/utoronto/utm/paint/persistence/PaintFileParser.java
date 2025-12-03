package ca.utoronto.utm.paint.persistence;

import ca.utoronto.utm.paint.model.*;
import javafx.scene.paint.Color;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/**
 * Parse a file in Version 1.0 PaintSaveFile format. An instance of this class
 * understands the paint save file format, storing information about
 * its effort to parse a file. After a successful parse, an instance
 * will have an ArrayList of PaintCommand suitable for rendering.
 * If there is an error in the parse, the instance stores information
 * about the error. For more on the format of Version 1.0 of the paint 
 * save file format, see the associated documentation.
 * 
 * @author 
 *
 */
public class PaintFileParser {
	private int lineNumber = 0; // the current line being parsed
	private String errorMessage =""; // error encountered during parse
	private PaintModel paintModel;
	private boolean isParsed=false; // whether the parse succeeded
	/**
	 * Below are Patterns used in parsing 
	 */
	private Pattern pFileStart=Pattern.compile("^PaintSaveFileVersion1.0$");
	private Pattern pFileEnd=Pattern.compile("^EndPaintSaveFile$");

	private Pattern pCircleStart=Pattern.compile("^Circle$");
	private Pattern pCircleEnd=Pattern.compile("^EndCircle$");

    private Pattern pPolylineStart=Pattern.compile("^Polyline$");
    private Pattern pPolylineEnd=Pattern.compile("^EndPolyline$");

    private Pattern pRectangleStart=Pattern.compile("^Rectangle$");
    private Pattern pRectangleEnd=Pattern.compile("^EndRectangle$");

    private Pattern pSquiggleStart=Pattern.compile("^Squiggle$");
    private Pattern pSquiggleEnd=Pattern.compile("^EndSquiggle$");

    private Pattern pColor=Pattern.compile("^color:(\\d{1,3}|0\\.\\d+),(\\d{1,3}|0\\.\\d+),(\\d{1,3}|0\\.\\d+)$");
    private Pattern pFilled=Pattern.compile("^filled:(true|false)$");

    private Pattern pCenter=Pattern.compile("^center:\\(\\d{1,3},\\d{1,3}\\)$");
    private Pattern pRadius=Pattern.compile("^radius:\\d{1,3}$");

    private Pattern pPointsWordStart=Pattern.compile("^points$");
    private Pattern pPointsWordEnd=Pattern.compile("^endpoints$");
    private Pattern pPoints=Pattern.compile("^point:\\(\\d{1,3},\\d{1,3}\\)$");

    private Pattern pTrueEnd=Pattern.compile("");

    private Pattern pP1Rect=Pattern.compile("^p1:\\(\\d{1,3},\\d{1,3}\\)$");
    private Pattern pP2Rect=Pattern.compile("^p2:\\(\\d{1,3},\\d{1,3}\\)$");

    // ADD MORE!!
	
	/**
	 * Store an appropriate error message in this, including 
	 * lineNumber where the error occurred.
	 * @param mesg
	 */
	private void error(String mesg){
		this.errorMessage = "Error in line "+lineNumber+" "+mesg;
	}
	
	/**
	 * 
	 * @return the error message resulting from an unsuccessful parse
	 */
	public String getErrorMessage(){
		return this.errorMessage;
	}

    /**
     * @return the PaintModel associated with parsing the file
     */
    public PaintModel getPaintModel() { return this.paintModel; }

    /**
     * @return whether the file parsed successfully
     */
    public boolean isParsed(){
        return this.isParsed;
    }

    /**
	 * Parse the specified file
	 * @param fileName
	 * @return
	 */
	public boolean parse(String fileName){
		boolean retVal = false;
		BufferedReader br = null;
		try {
			br = new BufferedReader(new FileReader(fileName));
			PaintModel pm = new PaintModel();
			retVal = this.parse(br, pm);
		} catch (FileNotFoundException e) {
			error("File Not Found: "+fileName);
		} finally {
			try { br.close(); } catch (Exception e){};
		}
        this.isParsed = retVal;
		return retVal;
	}


	/**
	 * Parse the inputStream as a Paint Save File Format file.
	 * The result of the parse is stored as an ArrayList of Paint command.
	 * If the parse was not successful, this.errorMessage is appropriately
	 * set, with a useful error message.
	 * 
	 * @param inputStream the open file to parse
	 * @param paintModel the paint model to add the commands to
	 * @return whether the complete file was successfully parsed
	 */
	public boolean parse(BufferedReader inputStream, PaintModel paintModel) {
		this.paintModel = paintModel;
		this.errorMessage="";
		
		// During the parse, we will be building one of the 
		// following commands. As we parse the file, we modify 
		// the appropriate command.
		
		CircleCommand circleCommand = null;
		RectangleCommand rectangleCommand = null;
		SquiggleCommand squiggleCommand = null;
        PolylineCommand polylineCommand = null;
	
		try {	
			int state=0; Matcher m; String l;
			
			this.lineNumber=0;
			while ((l = inputStream.readLine()) != null) {
				this.lineNumber++;
                l = l.replaceAll("\\s+","");
				switch(state){
					case 0:
						m=pFileStart.matcher(l);
						if(m.matches()){
							state=1;
							break;
						}
						error("Expected Start of Paint Save File");
						return false;
					case 1:
						m=pCircleStart.matcher(l);
						if(m.matches()){
							circleCommand = new CircleCommand(null, 0);
							state=2; 
							break;
						}
                        m=pPolylineStart.matcher(l);
                        if(m.matches()){
                            polylineCommand = new PolylineCommand();
                            state=7;
                            break;
                        }
                        m=pRectangleStart.matcher(l);
                        if(m.matches()){
                            rectangleCommand = new RectangleCommand(null, null);
                            state=12;
                            break;
                        }
                        m=pSquiggleStart.matcher(l);
                        if(m.matches()){
                            squiggleCommand = new SquiggleCommand();
                            state=17;
                            break;
                        }
                        m=pFileEnd.matcher(l);
                        if(m.matches()){
                            state=22;
                            break;
                        }

                        m=pTrueEnd.matcher(l);
                        if(m.matches()){
                            state=1;
                            break;

                        }
                        error("Expected Start of Shape or End Paint Save File");
                        return false;


					case 2:
                    m= pColor.matcher(l);

                    if(m.matches()){
                        String[] colors = l.split(",");
                        Float r = Float.parseFloat(colors[0].substring(6));
                        Float g = Float.parseFloat(colors[1]);
                        Float b = Float.parseFloat(colors[2]);
                        int intr =-1;
                        int intg=-1;
                        int intb=-1;
                        if(r<1 && g<1 && b<1){
                        intr =  (int) (r*256);
                        intg = (int)(g*256);
                        intb = (int)(b*256);}
                        else{
                            intr = r.intValue();
                            intg = g.intValue();
                            intb = b.intValue();
                        }
                        if ((0 <= r && r <= 255) && (0 <= g && g <= 255) && (0 <= b && b<= 255))
                        {
                        Color rbged = Color.rgb(intr, intg, intb);
                        circleCommand.setColor(rbged);
                        state=3;
                        break;}
                    }
                    error("Expected Circle color");
                    return false;

                    case 3:
                    m = pFilled.matcher(l);
                    if(m.matches()){
                        boolean filled = l.toString().contains("true");
                        circleCommand.setFill(filled);
                        state=4;
                        break;}
                    error("Expected Circle filled");
                    return false;

                    case 4:
                    m = pCenter.matcher(l);
                    if(m.matches()){
                    String[] intwo = l.split(",");
                    int x = Integer.valueOf(intwo[0].replaceAll("\\D", ""));
                    int y = Integer.valueOf(intwo[1].replaceAll("\\D", ""));
                    circleCommand.setCentre(new Point(x, y));
                    state=5;
                    break;}
                    error("Expected Circle center");
                    return false;

                    case 5:
                        m = pRadius.matcher(l);
                        if(m.matches()){
                            int radius = Integer.valueOf(l.toString().substring(7));
                            circleCommand.setRadius(radius);
                            state=6;
                            break;}
                        error("Expected Circle Radius");
                    return false;

                    case 6:
                        m=pCircleEnd.matcher(l);
                        if(m.matches()){
                            this.paintModel.addCommand(circleCommand);
                            state=1;
                            break;
                        }
                        error("Expected End Circle");
                    return false;

                    case 7:
                        m= pColor.matcher(l);
                        if(m.matches()){
                        String[] colors = l.split(",");
                        Float r = Float.parseFloat(colors[0].substring(6));
                        Float g = Float.parseFloat(colors[1]);
                        Float b = Float.parseFloat(colors[2]);
                        int intr =-1;
                        int intg=-1;
                        int intb=-1;
                        if(r<1 && g<1 && b<1){
                            intr =  (int) (r*256);
                            intg = (int)(g*256);
                            intb = (int)(b*256);}
                        else{
                            intr = r.intValue();
                            intg = g.intValue();
                            intb = b.intValue();
                        }
                        if ((0 <= r && r <= 255) && (0 <= g && g <= 255) && (0 <= b && b<= 255))
                        {
                            Color rbged = Color.rgb(intr, intg, intb);
                            polylineCommand.setColor(rbged);
                            state=8;
                            break;}
                    }
                    error("Expected Polyline color");
                    return false;

                    case 8:
                        m = pFilled.matcher(l);
                        if(m.matches()){
                            boolean filled = l.toString().contains("true");
                            polylineCommand.setFill(filled);
                            state=9;
                            break;}
                        error("Expected Polyline filled");
                        return false;

                    case 9:
                        m = pPointsWordStart.matcher(l);
                        if(m.matches()){
                            state=10;
                            break;}
                        error("Expected Polyline points");
                        return false;

                    case 10:
                        m = pPoints.matcher(l);
                        if(m.matches()){
                            String[] intwo = l.split(",");
                            int x = Integer.valueOf(intwo[0].replaceAll("\\D", ""));
                            int y = Integer.valueOf(intwo[1].replaceAll("\\D", ""));
                            polylineCommand.add(new Point(x, y));
                            state=10;
                            break;
                        }
                        m =  pPointsWordEnd.matcher(l);
                        if(m.matches()){
                            state=11;
                            break;
                        }
                        error("Expected Polyline point or end points");
                        return false;

                    case 11:
                        m = pPolylineEnd.matcher(l);
                        if(m.matches()){
                            this.paintModel.addCommand(polylineCommand);
                            state=1;
                            break;
                        }
                        error("Expected End Polyline");
                    return false;

                    case 12:
                        m= pColor.matcher(l);
                        if(m.matches()){
                            String[] colors = l.split(",");
                            Float r = Float.parseFloat(colors[0].substring(6));
                            Float g = Float.parseFloat(colors[1]);
                            Float b = Float.parseFloat(colors[2]);
                            int intr =-1;
                            int intg=-1;
                            int intb=-1;
                            if(r<1 && g<1 && b<1){
                                intr =  (int) (r*256);
                                intg = (int)(g*256);
                                intb = (int)(b*256);}
                            else{
                                intr = r.intValue();
                                intg = g.intValue();
                                intb = b.intValue();
                            }
                            if ((0 <= r && r <= 255) && (0 <= g && g <= 255) && (0 <= b && b<= 255))
                            {
                                Color rbged = Color.rgb(intr, intg, intb);
                                rectangleCommand.setColor(rbged);
                                state=13;
                                break;}
                        }
                        error("Expected Rectangle color");
                        return false;

                    case 13:
                        m = pFilled.matcher(l);
                        if(m.matches()){
                            boolean filled = l.toString().contains("true");
                            rectangleCommand.setFill(filled);
                            state=14;
                            break;}
                        error("Expected Rectangle filled");
                        return false;

                    case 14:
                        m = pP1Rect.matcher(l);
                        if(m.matches()){
                            String[] intwo = l.split(",");
                            int x = Integer.valueOf(intwo[0].toString().substring(4));
                            int y = Integer.valueOf(intwo[1].replaceAll("\\D", ""));
                            rectangleCommand.setP1(new Point(x, y));
                            state=15;
                            break;}
                        error("Expected Rectangle p1");
                        return false;

                    case 15:
                        m = pP2Rect.matcher(l);
                        if(m.matches()){
                            String[] intwo = l.split(",");
                            int x = Integer.valueOf(intwo[0].toString().substring(4));
                            int y = Integer.valueOf(intwo[1].replaceAll("\\D", ""));
                            rectangleCommand.setP2(new Point(x, y));
                            state=16;
                            break;}
                        error("Expected Rectangle p2");
                        return false;

                    case 16:
                        m = pRectangleEnd.matcher(l);
                        if(m.matches()){
                            this.paintModel.addCommand(rectangleCommand);
                            state=1;
                            break;
                        }
                        error("Expected End Rectangle");
                        return false;

                    case 17:
                        m= pColor.matcher(l);
                        if(m.matches()){
                            String[] colors = l.split(",");
                            Float r = Float.parseFloat(colors[0].substring(6));
                            Float g = Float.parseFloat(colors[1]);
                            Float b = Float.parseFloat(colors[2]);
                            int intr =-1;
                            int intg=-1;
                            int intb=-1;
                            if(r<1 && g<1 && b<1){
                                intr =  (int) (r*256);
                                intg = (int)(g*256);
                                intb = (int)(b*256);}
                            else{
                                intr = r.intValue();
                                intg = g.intValue();
                                intb = b.intValue();
                            }
                            if ((0 <= r && r <= 255) && (0 <= g && g <= 255) && (0 <= b && b<= 255))
                            {
                                Color rbged = Color.rgb(intr, intg, intb);
                                squiggleCommand.setColor(rbged);
                                state=18;
                                break;}
                        }
                        error("Expected Squiggle color");
                        return false;

                    case 18:
                        m = pFilled.matcher(l);
                        if(m.matches()){
                            boolean filled = l.toString().contains("true");
                            squiggleCommand.setFill(filled);
                            state=19;
                            break;}
                        error("Expected Squiggle filled");
                        return false;

                    case 19:
                        m = pPointsWordStart.matcher(l);
                        if(m.matches()){
                            state=20;
                            break;}
                        error("Expected Squiggle points");
                        return false;

                    case 20:
                        m = pPoints.matcher(l);
                        if(m.matches()){
                            String[] intwo = l.split(",");
                            int x = Integer.valueOf(intwo[0].replaceAll("\\D", ""));
                            int y = Integer.valueOf(intwo[1].replaceAll("\\D", ""));
                            squiggleCommand.add(new Point(x, y));
                            state=20;
                            break;
                        }
                        m =  pPointsWordEnd.matcher(l);
                        if(m.matches()){
                            state=21;
                            break;
                        }
                        error("Expected Squiggle point or end points");
                        return false;

                    case 21:
                        m = pSquiggleEnd.matcher(l);
                        if(m.matches()){
                            this.paintModel.addCommand(squiggleCommand);
                            state=1;
                            break;
                        }
                        error("Expected End Squiggle");
                        return false;


                    case 22:
                        m=pTrueEnd.matcher(l);
                        if(m.matches()){
                        break;
                        }
                        error("Extra content after End of File");
                        return false;
					// ...
					/**
					 * I have around 20+/-5 cases in my FSM. If you have too many
					 * more or less, you are doing something wrong. Too few, and I bet I can find
					 * a bad file that you will say is good. Too many and you are not capturing the right concepts.
					 *
					 * Here are the errors I catch. All of these should be in your code.
					 *
					 	error("Expected Start of Paint Save File");
						error("Expected Start of Shape or End Paint Save File");
						error("Expected Circle color");
						error("Expected Circle filled");
						error("Expected Circle center");
						error("Expected Circle Radius");
						error("Expected End Circle");
						error("Expected Rectangle color");
						error("Expected Rectangle filled");
						error("Expected Rectangle p1");
						error("Expected Rectangle p2");
						error("Expected End Rectangle");
						error("Expected Squiggle color");
						error("Expected Squiggle filled");
						error("Expected Squiggle points");
						error("Expected Squiggle point or end points");
						error("Expected End Squiggle");
						error("Expected Polyline color");
						error("Expected Polyline filled");
						error("Expected Polyline points");
						error("Expected Polyline point or end points");
						error("Expected End Polyline");
						error("Extra content after End of File");
						error("Unexpected end of file");
					 */
				}
			}
		}  catch (Exception e){
			error("Unexpected end of file");
		}
		return true;
	}
}
