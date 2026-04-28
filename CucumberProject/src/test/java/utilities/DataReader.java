package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;

//import net.bytebuddy.pool.TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Raw;

public class DataReader {
	
	/*public static HashMap<String, String> storeValues = new HashMap();
	
	public static List<HashMap<String, String>> data(String filepath, String sheetName) throws IOException
	{
		List<HashMap<String, String>> mydata = new ArrayList<>();
		
		FileInputStream file=new FileInputStream(filepath);
		XSSFWorkbook workbook=new XSSFWorkbook(file);
		XSSFSheet sheet=workbook.getSheet(sheetName);
		
		//  DataFormatter formatter = new DataFormatter(); // ✅ Handles all cell types safely
		int totalRows=sheet.getLastRowNum();
		
		XSSFRow headerRow=sheet.getRow(0);
		
		for(int i=1; i<=totalRows; i++) 
		{
			XSSFRow currentRow = sheet.getRow(i);
			
			  if (currentRow == null) continue; // ✅ skip empty rows
			
			HashMap<String, String> currentHash = new HashMap<String, String>();
			 
			for(int j=0; j < currentRow.getLastCellNum(); j++)
			{
				//XSSFCell currentCell = currentRow.getCell(j);
				//currentHash.put(headerRow.getCell(j).toString(), currentCell.toString());
				
				/*Cell headerCell = headerRow.getCell(j, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                Cell currentCell = currentRow.getCell(j, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);

                String key = formatter.formatCellValue(headerCell);
                String value = formatter.formatCellValue(currentCell);

                currentHash.put(key, value);
			}
			
			mydata.add(currentHash);	
		}
		workbook.close();
		file.close();
		
		return mydata;	
	}
}*/
	
	

	

	    public static List<HashMap<String, String>> data(String filepath, String sheetName) throws IOException {

	        List<HashMap<String, String>> mydata = new ArrayList<>();

	        FileInputStream file = new FileInputStream(filepath);
	        XSSFWorkbook workbook = new XSSFWorkbook(file);
	        XSSFSheet sheet = workbook.getSheet(sheetName);

	        DataFormatter formatter = new DataFormatter(); // ✅ Handles all cell types safely

	        int totalRows = sheet.getLastRowNum();
	        XSSFRow headerRow = sheet.getRow(0);

	        for (int i = 1; i <= totalRows; i++) {

	            XSSFRow currentRow = sheet.getRow(i);
	            if (currentRow == null) continue; // ✅ skip empty rows

	            HashMap<String, String> currentHash = new HashMap<>();

	            for (int j = 0; j < headerRow.getLastCellNum(); j++) {

	                Cell headerCell = headerRow.getCell(j, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
	                Cell currentCell = currentRow.getCell(j, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);

	                String key = formatter.formatCellValue(headerCell);
	                String value = formatter.formatCellValue(currentCell);

	                currentHash.put(key, value);
	            }

	            mydata.add(currentHash);
	        }

	        workbook.close(); // ✅ important
	        file.close();

	        return mydata;
	    }
	}
	
	
