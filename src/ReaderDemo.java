
import java.io.FileReader;
import java.io.Reader;

public class ReaderDemo {

	public static void main(String[] args) {
		try {
			Reader file = new FileReader("bbu1.txt");
			int data;
			while((data = file.read()) != -1) {
				System.out.print((char)data);
			}
			file.close();
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}

}
