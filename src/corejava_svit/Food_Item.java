package corejava_svit;

public class Food_Item {
	String name;
	double price;
	String category;
	
	//behaviour
	
	void displayDetails()

	{
		System.out.println("Food Name "+name);
		System.out.println("Food price "+price);
		System.out.println("Food category "+category);
		System.out.println("................");
	}
	public static void main(String[] args) {
		Food_Item obj=new Food_Item();
		obj.name="burger";
		obj.price=50.6;
		obj.category="Fast food";
		
		Food_Item obj1=new Food_Item();
		obj1.name="panner pizza";
		obj1.price=239.7;
		obj1.category="itlian";
		
		obj.displayDetails();
		obj1.displayDetails();		
	}

}
