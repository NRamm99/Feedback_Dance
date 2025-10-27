public class Dancer {
    protected final String name;
    protected final String style;
    protected int points;

    public Dancer(String name, String style) {
        this.name = name;
        this.style = style;
        this.points = 0;
    }

    public void dance() {
        System.out.printf("💃 %-20s | 🎵 %-25s → is grooving to the rhythm! 🎶%n", name, style);
    }

    public void showInfo() {
        System.out.printf("👤 %-20s | 🎵 %-25s%n", name, style);
    }

    public void introduce(){
        System.out.printf("🎤 %-20s | 🎵 %-25s → steps onto the stage, ready to impress! 🌟%n", name, style);

    }

    public void scoreDance() {
        int score = (int) (Math.random() * 10) + 1; // random score 1–10
        points += score;
        System.out.printf("🏅 %-20s | scored %-2d points this round (Total: %d)%n", name, score, points);
    }

    public int getPoints() {
        return points;
    }

    public String getName() {
        return name;
    }
}
