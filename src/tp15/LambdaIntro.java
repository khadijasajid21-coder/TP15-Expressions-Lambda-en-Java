package tp15;

public class LambdaIntro {

	public static void main(String[] args) {
		System.out.println("Bienvenue dans le TP sur les expressions lambda! ");
		Calculateur addition = new Calculateur() {
			
			@Override
			public int Calculer(int a, int b) {
				// TODO Auto-generated method stub
				return a+b;
			}
		};
		Calculateur additionLamba= (a,b) -> a+b;
	System.out.println("Addition traditionnelle :" + addition.Calculer(5, 3));
	System.out.println("Addition avec lamba : " + additionLamba.Calculer(5, 3));
	}
}
