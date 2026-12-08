//single Inheritance

package pack_one;

public class Bullet extends  Bike{
	
	Bullet(String brand)
	{
		super("2026");
	System.out.println(brand);
	
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bullet obj=new Bullet("Yamaha");
		obj.start();
		/*obj.start(100,200);
		System.out.println(obj.start(100,200));*/
		obj.wheel();
		
		
	}
	public void wheel()
	{
		System.out.println("Bullet wheel");
	}
	
	

}
