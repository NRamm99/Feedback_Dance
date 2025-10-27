public class DanceBattle {
    private final Dancer dancer1;
    private final Dancer dancer2;

    public DanceBattle(Dancer dancer1, Dancer dancer2) {
        this.dancer1 = dancer1;
        this.dancer2 = dancer2;
    }

    public void startBattle() {
        System.out.println("\n💥💃 DANCE BATTLE INITIATED! 💃💥");
        System.out.println("===========================================");
        System.out.printf("👊 %-20s VS %-20s 🕺%n", dancer1.getName(), dancer2.getName());
        System.out.println("===========================================\n");

        dancer1.introduce();
        dancer2.introduce();

        System.out.println("\n🎶 The beat drops... and the crowd roars! 🎶\n");

        dancer1.dance();
        dancer2.dance();

        System.out.println();
        dancer1.scoreDance();
        dancer2.scoreDance();

        if (dancer1.getPoints() > dancer2.getPoints()) {
            System.out.println("\n🏆 " + dancer1.getName() + " wins the dance battle! 👑");
        } else if (dancer2.getPoints() > dancer1.getPoints()) {
            System.out.println("\n🏆 " + dancer2.getName() + " wins the dance battle! 👑");
        } else {
            System.out.println("\n🤝 It's a tie! Both dancers rocked the stage!");
        }

        System.out.println("===========================================\n");
    }
}
