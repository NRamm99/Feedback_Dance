import java.util.ArrayList;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        ArrayList<Dancer> dancers = getDancers();

        Tools.clearConsole();

        for (Dancer d : dancers) {
            d.introduce();
            d.showInfo();
            d.dance();
            if (d instanceof ElectricBoogieDancer) {
                ((ElectricBoogieDancer) d).popAndLock();
            }
            System.out.println();
        }

        DanceBattle battle = new DanceBattle(dancers.get(0), dancers.get(1));
        battle.startBattle();

        DanceBattle battle2 = new DanceBattle(dancers.get(2), dancers.get(3));
        battle2.startBattle();

        dancers.sort(Comparator.comparingInt(Dancer::getPoints).reversed());

        System.out.println("🏁 FINAL RANKINGS:");
        System.out.println("===========================================");
        for (Dancer d : dancers) {
            System.out.printf("⭐ %-25s | Points: %d%n", d.getName(), d.getPoints());
        }
        System.out.println("===========================================");

    }

    private static ArrayList<Dancer> getDancers() {
        ArrayList<Dancer> dancers = new ArrayList<>();
        Dancer ramm = new Dancer("Ramm 'The Stiff Groove' Deluxe", "Aggressive Interpretive Jazz");
        Dancer zaptoes = new ElectricBoogieDancer("DJ Zaptoes McVoltage", "Electro-Funk Breakdance");
        Dancer flex = new BreakDancer("Twistmaster Flex", "Concrete Tornado Flow");
        Dancer swipe = new TikTokDancer("Lil Swipe Rizzington", "Algorithmic Hip Thrusts");

        dancers.add(ramm);
        dancers.add(zaptoes);
        dancers.add(flex);
        dancers.add(swipe);
        return dancers;
    }
}