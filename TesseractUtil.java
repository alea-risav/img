import java.io.File;
import net.sourceforge.tess4j.*;

public class TesseractUtil {
    public static String toString(String imagePath) {
        File imageFile = new File(imagePath);
        ITesseract instance = new Tesseract();

        instance.setDatapath("/usr/share/tesseract-ocr/4.00/tessdata"); // or /usr/share/tesseract-ocr/tessdata for v4
        instance.setLanguage("eng");
        instance.setPageSegMode(8); // --psm 8

        try {
            String result = instance.doOCR(imageFile);
            System.out.println("tesseractOutput: "+ result);
            System.out.println("Filtered output: "+ result.replaceAll("[^a-zA-Z0-9]", "").trim());
            return result.replaceAll("[^a-zA-Z0-9]", "").trim();
        } catch (TesseractException e) {
            System.err.println("OCR Error: " + e.getMessage());
            return "";
        }
    }
}
