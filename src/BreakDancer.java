public class BreakDancer extends Dancer {

    public BreakDancer(String name, String style) {
        super(name, style);
    }

    @Override
    public void dance() {
        System.out.printf("🌀 %-20s | 🎵 %-25s → spins into a wild breakdance frenzy! 🧢🔥%n", name, style);
    }
}