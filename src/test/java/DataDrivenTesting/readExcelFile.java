package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class readExcelFile {

	public static void main(String[] args) throws IOException {

		FileInputStream file = new FileInputStream(
				"C:\\Users\\Sameer\\eclipse-workspace\\Java_Practice\\testData\\test.xlsx");

		XSSFWorkbook workbook = new XSSFWorkbook(file);

		XSSFSheet sheet = workbook.getSheetAt(0);
		int totalRowCount = sheet.getLastRowNum();
		int totalCellCount = sheet.getRow(1).getLastCellNum();
		System.out.println(totalRowCount);
		System.out.println(totalCellCount);

		for (int r = 0; r <= totalRowCount; r++) 
		{
			XSSFRow currentRow = sheet.getRow(r);

			for (int c = 0; c < totalCellCount; c++) 
			{
				String cell = currentRow.getCell(c).toString();
				
				System.out.println(cell);
			}
			

		}

	}

}
