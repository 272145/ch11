// B1a I got 176 sevens in 1000 rolls, 17.6%, 0.9% over the expected 16.7%
//B1b My five games took 2513, 1011, 280, 730, and  537 rolls the average is1014.2, below 1296
//B1 after 10000 trials, the numbers are 2908 and 2718, so the first one is most likely





public class DiceLab {
    public static void main(String[] args) {
		
        countSevens();
        rollYahtzees();
        
        compareDice();
        
    }

    public static void countSevens() {
        Die first = new Die();
        Die second = new Die();
        int count = 0;

        for (int i = 0; i < 1000; i++) {
            if (first.roll() + second.roll() == 7) {
                count++;
            }
        }

        double percent = count * 100.0 / 1000;
        System.out.println("Rolls adding to 7: " + count);
        System.out.println("Percentage: " + percent + "%");
    }

    public static void rollYahtzees() {
        Die[] dice = new Die[5];

        for (int i = 0; i < dice.length; i++) {
            dice[i] = new Die();
        }

        int totalRolls = 0;

        for (int game = 1; game <= 5; game++) {
            int rolls = 0;
            boolean allMatch = false;

            while (!allMatch) {
                allMatch = true;
                dice[0].roll();

                for (int i = 1; i < dice.length; i++) {
                    dice[i].roll();
                    if (!dice[i].matches(dice[0])) {
                        allMatch = false;
                    }
                }
                rolls++;
            }

            System.out.println("Matching value: " + dice[0].getValue());
            System.out.println("Rolls taken: " + rolls);
            totalRolls += rolls;
        }

        System.out.println("Average rolls: " + totalRolls / 5.0);
    }

    public static void compareDice() {
        Die d20 = new Die(20);
        Die first = new Die();
        Die second = new Die();
        int singleCount = 0;
        int pairCount = 0;

        for (int i = 0; i < 10000; i++) {
            if (d20.roll() >= 15) {
                singleCount++;
            }
            if (first.roll() + second.roll() >= 9) {
                pairCount++;
            }
        }

        System.out.println("One d20 at least 15: " + singleCount);
        System.out.println("Two d6 totalling at least 9: " + pairCount);
    }
}
