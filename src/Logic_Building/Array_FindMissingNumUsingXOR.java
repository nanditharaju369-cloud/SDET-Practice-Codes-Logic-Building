package Logic_Building;

public class Array_FindMissingNumUsingXOR {

	public static void main(String[] args) {
		

		        int a[] = {1, 2, 4, 5, 6};
		        int xor1 = 0;
		        int xor2 = 0;

		        // XOR numbers from 1 to 6
//		        👉 Same bits → 0
//		        👉 Different bits → 1
		        for(int i = 1; i <= 6; i++) {
		            xor1 = xor1 ^ i;
		        }

		        // XOR array elements
		        for(int i = 0; i < a.length; i++) {
		            xor2 = xor2 ^ a[i];
		        }

		        int missing = xor1 ^ xor2;
		        System.out.println("Missing number is: " + missing);
		    }
		}

	


