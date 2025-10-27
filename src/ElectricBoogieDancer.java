public class ElectricBoogieDancer extends Dancer {

    public ElectricBoogieDancer(String name, String style) {
        super(name, style);
    }

    @Override
    public void dance() {
        System.out.printf("⚡ %-20s | 🎵 %-25s → electrifies the dance floor! 🤖💥%n", name, style);
    }

    public void popAndLock(){
        System.out.printf("🤖 %-20s | 🎵 %-25s → pops, locks, and freezes mid-spin! 🧊🔥%n", name, style);
    }
}
