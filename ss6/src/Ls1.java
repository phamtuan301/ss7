class Students {
    String studentId;
    String fullName;
    int birthYear;
    double score;
    public Students(String studentId, String fullName, int birthYear, double score) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.birthYear = birthYear;
        this.score = score;
    }
    public void displayInformation() {
        System.out.println("Ma SV:" + studentId);
        System.out.println("Ho va ten:" + fullName);
        System.out.println("Nam sinh:" + birthYear);
        System.out.println("Diem trung binh:" + score);
        System.out.println("\n");
    }
}

public class Ls1 {
    public static void main(String[] args) {
        Students sv = new Students("SV01","Nguyen Van A",1999,8);
        Students sv1 = new Students("SV02","Nguyen Van B",1999,8);
        sv1.displayInformation();
        sv.displayInformation();
    }
}


