
import java.util.Scanner;

public class TuneLoop {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Song database
        String[] songs = {
            "Perfect", "Night Changes", "Calm Waves",
            "Thunder", "Believer", "On Top",
            "Memories", "Let Me Down Slowly",
            "Dreams", "Ocean Eyes", "Sunrise", "Sky High"
        };

        String[] moods = {
            "Calm", "Calm", "Calm",
            "Energetic", "Energetic", "Energetic",
            "Sad", "Sad", "Happy",
            "Sad", "Happy", "Energetic"
        };

        String[] genres = {
            "Pop", "Pop", "Lo-fi",
            "Rock", "Rock", "Pop",
            "Pop", "Pop", "Classical",
            "Pop", "Classical", "Rock"
        };

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("       TUNELOOP MUSIC ENGINE           ");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        System.out.println("\nSelect your mood:");
        System.out.println("1. Calm");
        System.out.println("2. Energetic");
        System.out.println("3. Sad");
        System.out.println("4. Happy");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        String mood;

        switch (choice) {
            case 1: mood = "Calm"; break;
            case 2: mood = "Energetic"; break;
            case 3: mood = "Sad"; break;
            case 4: mood = "Happy"; break;
            default:
                System.out.println("Invalid mood choice!");
                sc.close();
                return;
        }

        System.out.println("\nSelect your genre:");
        System.out.println("1. Pop");
        System.out.println("2. Rock");
        System.out.println("3. Lo-fi");
        System.out.println("4. Classical");

        System.out.print("Enter your choice: ");
        int genreChoice = sc.nextInt();

        String genre;

        switch (genreChoice) {
            case 1: genre = "Pop"; break;
            case 2: genre = "Rock"; break;
            case 3: genre = "Lo-fi"; break;
            case 4: genre = "Classical"; break;
            default:
                System.out.println("Invalid genre choice!");
                sc.close();
                return;
        }

        System.out.println("\nGenerating your playlist...");
        System.out.println("\nYour Personalized Playlist:");

        int count = 0;

        for (int i = 0; i < songs.length; i++) {

            if (moods[i].equals(mood) &&
                genres[i].equals(genre)) {

                System.out.println((count + 1) + ". " + songs[i]);
                count++;
            }
        }

        if (count == 0) {
            System.out.println("No exact matches found!");
            System.out.println("Try selecting another mood or genre.");
        }

        System.out.println("\nTotal songs found: " + count);
        System.out.println("Thank you for using TuneLoop!");

        sc.close();
    }
}
