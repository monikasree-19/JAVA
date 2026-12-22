abstract class Question {

    String questionText;
    final int maximumMarks;

    Question(String questionText, int maximumMarks) {
        this.questionText = questionText;
        this.maximumMarks = maximumMarks;
    }

    void displayQuestion() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + maximumMarks);
    }

    abstract void evaluateAnswer(String answer);
}

class MultipleChoiceQuestion extends Question {

    String correctAnswer;

    MultipleChoiceQuestion(String questionText, int marks,
                           String correctAnswer) {

        super(questionText, marks);
        this.correctAnswer = correctAnswer;
    }

    @Override
    void evaluateAnswer(String answer) {

        if (answer.equalsIgnoreCase(correctAnswer)) {
            System.out.println("Correct Answer!");
            System.out.println("Marks Obtained: " + maximumMarks);
        } else {
            System.out.println("Wrong Answer!");
            System.out.println("Marks Obtained: 0");
        }
    }
}

class DescriptiveQuestion extends Question {

    DescriptiveQuestion(String questionText, int marks) {
        super(questionText, marks);
    }

    @Override
    void evaluateAnswer(String answer) {

        if (answer.length() >= 50) {
            System.out.println("Answer accepted for evaluation.");
            System.out.println("Marks Obtained: " + maximumMarks);
        } else {
            System.out.println("Answer is too short.");
            System.out.println("Marks Obtained: 0");
        }
    }
}

public class OnlineExaminationPlatform {

    public static void main(String[] args) {

        MultipleChoiceQuestion mcq =
                new MultipleChoiceQuestion(
                        "Which language is used for Android development?",
                        5, "Java");

        DescriptiveQuestion descriptive =
                new DescriptiveQuestion(
                        "Explain Object Oriented Programming.",
                        10);

        System.out.println("Multiple Choice Question");

        mcq.displayQuestion();
        mcq.evaluateAnswer("Java");

        System.out.println();

        System.out.println("Descriptive Question");

        descriptive.displayQuestion();
        descriptive.evaluateAnswer(
                "Object Oriented Programming is a programming approach "
                + "based on classes and objects.");
    }
}