public class InnerClass_Method_Local {//臨時性
private int x=100;

    public void incplay() {
    	
        class InnerClass_Me1{
        	private int x=200;
        	
        	public void incplay2() {
        		
        		class InnerClass_Me3{
        			private int x=170;
        			public void incplay3() {
        				System.out.println(x);
        				
        			}
        			
        		}
        		InnerClass_Me3 mlo3=new InnerClass_Me3();
        	    mlo3.incplay3();
        	}
        	
        }
        InnerClass_Me1 mlo2=new InnerClass_Me1();
        mlo2.incplay2();
        System.out.println(mlo2.x);
    }
        
	public static void main(String[] args) {
		InnerClass_Method_Local mlo1=new InnerClass_Method_Local();
		System.out.println(mlo1.x);
		mlo1.incplay();

	}//InnerClass_Method_Local$1InnerClass_Me1$1InnerClass_Me3.class檔名(多流水號，長在方法內)

}
