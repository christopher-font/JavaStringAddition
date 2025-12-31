public class StringAddition {
		public static String reverseString(String str) {
			String finishedString = "";
			
			for (int i = str.length() - 1; i >= 0; i--) {
				finishedString += str.charAt(i);
			}
			
			return finishedString;
		}

		public static String stringAddition(String num1, String num2) {
			if (num1.length() < num2.length()) {
				String tmp = num2;
				num2 = num1;
				num1 = tmp;
			}
			
			String finishedNum = "";
			boolean carryOver = false;
			
			int i = num1.length() - 1;
			
			for (int j = num2.length() - 1; j >= 0; j--, i--) {
				char num1Digit = num1.charAt(i);
				char num2Digit = num2.charAt(j);
				
				if (carryOver) {
					num2Digit += 1;
					carryOver = false;
				}
				
				while (num2Digit > '0') {
					num1Digit +=1;
					num2Digit -=1;
					
					if (num1Digit > '9') {
						num1Digit = '0';
						carryOver = true;
					}
				}
				
				finishedNum += num1Digit;
			}
			
			while (i >= 0) {
				char digit = num1.charAt(i);
				if (carryOver) {
					digit += 1;
					carryOver = false;
				}
				
				if (digit > '9') {
					digit = '0';
					carryOver = true;
				}
				
				finishedNum += digit;
				i--;
			}
			
			if (carryOver) {
				finishedNum += '1';
			}
			
			return reverseString(finishedNum);
		}
		
	
		public static void main(String[] args) {
			try {
				if (args.length > 2) throw new Exception("Too many arguments!");
			String x = args[0];
			String y = args[1];
			
			String output = stringAddition(x, y);
			
			
			System.out.println(output);
			} catch (Exception e) {
				System.out.println("Insufficient arguments. It should be: java StringAddition [num1] [num2]");
			
				System.out.println("You put:");
				for(int i = 0; i < args.length; i++) {
					System.out.println(i + ": " + args[i]);
				}
			}
		}
}
