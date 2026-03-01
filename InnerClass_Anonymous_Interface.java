public class InnerClass_Anonymous_Interface {

	interface HelloWorld{
		public void add(int age,String name);
	}
	public static void main(String[] args) {
		HelloWorld hd =new HelloWorld() {
			public void add(int age,String name) {
				System.out.println("Your name："+name+"; Your age："+age);
			}
		};
		sayhi(25,"Joe",hd);
		
		sayhi(30,"Paul",new HelloWorld() {
			public void add(int age,String name) {
				System.out.println("Your name："+name+"; Your age："+age);
			}
		});

	}
	private static void sayhi(int age,String name,HelloWorld o) {
		o.add(age,name);
	}

}
