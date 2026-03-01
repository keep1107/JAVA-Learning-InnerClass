public class InnerClass2_Static {	
private static int x=100;

	static class InnerClass2_S2{		
		private static int x=200;
		
		   static class InnerClass2_S3{
			  private static int x=300;
			  
			   public static void play2() {
				   System.out.println(x);
				   System.out.println(InnerClass2_S2.x);
				   System.out.println(InnerClass2_Static.x);
				   
				   
			   }
		   }
		public static void play() {
			System.out.println(x);
			System.out.println(InnerClass2_Static.x);
		}
	}
	public static void main(String[] args) {
		InnerClass2_Static.InnerClass2_S2 s1= new InnerClass2_Static.InnerClass2_S2();
		InnerClass2_S2.InnerClass2_S3 s2= new InnerClass2_S2.InnerClass2_S3();
		s1.play();
		s2.play2();
		System.out.println("get InnerClass2_Static "+InnerClass2_Static.x);
		System.out.println("get InnerClass2_S2"+InnerClass2_S2.x);
		System.out.println("get InnerClass2_S3"+InnerClass2_S2.InnerClass2_S3.x);
		
		 //InnerClass2_Static$InnerClass2_S2$InnerClass2_S3.class檔名

	}

}
