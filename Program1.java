class MainProgram2 {
	public static void main(String[] args) {
		Student student1 = new Student(1, "Akshat Kumar", "Java Full Stack", new int[] {11, 22, 33, 44, 55});
		student1.printStudentInfo();
		
		Student student2 = new Student(2, "Bharat Sharma");
		student2.printStudentInfo();
		
		Student student3 = new Student();
		student3.printStudentInfo();
		
		
	}
}