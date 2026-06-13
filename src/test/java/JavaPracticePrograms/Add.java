package JavaPracticePrograms;

//Method overloading
public class Add {
	public void Sum(int a,int b) {
		System.out.println("Sum of 2 numbers="+(a+b));
	}
	public double Sum(double a,double b) {
		//System.out.println("Sum of 2 decimal numbers="+(a+b));
		return a+b;
	}
	public void Sum(int a,int b, int c) {
		System.out.println("Sum of 3 numbers="+(a+b+c));
	}
	public static void main(String[] args) {
		Add a=new Add();
		a.Sum(2, 3);
		a.Sum(3, 6,7);
		System.out.println(a.Sum(2.3,5.6));

	}

}
