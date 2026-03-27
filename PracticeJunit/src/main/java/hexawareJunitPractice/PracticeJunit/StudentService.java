package hexawareJunitPractice.PracticeJunit;

public class StudentService {
	public int getMarks() {
        return 80;
    }

    public String getName() {
        return "Shalini";
    }

    public String getCity() {
        return null;
    }

    public boolean isPassed(int marks) {
        return marks >= 40;
    }

    // ⭐ Bonus
    public String getGrade(int marks) {
        if (marks >= 90) return "A";
        else if (marks >= 60) return "B";
        else return "C";
    }

}
