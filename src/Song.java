public class Song {
    private String musicName;
    private String artist;
    private Genre genre;

    public String getMusicName(){
        return musicName;
    }
    public String getArtist(){
        return artist;
    }
    public Genre getGenre(){
        return genre;
    }
    public Song(String musicName, String artist, Genre genre){
            this.musicName = musicName;
            this.artist = artist;
            this.genre = genre;
    }

    @Override
    public String toString() {
        return "제목: " + musicName + " | 아티스트: " + artist + " | 장르: " + genre;
    }

}
