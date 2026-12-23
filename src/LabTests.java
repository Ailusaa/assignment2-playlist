public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            System.out.println("PASS: " + name);
            passed++;
        } else {
            System.out.println("FAIL: " + name);
            failed++;
        }
    }

    public static void main(String[] args) {
        Artist a = new Artist("Aru Nova", "pop", 2018);
        check("Artist normal toString", a.toString().equals("Aru Nova (pop, since 2018)"));

        Song s1 = new Song("Track 1", a, 185);
        s1.play();
        s1.play();
        check("Song like once returns true", s1.like());
        check("Song likeRate is 0.5", s1.likeRate() == 0.5);

        Playlist p = new Playlist("Mix", 3);
        p.add(s1);
        check("Playlist add increases count", p.getCount() == 1);


        Artist aMin = new Artist("Old", "jazz", 1900);
        Artist aMax = new Artist("New", "rock", 2026);
        check("Artist debutYear 1900 valid", aMin.getDebutYear() == 1900);
        check("Artist debutYear 2026 valid", aMax.getDebutYear() == 2026);
        check("Artist isActiveIn exact debut year", a.isActiveIn(2018));

        Playlist pSmall = new Playlist("Tiny", 0);
        Playlist pBig = new Playlist("Huge", 500);
        check("Playlist capacity clamped to 1", pSmall.getCapacity() == 1);
        check("Playlist capacity clamped to 100", pBig.getCapacity() == 100);


        Artist badArtist = new Artist(null, "  ", 2050);
        check("Invalid artist name fallback", badArtist.getName().equals("Unknown artist"));
        check("Invalid artist genre fallback", badArtist.getGenre().equals("other"));
        check("Invalid artist year fallback", badArtist.getDebutYear() == 0);

        Song badSong = new Song("", null, 0);
        check("Invalid song title fallback", badSong.getTitle().equals("Untitled"));
        check("Invalid song duration unknown", badSong.duration().equals("-:--"));
        check("Like without play returns false", !badSong.like());

        check("Playlist rejects duplicate object", !p.add(s1));
        check("Playlist remove bad index returns null", p.remove(-1) == null);

        Song[] copy = p.getSongs();
        copy[0] = null;
        check("getSongs() returns a defensive copy", p.get(0) == s1);

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}