public class TextDocument implements Document {
    private String filePath;
    private String encoding;
    private int    wordCount;

    public TextDocument(String filePath, String encoding, int wordCount) {
        this.filePath  = filePath;
        this.encoding  = encoding;
        this.wordCount = wordCount;
        System.out.println("Creating a Text Document prototype.");
    }

    public String getFilePath()           { return filePath;  }
    public void   setFilePath(String f)   { this.filePath = f; }
    public String getEncoding()           { return encoding;  }
    public void   setEncoding(String e)   { this.encoding = e; }
    public int    getWordCount()          { return wordCount; }
    public void   setWordCount(int w)     { this.wordCount = w; }

    @Override
    public TextDocument clone() {
        try {
            return (TextDocument) super.clone();
        } catch (CloneNotSupportedException e) {
            System.out.println("Cloning not supported!");
            return null;
        }
    }

    @Override
    public void open() {
        System.out.println("Opening Text Document: " + filePath
                + " with encoding: " + encoding + " (" + wordCount + " words)");
    }

    @Override
    public String getType() { return "Text"; }
}