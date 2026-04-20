public class ProcessedDocument {
    public static void main(String[] args) {
        DocumentRegistry registry = new DocumentRegistry();

        Document pdf = registry.createPdf("annual_report_2024.pdf", "Acme Corp", 150);
        pdf.open();
        System.out.println("Type: " + pdf.getType()
                + ", File: "   + ((PdfDocument) pdf).getFileName()
                + ", Author: " + ((PdfDocument) pdf).getAuthor()
                + ", Pages: "  + ((PdfDocument) pdf).getPageCount() + "\n");

        Document text = registry.createTextDocument("meeting_notes.txt", "UTF-8", 250);
        text.open();
        System.out.println("Type: "     + text.getType()
                + ", Path: "     + ((TextDocument) text).getFilePath()
                + ", Encoding: " + ((TextDocument) text).getEncoding()
                + ", Words: "    + ((TextDocument) text).getWordCount() + "\n");

        Document sheet = registry.createSpreadsheet("sales_data_q1.xlsx", 1000, 20);
        sheet.open();
        System.out.println("Type: "    + sheet.getType()
                + ", Name: "    + ((SpreadsheetDocument) sheet).getSpreadsheetName()
                + ", Rows: "    + ((SpreadsheetDocument) sheet).getRowCount()
                + ", Columns: " + ((SpreadsheetDocument) sheet).getColumnCount() + "\n");

        Document summary = registry.createPdf("summary_report.pdf", "Acme Corp", 30);
        summary.open();
    }
}