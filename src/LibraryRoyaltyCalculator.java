public class LibraryRoyaltyCalculator {
        public static void main(String[] args) {
            Author author = new Author("George Orwell");

            PrintedBook printbook1 = new PrintedBook("1984", "SKØN", 328, 200);
            PrintedBook printbook2 = new PrintedBook("Animal Farm", "SKØN", 180, 112);
            AudioBook audioBook = new AudioBook("1984 (Lydbog)", "SKØN", 150, 690);

            author.addTitle(printbook1);
            author.addTitle(printbook2);
            author.addTitle(audioBook);

            double totalRoyalty2 = author.calculateRoyalties();

            System.out.println(author.getName() + ": " + String.format("%.2f", totalRoyalty2) + "kr");
        }
    }
