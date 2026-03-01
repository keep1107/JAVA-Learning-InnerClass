public class InnerClass_Anonymous {//class的
	
	static class Anonymous2{
		public void add(int a,int b) {
			System.out.println(a+b);
		}
	}

	public static void main(String[] args) {
		
		Anonymous2 an1=new Anonymous2() {
			public void add(int a,int b) {
				System.out.println("1 "+(a+b));
			}
		};
		say(15,100,an1);
		
		
		say(15,100,new Anonymous2() {
			public void add(int a, int b) {
				System.out.println("2 "+(a+b));
			}
		});
          
	}
	private static void say(int a,int b,Anonymous2 o) {
	  o.add(a,b);
	}

}
