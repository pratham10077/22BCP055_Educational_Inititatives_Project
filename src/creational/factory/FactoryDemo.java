package creational.factory;

public class FactoryDemo {
    public static void main(String[] args) {
        Document pdf = DocumentFactory.createDocument("PDF");
        pdf.open();

        Document word = DocumentFactory.createDocument("WORD");
        word.open();
    }
}
