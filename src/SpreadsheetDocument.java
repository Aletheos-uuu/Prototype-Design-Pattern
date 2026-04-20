public class SpreadsheetDocument implements Document {
    private String spreadsheetName;
    private int    rowCount;
    private int    columnCount;

    public SpreadsheetDocument(String spreadsheetName, int rowCount, int columnCount) {
        this.spreadsheetName = spreadsheetName;
        this.rowCount        = rowCount;
        this.columnCount     = columnCount;
        System.out.println("Creating a Spreadsheet Document prototype.\n");
    }

    public String getSpreadsheetName()          { return spreadsheetName; }
    public void   setSpreadsheetName(String n)  { this.spreadsheetName = n; }
    public int    getRowCount()                  { return rowCount;    }
    public void   setRowCount(int r)             { this.rowCount = r;  }
    public int    getColumnCount()               { return columnCount; }
    public void   setColumnCount(int c)          { this.columnCount = c; }

    @Override
    public SpreadsheetDocument clone() {
        try {
            return (SpreadsheetDocument) super.clone();
        } catch (CloneNotSupportedException e) {
            System.out.println("Cloning not supported!");
            return null;
        }
    }

    @Override
    public void open() {
        System.out.println("Opening Spreadsheet Document: " + spreadsheetName
                + " (" + rowCount + " rows, " + columnCount + " columns)");
    }

    @Override
    public String getType() { return "Spreadsheet"; }
}