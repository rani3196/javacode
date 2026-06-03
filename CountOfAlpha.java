package basics.programs;

import java.util.Arrays;

public class CountOfAlpha {
	static int countOfAlpha=0; 
	static int countOfSpecial=0;
	static int countOfNumeric=0;
	static int countOfSpace=0;

/*	public static void main(String[] args) {
		
		String input ="A 9#%";
		
		char c1 [] = input.toCharArray();
		
		System.out.println(Arrays.toString(input.toCharArray()));
		
		for (int i=0; i<input.length();i++) {
			
			System.out.println("For index=> " + i);
			boolean b1 =Character.isAlphabetic(c1[i]);
			
			System.out.println("Alphabet=> " + b1);
				
			if(b1) {
				
				countOfAlpha++;
			}
			
			System.out.println("=======================");
			
			boolean b2 =Character.isDigit(c1[i]);
			System.out.println("Numeric=> " + b2);
if(b2) {
				
	countOfNumeric++;
			}

System.out.println("=======================");

			boolean b3 =Character.isWhitespace(c1[i]);
			System.out.println("Whitespace=> " + b3);
			
			if(b3) {
				
				countOfSpace++;
						}
			
			System.out.println("=======================");
			
			
			
			
			System.out.println("countOfAlpha " + countOfAlpha);
			
			System.out.println("countOfWhitespace " + countOfSpace);
			System.out.println("countOfNumeric " + countOfNumeric);	;
			countOfSpecial =input.length()-(countOfSpace+countOfAlpha +countOfNumeric);
			System.out.println("countOfSpecial " + countOfSpecial);
			
			
			
			
			}
		
		
		}
		
		
	}*/
	
	

		public static void main(String[] args) {
			
			String input ="ABC 9 44@#%*";
			
			char c1 [] = input.toCharArray();
			
			System.out.println(Arrays.toString(input.toCharArray()));
			
			for (int i=0; i<input.length();i++) {
				
				System.out.println("For index=> " + i);
				boolean b1 =Character.isAlphabetic(c1[i]);
				
				System.out.println("Alphabet=> " + b1);
				System.out.println("=======================");
					
				if(b1) {
					
					countOfAlpha++;
				}
				
				else if(Character.isWhitespace(c1[i])) {
					
					countOfSpace++;
					boolean b2 =Character.isAlphabetic(c1[i]);
					
					System.out.println("countOfSpace=> " + b2);
					System.out.println("=======================");
				}
				else if(Character.isDigit(c1[i])) {
				
					countOfNumeric++;
               boolean b3 =Character.isAlphabetic(c1[i]);
					
					System.out.println("countOfNumeric=> " + b3);
					System.out.println("=======================");
				}
				
				else {
					
					countOfSpecial =input.length()-(countOfSpace+countOfAlpha +countOfNumeric);

				}
				
			}
				
				System.out.println("=======================");
				
				
				
				System.out.println("countOfAlpha " + countOfAlpha);
				System.out.println("countOfWhitespace " + countOfSpace);
				System.out.println("countOfNumeric " + countOfNumeric);	;
				countOfSpecial =input.length()-(countOfSpace+countOfAlpha +countOfNumeric);
				System.out.println("countOfSpecial " + countOfSpecial);
				
				
				
				
				
			
			
			}
			
			
		}





