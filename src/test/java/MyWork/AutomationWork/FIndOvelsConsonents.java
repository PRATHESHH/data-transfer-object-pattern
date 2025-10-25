package MyWork.AutomationWork;

public class FIndOvelsConsonents {

	public static void main(String[] args) {
		String str = "Automation testing";
		str=str.toLowerCase();
		int vowels=0,consonents=0;
		//int consonents=0;
		for (char ch: str.toCharArray()) {
			if(ch >= 'a' && ch <= 'z') {
				if ("aeiou".indexOf(ch)!= -1) 
					vowels++;
				else
					consonents++;

			}
		}
		System.out.println("Number of vowels "+ vowels);
		System.out.println("Number of consonents "+consonents);
		

	}

}
