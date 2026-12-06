import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SongManagement {
    private List<Song> songs = new ArrayList<>();
    private Map<Song, List<Review>> reviewMap = new HashMap<>();

    public void addSongs(Song song) {
        if (songs.contains(song)) {
            System.out.println("해당 곡이 이미 존재합니다.");
        } else {
            songs.add(song);
            reviewMap.put(song, new ArrayList<>());
        }
    }

    public void deleteSongs(Song song) {
        if (songs.contains(song)) {
            songs.remove(song);
            reviewMap.remove(song);
        } else {
            System.out.println("해당 곡이 존재하지 않습니다.");
        }
    }

    public void findSongsByName(String name) {
        boolean found = false;
        for (Song s : songs) {
            if (s.getMusicName().equals(name)) {
                found = true;
                System.out.println(s);
            }
        }
        if (!found) {
            System.out.println("해당 제목의 곡이 없습니다.");
        }
    }

    public void findSongsByArtist(String artistName) {
        boolean found = false;
        for (Song s : songs) {
            if (s.getArtist().equals(artistName)) {
                found = true;
                System.out.println(s);
            }
        }
        if (!found) {
            System.out.println("해당 아티스트의 곡이 없습니다.");
        }
    }

    public void findSongsByGenre(Genre genre) {
        boolean found = false;
        for (Song s : songs) {
            if (s.getGenre().equals(genre)) {
                found = true;
                System.out.println(s);
            }
        }
        if (!found) {
            System.out.println("해당 장르의 곡이 없습니다.");
        }
    }

    public void addReview(Song song, Review review) {
        if (reviewMap.containsKey(song)) {
            reviewMap.get(song).add(review);
        } else {
            System.out.println("해당 곡이 존재하지 않습니다");
        }
    }

    public double avgRating(Song song) {
        List<Review> reviews = reviewMap.get(song);
        if (reviews == null || reviews.isEmpty()) {
            return 0.0;
        }

        double sum = 0.0;
        for (Review r : reviews) {
            sum += r.getRating();
        }
        return sum / reviews.size();
    }
}