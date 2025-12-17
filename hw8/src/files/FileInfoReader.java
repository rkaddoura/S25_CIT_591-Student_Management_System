package files;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

/**
 * Class to read and parse a text file.
 * @author Razan Kaddoura and Luke Kramer
 */
public class FileInfoReader {

	/**
	 * Method to read a text file and separate the data in each line.
	 *
	 * @param filename of file to read
	 * @return a ArrayList of lines whose data contents is split
	 * @throws IOException if the file cannot be read
	 */
	public ArrayList<ArrayList<String>> readFile(String filename) throws IOException{

		File myFile = new File(filename);
		ArrayList<String> lines = new ArrayList<String> ();

		// read all the lines from the given file
		List<String> allLines = Files.readAllLines(myFile.toPath());
		for (String line : allLines) {
			lines.add(line);
		}

		ArrayList<ArrayList<String>> formattedFileData = new ArrayList<ArrayList<String>> ();

		// split the data using ';' as a delimiter and add to a list
		for (String line : lines) {
			// remove any leading or trailing whitespace from each item
			ArrayList<String> formattedLine = new ArrayList<String> ();
			String[] split = line.split(";");
			for (String token : split) {
				formattedLine.add(token.strip());
			}
			formattedFileData.add(formattedLine);
		}

		return formattedFileData;

	}

}
