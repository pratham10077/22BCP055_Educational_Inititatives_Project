package creational.factory;

public class DocumentFactory {
    public static Document createDocument(String type) {
        if (type == null) return null;

        switch (type.toUpperCase()) {
            case "PDF": return new Document.PDFDocument();
            case "WORD": return new Document.WordDocument();
            default:
                throw new IllegalArgumentException("Unknown document type: " + type);
        }
    }
}
