package DataDrivenTesting;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class writeExcelFile {

	public static void main(String[] args) throws IOException {

		FileOutputStream file = new FileOutputStream(
				"C:\\Users\\Sameer\\eclipse-workspace\\SeleniumPractice\\testData\\myFile.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook();

		XSSFSheet sheet = workbook.createSheet("Data");

		XSSFRow row1 = sheet.createRow(0);
		row1.createCell(0).setCellValue("Welcome");
		row1.createCell(1).setCellValue("Abhi");
		row1.createCell(2).setCellValue("sam");
		row1.createCell(3).setCellValue("chhaya");

		XSSFRow row2 = sheet.createRow(1);
		row2.createCell(0).setCellValue("Pawar");
		row2.createCell(1).setCellValue("Pawar");
		row2.createCell(2).setCellValue("shitole");

		workbook.write(file);
		workbook.close();
		file.close();

		System.out.println("file is created");
	}

}
