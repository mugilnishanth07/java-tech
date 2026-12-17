package day3;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class BigDecimal {

	public static void main(String[] args) {
		BigDecimal num =new BigDecimal("12.34567");
		
		BigDecimal result=num.setScale(2,RoundingMode.HALF_UP);
		
		System.out.println(result);

	}

}
