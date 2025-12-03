package ca.utoronto.utm.paint.persistence;
import ca.utoronto.utm.paint.model.PaintModel;

import java.io.*;

public class PaintFileSaver {
    /**
     * Save the given paintModel to the open file
     *
     * @param model The PaintModel to be written
     * @param file  The file to save the current model in
     * @return whether we saved successfully
     */
    public static boolean save(PaintModel model, File file) {
        boolean retVal = true;
        try {
            String s = "Paint Save File Version 1.0\n";
             s += model.visitAllWrite();
             s += "End Paint Save File";
            FileWriter stradd = new FileWriter(file);
            stradd.write(s);
            stradd.close();
        } catch (IOException e) {
            retVal = false;
            e.printStackTrace();
        }
        return retVal;
    }
}
