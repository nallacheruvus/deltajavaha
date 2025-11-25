package co.sa.cls;

import co.sa.inte.IFaceGreet;
import co.sa.inte.IFaceLog;
import co.sa.inte.IFacePow;
import co.sa.inte.IFaceRoot;
import co.sa.inte.IFaceTest;
import co.sa.inte.IFaceTestA;
import co.sa.inte.MyCls;
import co.sa.inte.MyClsA;
import co.sa.inte.TabPrn;

public class MnClsA {
	public static void main(String[] args) {
		//Method reference
		IFaceGreet mygreet=	MnClsA::iGreet;//static
		mygreet.greet();
		IFaceRoot rt=MyCls::aMeth;//static with param
		rt.myRootMeth(21);
		IFaceLog lg=MnClsA::retLog;
		System.out.println(lg.prnLogNum(21));
		MnClsA a=new MnClsA();
		IFacePow aa=a::retPow;//non static with param 
		System.out.println(aa.retPow3(2));
		MyCls c=new MyCls();
		IFacePow cc=c::retPow;//non static
		System.out.println(cc.retPow3(2));
		System.out.println("*".repeat(50));
		IFaceTest tt=MyClsA::new;//constructor
		tt.methR();
		IFaceTestA tta=TabPrn::new;//overloaded constructor
		tta.calTabPrn(13);
	}

	public double retPow(int a) {
		return Math.pow(a, 3);
	}
	
	public static void iGreet() {
		System.out.println("Welcome to ref meth");
	}
	
	public static double retLog(int a) {
		return Math.log10(a);
	}
}
