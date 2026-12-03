import java.util.Scanner;

public class ClassNotes {
   static Scanner input = new Scanner(System.in);

   public static void main(String[] args) {
      System.out.print("Sinifinizdaki ogrenci sayisini giriniz: ");
      int studentN = input.nextInt();
      System.out.print("Her ogrencinin girdigi sinav sayisini giriniz: ");
      int examN = input.nextInt();

      int[][] arr = createAnArr(studentN, examN);

      // Write Note List
      writeNList(arr);

      // Find most successful student
      int topStudent = findGenius(arr);
      System.out.println("En basarili ogrenci: Student " + topStudent);

      // Find most difficult exam
      int difficultExam = findDifficult(arr);
      System.out.println("En zor sinav: Exam " + difficultExam);
   }

   public static int[][] createAnArr(int student, int exam) {
      int[][] newClass = new int[student][exam];
      for (int i = 0; i < student; i++) {
         for (int k = 0; k < exam; k++) {
            System.out.print("Lutfen " + (i + 1) + ". ogrenci icin " + (k + 1) + ". sinav notunu giriniz: ");
            newClass[i][k] = input.nextInt();
         }
      }
      return newClass;
   }

   public static void writeNList(int[][] array) {
      for (int i = 0; i < array.length; i++) {
         System.out.print("Student " + (i + 1) + " >> ");
         for (int k = 0; k < array[i].length; k++) {
            System.out.print(array[i][k] + " ");
         }
         System.out.print("\n");
      }
   }

   public static int findGenius(int[][] array) {
      int topStudentID = 1;
      double topAverage = -1;

      for (int i = 0; i < array.length; i++) {
         double average = 0;
         for (int k = 0; k < array[i].length; k++) {
            average += array[i][k];
         }
         average = average / array[i].length;
         if (average > topAverage) {
            topAverage = average;
            topStudentID = i + 1;
         }
      }
      return topStudentID;
   }

   public static int findDifficult(int[][] array) {
      int topDifficult = 1;
      double minAverage = Double.MAX_VALUE;
      int examLength = array[0].length;

      for (int i = 0; i < examLength; i++) {
         double average = 0;
         for (int k = 0; k < array.length; k++) {
            average += array[k][i];
         }
         average = average / array.length;
         if (average < minAverage) {
            minAverage = average;
            topDifficult = i + 1;
         }
      }
      return topDifficult;
   }
}
