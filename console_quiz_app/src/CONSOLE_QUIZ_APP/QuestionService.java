package CONSOLE_QUIZ_APP.src.CONSOLE_QUIZ_APP;

import java.util.Scanner;

public class QuestionService {
        Question[] questions = new Question[5];
        String selection[] =new String[5];

        public QuestionService() {
            questions[0] = new Question(1, "Size of int in Java?", "2 bytes", "4 bytes", "8 bytes", "1 byte", "4 bytes");
            questions[1] = new Question(2, "Size of byte in Java?", "4 bytes", "2 bytes", "1 byte", "8 bytes", "1 byte");
            questions[2] = new Question(3, "Size of short in Java?", "2 bytes", "4 bytes", "1 byte", "8 bytes", "2 bytes");
            questions[3] = new Question(4, "Size of long in Java?", "2 bytes", "4 bytes", "8 bytes", "16 bytes", "8 bytes");
            questions[4] = new Question(5, "Size of float in Java?", "2 bytes", "4 bytes", "8 bytes", "1 byte", "4 bytes");
        }

        public void playQuiz() {
            int i=0;
            for (Question x : questions) {
                System.out.println(x.getId()+" : "+x.getQuestion());
                System.out.println("opt1 :"+x.getOpt1());
                System.out.println("opt2 :"+x.getOpt2());
                System.out.println("opt3 :"+x.getOpt3());
                System.out.println("opt4 :"+x.getOpt4());
                Scanner sc = new Scanner(System.in);
                selection[i++] = sc.nextLine();
            }
            for(int x=0;x<selection.length;x++)
            {
                System.out.print(selection[x]+" : ");
            }
            System.out.println();
        }
        public void getScore()
        {
            int score=0;
            for(int i=0;i<questions.length;i++)
            {
                Question que=questions[i];
                String originalAnswer=que.getAnswer();
                String userAnswer =selection[i];
                if(originalAnswer.equals(userAnswer))
                {
                    score++;
                }
            }
            System.out.println("your score is :"+score);
        }
    public void KeySheet() {
        int i = 0;
        for (Question q : questions) {
            System.out.println("\nQ" + q.getId() + ": " + q.getQuestion());
            System.out.println("A: " + q.getOpt1());
            System.out.println("B: " + q.getOpt2());
            System.out.println("C: " + q.getOpt3());
            System.out.println("D: " + q.getOpt4());
            System.out.println("Correct Answer : " + q.getAnswer());
            System.out.println("Your Answer    : " + selection[i]);

            if (q.getAnswer().equals(selection[i])) {
                System.out.println("_/_/_/_/_/ CORRECT ANSWER _/_/_/_/_/");
            } else {
                System.out.println("XXXXXXX WRONG ANSWER XXXXXXX");
            }
            i++;
        }
    }

}
