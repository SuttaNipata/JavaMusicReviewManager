public class Main {
    public static void main(String[] args) {
        //테스트 코드들은 제미나이가 짰습니다.
        SongManagement manager = new SongManagement();

        Song s1 = new Song("Nights", "Frank Ocean", Genre.RNB);
        Song s2 = new Song("Nights", "Billy Woods", Genre.HIPHOP);
        Song s3 = new Song("Pink + White", "Frank Ocean", Genre.RNB);
        Song s4 = new Song("yes", "Ken Carson", Genre.HIPHOP);
        Song s5 = new Song("HAZARD DUTY PAY!", "JPEGMAFIA", Genre.HIPHOP);
        Song s6 = new Song("Numb", "Linkin Park", Genre.ROCK);
        Song s7 = new Song("In the End", "Linkin Park", Genre.ROCK);

        manager.addSongs(s1);
        manager.addSongs(s2);
        manager.addSongs(s3);
        manager.addSongs(s4);
        manager.addSongs(s5);
        manager.addSongs(s6);
        manager.addSongs(s7);

        // 중복 테스트
        manager.addSongs(s1);

        System.out.println("\n=== 제목으로 검색: Nights ===");
        manager.findSongsByName("Nights");

        System.out.println("\n=== 아티스트로 검색: Frank Ocean ===");
        manager.findSongsByArtist("Frank Ocean");

        System.out.println("\n=== 장르로 검색: HIPHOP ===");
        manager.findSongsByGenre(Genre.HIPHOP);

        // 정상 리뷰 추가
        try {
            manager.addReview(s1, new Review(5.0, "비트전환 ㄹㅈㄷ"));
            manager.addReview(s1, new Review(4.5, "명반"));
            manager.addReview(s4, new Review(3.5, "가끔씩 생각남"));
            manager.addReview(s6, new Review(4.8, "RIP"));
        } catch (MyException e) {
            System.out.println("리뷰 추가 중 오류: " + e.getMessage());
        }

        // 잘못된 평점 리뷰 생성 차단 테스트 (예외 발생 시 객체 생성 및 addReview 스킵)
        System.out.println("\n=== 잘못된 리뷰 생성 차단 테스트 ===");
        try {
            Review invalidReview = new Review(6.5, "범위 초과 평점");
            manager.addReview(s1, invalidReview);
            System.out.println("이 줄은 실행되지 않아야 합니다.");
        } catch (MyException e) {
            System.out.println("리뷰 생성 차단됨: " + e.getMessage());
        }

        System.out.println("\n=== 평균 평점 테스트 ===");
        System.out.println("Nights (Frank Ocean) 평균 평점(기대값 4.75): " + manager.avgRating(s1));
        System.out.println("yes (Ken Carson) 평균 평점(기대값 3.5): " + manager.avgRating(s4));
        System.out.println("In the End (Linkin Park) 리뷰 없음 평균 평점(기대값 0.0): " + manager.avgRating(s7));

        // 곡 삭제 후 재조회 테스트
        System.out.println("\n=== 곡 삭제 테스트 (Billy Woods - Nights 삭제) ===");
        manager.deleteSongs(s2);
        manager.findSongsByName("Nights");
    }
}