package DataDrivenTesting;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class writeDynamicDataInExcel {
	public static void main(String[] args) throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet();

		Scanner sc = new Scanner(System.in);

		System.out.println("enter how many row?");
		int totalRow = sc.nextInt();

		System.out.println("enter how many cell?");
		int totalCell = sc.nextInt();

		for (int r = 0; r <= totalRow; r++) {

			XSSFRow row1 = sheet.createRow(r);

			for (int c = 0; c < totalCell; c++) {
				row1.createCell(c).setCellValue(sc.next());

			}

		}

		FileOutputStream file = new FileOutputStream(
				"C:\\Users\\Sameer\\eclipse-workspace\\SeleniumPractice\\testData\\myDynamic.xlsx");
		workbook.write(file);

		workbook.close();
		file.close();
		
		System.out.println("file is craeted");

	}

}
