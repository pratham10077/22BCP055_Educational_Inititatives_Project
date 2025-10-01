package creational.factory;

public interface Document {
    void open();

    // Concrete classes as static inner classes
    class PDFDocument implements Document {
        public void open() {
            System.out.println("Opening PDF Document...");
        }
    }

    class WordDocument implements Document {
        public void open() {
            System.out.println("Opening Word Document...");
        }
    }
}
