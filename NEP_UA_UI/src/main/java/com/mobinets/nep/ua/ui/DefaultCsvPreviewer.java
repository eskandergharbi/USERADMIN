package com.mobinets.nep.ua.ui;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.List;

import com.opencsv.CSVParser;
import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.opencsv.exceptions.CsvException;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.component.upload.receivers.MemoryBuffer;

public abstract class DefaultCsvPreviewer extends VerticalLayout {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -2129360182152282873L;
	
	private ComboBox<Character> separatorcombo;
	private Checkbox headerIsFirstRow;
	private List<String[]> gridEntries;
	private String[] headers;
	private Grid<String[]> previewGrid;
	private HorizontalLayout headSection;
	private VerticalLayout contentSection;
	private Dialog loadingNotification;
	private Notification notification;
	private Upload csvUpload;
	
	public DefaultCsvPreviewer() {
		notification = new Notification();
	}
	
	protected Upload initUploadComponent(MemoryBuffer memoryBuffer, Component innerComponent) {
		
		csvUpload = new Upload(memoryBuffer);
		//		csvUpload.setDropAllowed(false);				
		csvUpload.setAcceptedFileTypes("application/csv", ".csv");
		int maxFileSizeInBytes = 15 * 1024 * 1024;
		csvUpload.setMaxFileSize(maxFileSizeInBytes);
		csvUpload.setUploadButton(innerComponent);
		csvUpload.setHeightFull();
		
		return csvUpload;
	}
	
	protected HorizontalLayout headSection() {
		
		headSection = new HorizontalLayout();
		
		separatorcombo = new ComboBox<>("Seperator :");
		separatorcombo.setItems(',', '|', ';');
		separatorcombo.setRequired(true);
		separatorcombo.setWidth("88px");
		
		headerIsFirstRow = new Checkbox();
		headerIsFirstRow.setLabel("Include header");
		
		headSection.add(separatorcombo, headerIsFirstRow);
		headSection.setJustifyContentMode(JustifyContentMode.CENTER);
		headSection.setAlignItems(Alignment.END);
		headSection.setWidthFull();
		return headSection;
	}
	
	protected void initLayout() {
		removeAll();
		setSizeFull();
		//		setWidth("1090px");
		//		setHeight("644px");
	}
	
	protected VerticalLayout finishedListener(String header, MemoryBuffer memoryBuffer) {
		
		initLayout();
		H4 layoutHeader = new H4(header);
		csvUpload.setDropAllowed(false);
		add(csvUpload, layoutHeader);
		
		VerticalLayout vl = new VerticalLayout();
		HorizontalLayout hl = headSection();
		VerticalLayout contentPart = new VerticalLayout();
		headerIsFirstRow.setValue(false);
		
		separatorcombo.addValueChangeListener(listener -> {
			contentPart.removeAll();
			contentPart.add(initPreview(listener.getValue(), memoryBuffer.getInputStream(), headerIsFirstRow.getValue()));
		});
		
		headerIsFirstRow.addValueChangeListener(listener -> {
			contentPart.removeAll();
			contentPart.add(initPreview(separatorcombo.getValue(), memoryBuffer.getInputStream(), listener.getValue()));
		});
		
		vl.add(hl, contentPart);
		add(vl);
		separatorcombo.setValue(',');
		
		return this;
	}
	
	private List<String[]> fillEntries(List<String[]> entries, int longest) {
		
		for (String[] row : entries)
		{
			if(row.length != longest)
			{
				String[] clone = new String[longest];
				for (int i = 0; i < row.length; i++)
				{
					if(row[i] != null && !row[i].isEmpty())
						clone[i] = row[i];
					else
						clone[i] = "";
				}
				entries.set(entries.indexOf(row), clone);
			}
		}
		return entries;
	}
	
	protected VerticalLayout initPreview(char separator, InputStream content, Boolean headerPresence) {
		
		contentSection = new VerticalLayout();
		previewGrid = new Grid<>();
		
		Reader inputStreamReader = new InputStreamReader(content);
		CSVParser parser = new CSVParserBuilder().withSeparator(separator).build();
		CSVReader reader = new CSVReaderBuilder(inputStreamReader).withCSVParser(parser).build();
		
		try
		{
			List<String[]> entries = reader.readAll();
			headers = entries.get(0);
			
			// get the longest header length :			
			int longest = headers.length;
			for (String[] row : entries)
			{
				if(row.length > longest)
					longest = row.length;
			}
			
			if(headerPresence == false)
			{
				entries = fillEntries(entries, longest);
				headers = new String[longest];
				for (int i = 0; i < longest; i++)
				{
					final int columnIndex = i;
					headers[i] = getColumnName(i + 1);
					
					// To get a bold Header Row
					previewGrid.addColumn(str -> str[columnIndex]).setHeader(new Span(headers[i]) {{
				        getStyle().set("font-weight", "bold");
				    }}).setKey(headers[i]);
				}
				previewGrid.setItems(entries);
			}
			
			else if(headerPresence == true)
			{
				entries = fillEntries(entries, longest);
				headers = entries.get(0);
				for (int j = 0; j < headers.length; j++)
				{
					final int columnIndex = j;
					headers[j] = (headers[j] != null) ? headers[j] : getColumnName(j + 1);
					
					// To get a bold Header Row
					previewGrid.addColumn(str -> str[columnIndex]).setHeader(new Span(headers[j]) {{
				        getStyle().set("font-weight", "bold");
				    }}).setKey(headers[j]);
				}
				previewGrid.setItems(entries.subList(1, entries.size()));
			}
			
			setGridEntries(entries);
			setHeaders(headers);
			
			showNotification(entries.size() + " Rows Successfuly parsed ", NotificationVariant.LUMO_SUCCESS);
			
			previewGrid.addThemeVariants(GridVariant.LUMO_COMPACT, GridVariant.MATERIAL_COLUMN_DIVIDERS, GridVariant.LUMO_WRAP_CELL_CONTENT);
			previewGrid.getColumns().forEach(column -> column.setAutoWidth(true));
			previewGrid.scrollToStart();
			
			previewGrid.setVisible(true);
			contentSection.add(previewGrid);
			contentSection.setAlignItems(Alignment.CENTER);
			
			inputStreamReader.close();
			reader.close();
		}
		catch(IOException | CsvException e)
		{
			// To get a bold Header Row
			previewGrid.addColumn(nop -> "Unable to load CSV").setHeader(new Span("Failed to import CSV file") {{
				        getStyle().set("font-weight", "bold");
				    }});
		}
		return contentSection;
	}
	
	protected void showNotification(String status, NotificationVariant variant) {
		notification.removeAll();
		notification.close();
		notification = Notification.show(status, 2300, Notification.Position.TOP_CENTER);
		notification.addThemeVariants(variant);
	}
	
	protected List<String[]> handleSave() {
		getLoadingNotification().open();
		return getGridEntries();
	}
	
	private String getColumnName(int n) {
		StringBuilder result = new StringBuilder();
		
		while (n > 0)
		{
			// find the index of the next letter and concatenate the letter
			// to the solution
			
			// here index 0 corresponds to `A`, and 25 corresponds to `Z`
			int index = (n - 1) % 26;
			result.append((char) (index + 'A'));
			n = (n - 1) / 26;
		}
		
		return result.reverse().toString();
	}
	
	/**
	 * Revert the column header to number
	 * 
	 * @param column
	 *            The column header value(A,B,C...), i.e. start from the first column from the CSV file
	 */
	protected static int numberFromExcelColumn(String column) {
		int retVal = 0;
		String col = column.toUpperCase();
		for (int iChar = col.length() - 1; iChar >= 0; iChar--)
		{
			char colPiece = col.charAt(iChar);
			int colNum = colPiece - 64;
			retVal = retVal + colNum * (int) Math.pow(26, col.length() - (iChar + 1));
		}
		return retVal > 0 ? (retVal - 1) : retVal;
	}
	
	//	Getters & Setters :
	
	protected ComboBox<Character> getSeparatorcombo() {
		return separatorcombo;
	}
	
	protected Checkbox getHeaderIsFirstRow() {
		return headerIsFirstRow;
	}
	
	protected List<String[]> getGridEntries() {
		return gridEntries;
	}
	
	protected void setGridEntries(List<String[]> gridEntries) {
		this.gridEntries = gridEntries;
	}
	
	protected String[] getHeaders() {
		return headers;
	}
	
	protected void setHeaders(String[] headers) {
		this.headers = headers;
	}
	
	protected VerticalLayout getAll() {
		return this;
	}
	
	protected HorizontalLayout getHeadSection() {
		return headSection;
	}
	
	protected VerticalLayout getContentSection() {
		return contentSection;
	}
	
	protected void setContentSection(VerticalLayout contentSection) {
		this.contentSection = contentSection;
	}
	
	protected Grid<String[]> getPreviewGrid() {
		return previewGrid;
	}
	
	protected Dialog getLoadingNotification() {
		return loadingNotification;
	}
}