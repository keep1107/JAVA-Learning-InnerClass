public class InnerClass_Anonymous_lambda {

	interface Homework{
		public void passAndAccount(String account,String pass);
	}
	interface Homework2{
		public void greet();
	}
	public static void main(String[] args) {
		Homework hw=(account,pass)->System.out.println("Your account："+account+"; Your password："+pass);
		goPA("ketp1865","s123456",hw);
		
		goPA("Joe111758","ro1585947",(account,pass)->System.out.println("Your account："+account+"; Your password："+pass));
		
		Homework2 hw2=()->System.out.println("★I like java★");
		reGo(hw2);
		
		reGo(()->System.out.println("★java java java java★"));

	}
	private static void goPA(String a,String p,Homework o) {
	   o.passAndAccount(a,p);
	}
	private static void reGo(Homework2 o) {
		o.greet();
	}

}
