package inheritence;

public class B extends A {
private int x=6;

	
	
	public B(int x, int y) {
		super(x, y);
		
	}


	public void add() {
		int x=3;
		int y=1;
		//System.out.println(this.x+y);
		System.out.println(super.x+y);
	}


	@Override
	public String toString() {
		return "B [x=" + x + ", y=" + y + "]";
	}

}
