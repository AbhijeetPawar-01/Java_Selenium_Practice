package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class readExcelFile1 {
	public static void main(String[] args) throws IOException {

		// file ->workboook->sheet->row->cell

		FileInputStream file = new FileInputStream(
				"C:\\Users\\Sameer\\eclipse-workspace\\SeleniumPractice\\testData\\test.xlsx");

		XSSFWorkbook workbook = new XSSFWorkbook(file);
		XSSFSheet sheet = workbook.getSheetAt(0);
		int totalCountRow = sheet.getLastRowNum();
		int totalCountCell = sheet.getRow(0).getLastCellNum();

		System.out.println(totalCountRow);

		System.out.println(totalCountCell);

		for (int r = 0; r <= totalCountRow; r++) {

			XSSFRow currentRow = sheet.getRow(r);

			for (int c = 0; c < totalCountCell; c++) {
				String cell = currentRow.getCell(c).toString();
				System.out.println(cell);
			}

		}

	}

}
