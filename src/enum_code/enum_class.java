package enum_code;

public class enum_class {
	
	public void payment(Main_enum pay ) {
		if(pay ==Main_enum.CASH || pay==Main_enum.CHEQUE||pay==Main_enum.UPI) {
			System.out.println("Processing....");
		}
	}

}
