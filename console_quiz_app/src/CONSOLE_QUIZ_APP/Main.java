package CONSOLE_QUIZ_APP.src.CONSOLE_QUIZ_APP;
public class Main {
    public static void main(String[] args) {
        QuestionService service = new QuestionService();
        service.playQuiz();
        service.getScore();
        service.KeySheet();
    }
}
