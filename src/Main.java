public class Main {
    public static void main(String[] args) {
        Author author1 = new Author("Olga Ravn");

        PrintedBook printBook = new PrintedBook("Celestine", "SKØN", 140, 166);
        AudioBook audioBook = new AudioBook("Celestine (Lydbog)", "SKØN", 140, 192);
        // ^ 3 timer 12 minutter i minutter = 192 minutter



        author1.addTitle(printBook);
        author1.addTitle(audioBook);

        double totalRoyalty = author1.calculateRoyalties();


        System.out.println(author1.getName() + ": " + String.format("%.2f", totalRoyalty) + "kr");

    }
}
