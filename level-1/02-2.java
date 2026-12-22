class AveragePcmMarks {
    public static void main(String[] args) {
        String name = "Sam";
        int mathsMark = 94;
        int physicsMark = 95;
        int chemistryMark = 96;
        int maxMarksPerSubject = 100;
        int numberOfSubjects = 3;
        double percentageMultiplier = 100.0;

        int totalMarks = mathsMark + physicsMark + chemistryMark;
        int totalMaxMarks = numberOfSubjects * maxMarksPerSubject;
        double averagePercentMark = ((double) totalMarks / totalMaxMarks) * percentageMultiplier;

        System.out.println(name + "'s average mark in PCM is " + averagePercentMark);
    }
}
