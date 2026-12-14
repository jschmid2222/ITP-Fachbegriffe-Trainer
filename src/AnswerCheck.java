public class AnswerCheck {

    public boolean checkAnswer(String[] correctAnswers, String userAnswer) {

        if (userAnswer.trim().isEmpty()) {
            throw new IllegalArgumentException("Bitte gib eine Antwort ein!");
        }

        userAnswer = userAnswer.replace(" ", "");

        for (String answer : correctAnswers) {
            answer = answer.replace(" ", "");

            if (answer.equalsIgnoreCase(userAnswer)) {
                return true;
            }
        }

        return false;
    }
}
