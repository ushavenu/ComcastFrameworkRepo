 package genericUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ExcelUtility {
	@Test
	public String getexcelvalues(String sheetname,int rownum,int colnum) throws EncryptedDocumentException, IOException
	{
FileInputStream fis=new FileInputStream("C:\\Users\\VENUGOBAL\\Desktop\\tekpyramid\\vtiger.xlsx");
Workbook wb = WorkbookFactory.create(fis);
wb.close();
  String data = wb.getSheet(sheetname).getRow(rownum).getCell(colnum).getStringCellValue();
  return data;
}

	
	public int getRowCount(String sheetname) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream("C:\\Users\\VENUGOBAL\\Desktop\\tekpyramid\\vtiger.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		int rowcount = wb.getSheet(sheetname).getLastRowNum();
		return rowcount;
	}
	
	public void setdataintoExcel(String sheet,int row,int col) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream("C:\\Users\\VENUGOBAL\\Desktop\\tekpyramid\\vtiger.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		wb.getSheet(sheet).getRow(row).createCell(col);
		
		FileOutputStream fos=new FileOutputStream("C:\\Users\\VENUGOBAL\\Desktop\\tekpyramid\\vtiger.xlsx");
		wb.write(fos);
		wb.close();
	
	}
}
