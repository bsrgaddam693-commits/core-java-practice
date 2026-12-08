package com.oops.inheritance;


		class Sports2 {

		    void sportsInfo() {
		        System.out.println("Playing Sports");
		    }
		}

		class Cricket2 extends Sports2 {

		    void cricketInfo() {
		        System.out.println("Playing Cricket");
		    }
		}

		class Football2 extends Sports2 {

		    void footballInfo() {
		        System.out.println("Playing Football");
		    }
		}

		class IPL2 extends Cricket2 {

		    void iplInfo() {
		        System.out.println("Playing IPL");
		    }
		}

		class FIFA2 extends Football2 {

		    void fifaInfo() {
		        System.out.println("Playing FIFA");
		    }
		}

		public class HybridInheritance {

		    public static void main(String[] args) {

		        IPL2 i = new IPL2();

		        i.sportsInfo();
		        i.cricketInfo();
		        i.iplInfo();

		        FIFA2 f = new FIFA2();

		        f.sportsInfo();
		        f.footballInfo();
		        f.fifaInfo();
		    }
		

	}

