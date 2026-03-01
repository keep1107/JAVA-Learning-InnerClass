public class InnerClass1_Member {
private int x=100;
private String y="get it！！";
	public class InnerClass_M2{
		private int zz=500;
		 public class InnerClass_M3{
			 private int zz=900;
			 public void play2() {
				    System.out.println(zz);
					System.out.println(InnerClass_M2.this.zz);//被遮敝，能取。
					System.out.println(y);
					System.out.println(InnerClass1_Member.this);
					System.out.println(InnerClass_M2.this);
			 }
		 }
		public void play() {//只能取不能改
			int x=200;
			System.out.println(x);
			System.out.println(InnerClass1_Member.this.x);//被遮敝，能取。
			System.out.println(y);
			System.out.println(InnerClass1_Member.this);
		}
	}
	public static void main(String[] args) {
		InnerClass1_Member m1=new InnerClass1_Member();
		InnerClass1_Member.InnerClass_M2 mm2 =m1.new InnerClass_M2();
		InnerClass_M2.InnerClass_M3 mo3=mm2.new InnerClass_M3();
		
		mm2.play();
		mo3.play2();
		System.out.println(m1);
		System.out.println(mm2);
		System.out.println(mo3);
           //InnerClass1_Member$InnerClass_M2$InnerClass_M3.class檔名
	}

}
