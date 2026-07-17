package com.mobinets.nep.ua.ui.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.streaming.SXSSFCell;
import org.apache.poi.xssf.streaming.SXSSFRow;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.slf4j.LoggerFactory;

import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.data.provider.DataCommunicator;
import com.vaadin.flow.data.provider.Query;

public class CustomExcelExporter<T> {
	
	private static final Integer MAX_ALLOWED_NUMBER_OF_ROW = 65498;
	
	private Grid<T> grid;
	private String reportTitle;
	private String exportedFileName;
	private CellStyle headerStyle;
	private CellStyle dateStyle;
	private CellStyle titleStyle;
	private SXSSFWorkbook workbook;
	
	public CustomExcelExporter(Grid<T> grid, String exportedFileName , String reportTitle) {
		super();
		this.grid = grid;
		this.reportTitle = reportTitle;
		this.exportedFileName = exportedFileName;
		
		workbook = new SXSSFWorkbook();
		workbook.setCompressTempFiles(true);
		
		//Default Date Format
		dateStyle = workbook.createCellStyle();
		CreationHelper createHelper = workbook.getCreationHelper();
		dateStyle.setDataFormat(createHelper.createDataFormat().getFormat("mm/dd/yyyy"));
		
		//Default Header Style :
		headerStyle = workbook.createCellStyle();
		Font headerFont = workbook.createFont();
		headerFont.setBold(true);
		headerFont.setColor(IndexedColors.WHITE.index);
		headerStyle.setFillForegroundColor(IndexedColors.GREY_50_PERCENT.index);
		headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
		headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		headerStyle.setFont(headerFont);
		
		//Default Title Style
		titleStyle = workbook.createCellStyle();
		Font titleFont = workbook.createFont();
		titleFont.setBold(true);
		titleFont.setFontHeightInPoints((short)22);
		titleStyle.setAlignment(HorizontalAlignment.CENTER);
		titleStyle.setVerticalAlignment(VerticalAlignment.CENTER);
		titleStyle.setFont(titleFont);
	}
	
	public InputStream export(String[] headers , List<Object[]> fragmentedData) {
		if(grid != null)
		{
			headerStyle = getHeaderStyle();
			dateStyle = getDateStyle();
			titleStyle = getTitleStyle();
			
			List<T> data = getAllGridRows(grid);
			List<Object[]> sliceOfData = new ArrayList<>();
			
			BigDecimal nume = BigDecimal.valueOf(data.size());
			BigDecimal denum = BigDecimal.valueOf(MAX_ALLOWED_NUMBER_OF_ROW);
			BigDecimal res = nume.divide(denum, 0, RoundingMode.UP);
			int rounds = res.intValue(); //Sheet numbers
			int localMaxAllowedRows = MAX_ALLOWED_NUMBER_OF_ROW;
			
			for (int j = 0; j < rounds; j++)
			{
				SXSSFSheet sheet = workbook.createSheet(j == 0 ? exportedFileName : exportedFileName + "-" + j);
				if(j + 1 != rounds)
					sliceOfData = fragmentedData.subList(MAX_ALLOWED_NUMBER_OF_ROW * j, MAX_ALLOWED_NUMBER_OF_ROW * (j + 1));
				else if(j + 1 == rounds)
				{
					int left = MAX_ALLOWED_NUMBER_OF_ROW * j;
					int right = data.size();
					sliceOfData = fragmentedData.subList(left, right);
					localMaxAllowedRows = right - left;
				}
				
				// set report title
				if(headers.length > 2)
				{
					SXSSFRow titleRow = sheet.createRow(0);
					titleRow.setHeight((short) 700);
					SXSSFCell titleCell = titleRow.createCell(0);
					titleCell.setCellValue(reportTitle);
					titleCell.setCellStyle(titleStyle);
					sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, headers.length - 1));
				}
				
				//Set Header column
				SXSSFRow headerRow = sheet.createRow(1);
				headerRow.setHeight((short) 600);
				for (int headCell = 0; headCell < headers.length; headCell++)
				{
					SXSSFCell curr = headerRow.createCell(headCell);
					curr.setCellValue(headers[headCell]);
					curr.setCellStyle(headerStyle);
				}
				
				// fill data 
				for (int i = 0; i < localMaxAllowedRows; i++)
				{
					SXSSFRow row = sheet.createRow(i + 2); // i+2 : to skip the report title row and headers row
					Object[] objArr = sliceOfData.get(i);
					int cellnum = 0;
					for (Object obj : objArr)
					{
						SXSSFCell cell = row.createCell(cellnum++);
						if(obj instanceof String)
						{
							cell.setCellValue((String) obj);
						}
						else if(obj instanceof Boolean)
						{
							cell.setCellValue((Boolean) obj);
						}
						else if(obj instanceof Date)
						{
							cell.setCellValue((Date) obj);
							cell.setCellStyle(dateStyle);//Date Format 
						}
						else if(obj instanceof Double)
						{
							cell.setCellValue((Double) obj);
						}
					}
				}
				//Auto Adjust columns width :
				for (int headCell = 0; headCell < headers.length; headCell++)
				{
					sheet.trackAllColumnsForAutoSizing();
					sheet.autoSizeColumn(headCell);
				}
			} // end of the parent for loop
			
			try
			{
				ByteArrayOutputStream os = new ByteArrayOutputStream();
				workbook.write(os);
				workbook.close();
				return new ByteArrayInputStream(os.toByteArray());
			}
			catch(IOException e)
			{
				e.printStackTrace();
			}
			System.out.println("Done");
		}
		
		return null;
	}
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public List<T> getAllGridRows(Grid<T> grid) {
		Object filter = null;
		try
		{
			Method method = DataCommunicator.class.getDeclaredMethod("getFilter");
			method.setAccessible(true);
			filter = method.invoke(grid.getDataCommunicator());
		}
		catch(Exception e)
		{
			LoggerFactory.getLogger(this.getClass()).error("Unable to get filter from DataCommunicator");
		}
		
		Query streamQuery = new Query(0, grid.getDataProvider().size(new Query(filter)), grid.getDataCommunicator().getBackEndSorting(), grid.getDataCommunicator().getInMemorySorting(), null);
		Stream<T> a = grid.getDataProvider().fetch(streamQuery);
		
		List<T> result = a.collect(Collectors.toList());
		return result;
	}
	
	protected void setHeaderStyle(CellStyle headerStyle) {
		this.headerStyle = headerStyle;
	}
	
	protected CellStyle getHeaderStyle() {
		return headerStyle;
	}

	public CellStyle getDateStyle() {
		return dateStyle;
	}

	//Change the date format
	public void setDateStyle(CellStyle dateStyle) {
		this.dateStyle = dateStyle;
	}

	public CellStyle getTitleStyle() {
		return titleStyle;
	}

	public void setTitleStyle(CellStyle titleStyle) {
		this.titleStyle = titleStyle;
	}
	
}