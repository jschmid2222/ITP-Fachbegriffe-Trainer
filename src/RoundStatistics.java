public class RoundStatistics {

    private int correct = 0;
    private int incorrect = 0;

    public void addAnswer(boolean result) {
        if (result) {
            correct++;
        } else {
            incorrect++;
        }
    }

    public int getCorrect() {
        return correct;
    }

    public int getIncorrect() {
        return incorrect;
    }

    public int getTotal() {
        return correct + incorrect;
    }

    public void reset() {
        correct = 0;
        incorrect = 0;
    }
}
