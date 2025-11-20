public class Home {

    public static void main(String[] args) {
        
        ScoreThread obj1 = new ScoreThread();
        SpotifyThread obj2 = new SpotifyThread();
        TimeThread obj3 = new TimeThread();

         obj1.start();
		obj2.start();
		obj3.start();
    }
}