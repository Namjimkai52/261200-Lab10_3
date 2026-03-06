public class Main {
    public static void main(String[] args) {
        // Initialize Handlers
        Handler textHandler = new TextFileHandler("Text Handler");
        Handler docHandler = new DocumentFileHandler("Document Handler");
        Handler imageHandler = new ImageFileHandler("Image Handler");

        // Set up the Chain: Text -> Document -> Image
        textHandler.setNext(docHandler);
        docHandler.setNext(imageHandler);

        // Create files
        File textFile = new File("README.txt", "text", "/home/docs");
        File docFile = new File("Document.doc", "document", "/home/docs");
        File imageFile = new File("Picture.jpg", "image", "/home/images");
        File audioFile = new File("Song.mp3", "audio", "/home/audio");

        // Process files starting from the first handler
        System.out.println("--- Processing Files ---");

        System.out.print("1. ");
        textHandler.process(textFile);

        System.out.print("2. ");
        textHandler.process(docFile);

        System.out.print("3. ");
        textHandler.process(imageFile);

        System.out.print("4. ");
        textHandler.process(audioFile);
    }
}