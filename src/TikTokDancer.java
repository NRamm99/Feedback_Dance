public class TikTokDancer extends Dancer {

    public TikTokDancer(String name, String style) {
        super(name, style);
    }

    @Override
    public void dance() {
        System.out.printf("📱 %-20s | 🎵 %-25s → films a 7-second viral masterpiece! 💅🎥%n", name, style);
    }
}
