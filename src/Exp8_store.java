
public class Exp8_store {

	public static void main(String[] args) {

		Exp8_food plane = new Exp8_food();
		
		plane.name = "ハンバーガー";
		plane.value = 190;
		plane.calorie = 259;
		
		
		
		Exp8_food tsukimi = new Exp8_food();
		
		tsukimi.name = "月見バーガー";
		tsukimi.value = 440;
		tsukimi.calorie = 401;
		
		
		System.out.println("品名 : "+plane.name+" 値段 : "+plane.value+"円 カロリー : "+plane.calorie+"cal");
		System.out.println("品名 : "+tsukimi.name+" 値段 : "+tsukimi.value+"円 カロリー : "+tsukimi.calorie+"cal");
		
		
		Exp8_food look = new Exp8_food();
		System.out.println("品名 : "+look.name+" 値段 : "+look.value+"円 カロリー : "+look.calorie+"cal");
		
	}

}
