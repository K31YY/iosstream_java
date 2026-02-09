import java.io.FileWriter;

import java.io.Writer;

import javax.swing.JOptionPane;

public class WriterDemo {

	public static void main(String[] args) {
		try {
			Writer file = new FileWriter("bbu3.txt");
			String text = "Using Character Stream, Writer";
			file.write(text);
			file.flush(); // force writer
			file.close();
			JOptionPane.showMessageDialog(null, "Already Save...");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
