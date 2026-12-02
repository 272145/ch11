public class WordleGame {
    private String secret;
    private int guessesLeft = 6;
    private boolean solved = false;

    public WordleGame(String secret) {
        this.secret = secret;
    }

    public int getGuessesLeft() {
        return guessesLeft;
    }

    public boolean isSolved() {
        return solved;
    }

    public boolean isOver() {
        return solved || guessesLeft == 0;
    }

    public String guess(String word) {
        if (isOver()) {
            return "GAME OVER";
        }

        String pattern = "";

        for (int i = 0; i < word.length(); i++) {
            String letter = word.substring(i, i + 1);

            if (letter.equals(secret.substring(i, i + 1))) {
                pattern += "G";
            } else if (secret.indexOf(letter) >= 0) {
                pattern += "Y";
            } else {
                pattern += "-";
            }
        }

        guessesLeft--;
        solved = word.equals(secret);
        return pattern;
    }
}
