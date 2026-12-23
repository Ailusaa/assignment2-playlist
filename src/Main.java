public class Main {
    public static void main(String[] args) {

        Artist travis = new Artist("Travis Scott", "hip-hop", 2012);
        Artist billie = new Artist("Billie Eilish", "pop", 2015);
        Artist don = new Artist("Don Toliver", "rap", 2017);


        Song s1 = new Song("SICKO MODE", travis, 312);
        Song s2 = new Song("goosebumps", travis, 243);
        Song s3 = new Song("Ailusa", billie, 185);
        Song s4 = new Song("BIRDS OF A FEATHER", billie, 210);
        Song s5 = new Song("No Idea", don, 154);

        Artist badArtist = new Artist("   ", "", 1800);
        Song badSong = new Song("", null, 5000);
        System.out.println("Invalid artist: " + badArtist);
        System.out.println("Invalid song: " + badSong);
        System.out.println();

        Playlist p1 = new Playlist("Morning Vibes", 10);
        Playlist p2 = new Playlist("Chill Mix", 10);

        p1.add(s1);
        p1.add(s2);
        p1.add(s3);

        p2.add(s1);
        p2.add(s4);

        p1.playAll();
        p1.playAll();
        p2.playAll();

        s1.like();
        s1.like();
        s2.like();
        s4.like();

        System.out.println("--- Reports ---");
        p1.printReport();
        System.out.println();
        p2.printReport();
        System.out.println();

        System.out.println("Shared song plays in p1: " + p1.get(0).getPlays());
        System.out.println("Shared song plays in p2: " + p2.get(0).getPlays());
        System.out.println();

        System.out.println("moveUp(2) in p1: " + p1.moveUp(2));
        System.out.println("Removed from p1 at index 1: " + p1.remove(1));
        System.out.println("Most played in p1: " + p1.mostPlayed());
        System.out.println();
        p1.printReport();
        System.out.println();

        Song[] copy = p1.getSongs();
        copy[0] = null;
        System.out.println("After setting copy[0] = null, p1.get(0) is still: " + p1.get(0));
    }
}