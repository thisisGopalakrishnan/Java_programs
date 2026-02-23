package tesgNg;

import java.io.File;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.testng.annotations.Test;

public class PDF_Reader {

	
	@Test
	private void practise() throws IOException {

//		String a = "simplei";
		
		PDDocument pd = PDDocument.load(
		        new File("C:\\Users\\gopal\\Downloads\\Increment letter 24-25 Econ.pdf"));
		/*
		 * The in-memory representation of the entire PDF file
		 * PDdoument for It opens the PDF file
		 * Loads all pages, fonts, images, metadata
		 * */

		PDFTextStripper stripper = new PDFTextStripper();
		String text = stripper.getText(pd);
		
		String[] lines = text.split("\\R"); // split by line

		for (String line : lines) {
			
			 if (line.equals("EMPLOYEE NAME: Gopalakrishnan")) {
				System.out.println(line);
			}
			 String[] parts = line.trim().split(" "); // split by space
			 for (String string : parts) {
				
				if (string.equals("504000.00")) {
					System.out.println(string);
				}
			}
		
		    }
	}
}
