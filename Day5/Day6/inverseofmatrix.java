package Day6;
public class inverseofmatrix {

	public static void main(String[] args) {
		double a=1,b=2;
		double c=3,d=4;
		double determinant =(a*d)-(b*c);
            if(determinant==0) {
            	System.out.println("Inverse does not exist");
            }
            	else {
            		System.out.println("Inverse Mateix");
            		System.out.println(d/determinant+" "+(-b/determinant));
            		System.out.println(a/determinant+" "+(-c/determinant));
            	}
            }
	}


