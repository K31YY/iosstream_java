import java.io.FileInputStream;


public class InputStreamDemo {

	public static void main(String[] args) {
		try {
			FileInputStream file = new FileInputStream("bbu1.txt");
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
