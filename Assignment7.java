package basics.programs;

public class Assignment7 {
	static int a = 40, b = 80, c = 98;

	public static void main(String[] args) {

		if (b >= a) {

			if (c < a) {
				System.out.println("c is lesser than a");

			} else {
				System.out.println("else block is displayes as parent if block condition is not meet the requirement");

			}

		}

		else {
			System.out.println("all condtions are false so parent else block is executing");

		}

	}

}
