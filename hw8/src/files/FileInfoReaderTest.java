
package files;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.io.IOException;
import org.junit.jupiter.api.Test;

/**
 * Unit testing class for FileInfoReader
 * @author Razan Kaddoura and Luke Kramer
 */
class FileInfoReaderTest {

    @Test
    void testReadFile() {

        FileInfoReader fir = new FileInfoReader();

        // test reading studentInfo.txt
        try {
            ArrayList<ArrayList<String>> data = fir.readFile("studentInfo.txt");
            assertEquals(2, data.size());
            assertEquals(5, data.get(0).size());
            assertEquals("001", data.get(0).get(0));
        } catch (IOException e) {
            e.printStackTrace();
        }

        // test reading file that does not exist
        assertThrows(IOException.class, () -> {
            fir.readFile("nonexistant.txt");
        });

    }

}
