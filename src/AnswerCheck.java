public class AnswerCheck {

    public boolean checkAnswer(String correctAnswer, String userAnswer) {
        correctAnswer = correctAnswer.replace(" ", "");
        userAnswer = userAnswer.replace(" ", "");

        return correctAnswer.equalsIgnoreCase(userAnswer);
    }
}
