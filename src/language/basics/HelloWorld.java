package language.basics;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.logging.Logger;

public class HelloWorld {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		System.out.println("Hello, World!");
		
		
		//Print the logs -- Printing in console
		Logger logger =Logger.getLogger("SampleLogs");
		logger.info("Currently Line 12 is executing");
		logger.warning("Currently Line 13 is warning");
		
		//Print the logs into text file for exporting the logs -- Printing in text file
		PrintWriter logs = new PrintWriter("C:\\AutomationTraining\\JavaTraining\\Logs.txt");
		logs.println("Line 20 is executed");
		logs.close();
		
		//Add/Remove breakpoint by double clicking on left margin
		//Right click , debug as, java application
		//terminate, step over (to debug and pause in the same breakpoint line), step into ( to go inside method and check), step out (to come out of that method)
		
	}

}
