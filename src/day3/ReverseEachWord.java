package day3;

public class ReverseEachWord {

	public static void main(String[] args) {
	String str=	"Java is awesome";
	String[] srr=str.split(" ");
	for(int i=0;i<srr.length;i++) {
		char[] ch=srr[i].toCharArray();
		for(int j=ch.length-1;j>=0;j--) {
			System.out.print(ch[j]);
		}
		System.out.print(" ");
		
	}

	}

}
