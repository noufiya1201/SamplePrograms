package pack_one;

public class College {
	College()
	{
		System.out.println("Student Details");
		System.out.println("***************");

		System.out.println("college name is MES COLLEGE");
	}
	College(String grade,int mark )
	{
		this();
		System.out.println("Student's mark is"+" "+mark);
		System.out.println("Student's grade is"+" "+grade);
	}
	public String collegeId(String a)
	{
		return a;
	}

}
