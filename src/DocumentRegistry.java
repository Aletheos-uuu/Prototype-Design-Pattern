public class DocumentRegistry {
    private PdfDocument         pdfPrototype          = new PdfDocument("default.pdf", "Unknown", 0);
    private TextDocument        textDocumentPrototype = new TextDocument("default.txt", "UTF-8", 0);
    private SpreadsheetDocument spreadsheetPrototype  = new SpreadsheetDocument("default.xlsx", 0, 0);

    public Document createPdf(String fileName, String author, int pageCount) {
        PdfDocument doc = pdfPrototype.clone();
        doc.setFileName(fileName);
        doc.setAuthor(author);
        doc.setPageCount(pageCount);
        return doc;
    }

    public Document createTextDocument(String filePath, String encoding, int wordCount) {
        TextDocument doc = textDocumentPrototype.clone();
        doc.setFilePath(filePath);
        doc.setEncoding(encoding);
        doc.setWordCount(wordCount);
        return doc;
    }

    public Document createSpreadsheet(String name, int rowCount, int columnCount) {
        SpreadsheetDocument doc = spreadsheetPrototype.clone();
        doc.setSpreadsheetName(name);
        doc.setRowCount(rowCount);
        doc.setColumnCount(columnCount);
        return doc;
    }
}