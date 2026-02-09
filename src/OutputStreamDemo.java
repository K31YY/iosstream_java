
import java.io.FileOutputStream;
import java.io.OutputStream;

import javax.swing.JOptionPane;

public class OutputStreamDemo {

	public static void main(String[] args) {
		try {
			OutputStream file = new FileOutputStream("bbu1.txt");
			String text = "Welcome to bbu, today we learn IO Stream";
			file.write(text.getBytes());
			file.flush();
			file.close();
			JOptionPane.showMessageDialog(null, "Already Save...");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
