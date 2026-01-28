import java.util.Scanner;

class Program {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter Roll Number: ");
		int sRollNumber = scanner.nextInt();
		System.out.print("Enter Name: ");
		String sName = scanner.nextLine();
		scanner.nextLine();
		System.out.print("Enter Course Name: ");
		String sCourseName = scanner.nextLine();
		System.out.print("Enter Subject 1 Marks: ");
		int sub1Marks = scanner.nextInt();
		System.out.print("Enter Subject 2 Marks: ");
		int sub2Marks = scanner.nextInt();
		System.out.print("Enter Subject 3 Marks: ");
		int sub3Marks = scanner.nextInt();
		System.out.print("Enter Subject 4 Marks: ");
		int sub4Marks = scanner.nextInt();
		System.out.print("Enter Subject 5 Marks: ");
		int sub5Marks = scanner.nextInt();
		
		Student student = new Student();
		
		student.rollNumber = sRollNumber; 
		student.name = sName;
		student.courseName = sCourseName;
		
		student.storeMarks(sub1Marks, sub2Marks, sub3Marks, sub4Marks, sub5Marks);
		
		student.calculateTotalMarks();
		
		student.calculateMarksPercentage();
	}
}