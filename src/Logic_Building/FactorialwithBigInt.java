package Logic_Building;

import java.math.BigInteger;

public class FactorialwithBigInt {

	public static void main(String[] args) {
		int num=50;
		BigInteger res=BigInteger.ONE;//need to assign 1 like this
		for(int i=1;i<=num;i++) {
		//	res=res.multiply(BigInteger.valueOf(i));
			res=res.multiply(BigInteger.valueOf(i));
		}
		System.out.println(res);
				
	}

}
