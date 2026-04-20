public class PdfDocument implements Document {
    private String fileName;
    private String author;
    private int pageCount;

    public PdfDocument(String fileName, String author, int pageCount) {
        this.fileName  = fileName;
        this.author    = author;
        this.pageCount = pageCount;
        System.out.println("Creating a PDF Document prototype.");
    }

    public String getFileName()              { return fileName;  }
    public void   setFileName(String f)      { this.fileName = f; }
    public String getAuthor()                { return author;    }
    public void   setAuthor(String a)        { this.author = a;  }
    public int    getPageCount()             { return pageCount; }
    public void   setPageCount(int p)        { this.pageCount = p; }

    @Override
    public PdfDocument clone() {
        try {
            return (PdfDocument) super.clone();
        } catch (CloneNotSupportedException e) {
            System.out.println("Cloning not supported!");
            return null;
        }
    }

    @Override
    public void open() {
        System.out.println("Opening PDF Document: " + fileName
                + " by " + author + " (" + pageCount + " pages)");
    }

    @Override
    public String getType() { return "PDF"; }
}