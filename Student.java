class Student {
	int rollNumber;
	String name;
	String courseName;
	int[] subjectsMarks;
	
	Student() {
	}
	
	Student(int rNumber, String sName) {
		rollNumber = rNumber;
		name = sName;
	}
	
	Student(int rNumber, String sName, String cName, int[] sMarks) {
		rollNumber = rNumber;
		name = sName;
		courseName = cName;
		subjectsMarks = sMarks;
	}
	
	void calculateTotalMarks() {
		int totalMarks = 0;
		
		for (int marks : subjectsMarks) {
			totalMarks += marks;
		}
		
		System.out.println("Total Marks obtained is " + totalMarks + " out of 500.");
	}
	
	void calculateMarksPercentage() {
		float marksPercentage = 0;
		int totalMarks = 0;
		
		for (int marks : subjectsMarks) {
			totalMarks += marks;
		}
		
		marksPercentage = ((float)totalMarks / 500) * 100;
		System.out.println("Total Percentage obtained is " + marksPercentage + "%");
	}
	
	void storeMarks(int sMarks1, int sMarks2, int sMarks3, int sMarks4, int sMarks5) {
		subjectsMarks = new int[] {sMarks1, sMarks2, sMarks3, sMarks4, sMarks5};
		
		System.out.println("Marks successfully saved.");
	}
	
	void printStudentInfo() {
		System.out.println("Roll Number: " + rollNumber);
		System.out.println("Student Name: " + name);
		System.out.println("Course Name: " + courseName);
	}
}