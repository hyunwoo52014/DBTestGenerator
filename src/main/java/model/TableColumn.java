package model;

public class TableColumn {

	private String columnName;
	private String columnType;
	private String length;
	private String[] strings;
	
	public TableColumn(String columnName, String columnType, String length) {
		super();
		this.columnName = columnName;
		this.columnType = columnType;
		this.length = length;
	}
	
	public TableColumn(String columnName, String...strings ) {
		this.strings = strings;
	}

	public String getColumnName() {
		return columnName;
	}
	
	public String getColumnType() {
		return columnType;
	}

	public String getLength() {
		return length;
	}
	
}
