package pack_one;

public class Students extends College {

	public String studentId(String b)
	{
		return b;
	}
	Students(String name)
	{
		super("A+",98);
		System.out.println("Student name is:"+name);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
     Students obj=new Students("Noufiya");
     System.out.println("college Id is :");
     System.out.println(obj.collegeId("clg_101"));
     System.out.println("Student Id is:");
     System.out.println(obj.studentId("stud_101"));
    
	}
	

}
