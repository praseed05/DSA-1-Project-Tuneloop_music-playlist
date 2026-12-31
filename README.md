
import java.util.*;

class Song {

    String title, mood, genre;
    int duration;

    // CO3: Constructor
    Song(String t, String m, String g, int d) {
        title = t;
        mood = m;
        genre = g;
        duration = d;
    }
}

public class MusicPlaylistEngine {

    static Scanner sc = new Scanner(System.in);

    // CO3: Array of Objects
    static Song[] songs = {
        new Song("Perfect", "Romantic", "Pop", 4),
        new Song("Believer", "Energetic", "Rock", 3),
        new Song("Lovely", "Sad", "Pop", 3),
        new Song("Sunflower", "Happy", "Hip-Hop", 3)
    };

    public static void main(String[] args) {

        System.out.println("1. View Songs");
        System.out.println("2. Generate Playlist");
        System.out.println("3. Search Song");
        System.out.print("Enter choice: ");

        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1)
            viewSongs();

        else if (choice == 2)
            generatePlaylist();

        else if (choice == 3)
            searchSong();
    }

    // CO1: Display songs
    static void viewSongs() {

        for (Song s : songs)
            System.out.println(s.title);
    }

    // CO1: Linear Search and Filtering
    static void generatePlaylist() {

        System.out.print("Enter mood: ");
        String mood = sc.nextLine();

        Song[] playlist = new Song[songs.length];
        int count = 0;

        for (int i = 0; i < songs.length; i++) {

            if (songs[i].mood.equalsIgnoreCase(mood))
                playlist[count++] = songs[i];
        }

        System.out.println("Your Playlist:");

        // CO2: Recursion
        displayPlaylist(playlist, count, 0);

        // CO3: Prefix Sum
        calculateDuration(playlist, count);
    }

    // CO2: Recursive Method
    static void displayPlaylist(Song[] p, int count, int i) {

        if (i == count)
            return;

        System.out.println(p[i].title);

        displayPlaylist(p, count, i + 1);
    }

    // CO3: Prefix Sum
    static void calculateDuration(Song[] p, int count) {

        int[] prefix = new int[count + 1];

        for (int i = 0; i < count; i++)
            prefix[i + 1] = prefix[i] + p[i].duration;

        System.out.println(
            "Total Duration: " + prefix[count] + " minutes"
        );
    }

    // CO4: Binary Search
    static void searchSong() {

        Song[] sorted = songs.clone();

        Arrays.sort(sorted,
            Comparator.comparing(s -> s.title.toLowerCase())
        );

        System.out.print("Enter song title: ");
        String target = sc.nextLine();

        int low = 0, high = sorted.length - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            int result = sorted[mid].title.compareToIgnoreCase(target);

            if (result == 0) {
                System.out.println("Song Found: " + sorted[mid].title);
                return;
            }

            else if (result < 0)
                low = mid + 1;

            else
                high = mid - 1;
        }

        System.out.println("Song Not Found");
    }
}
