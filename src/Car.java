 class Car {
void engine() {
	System.out.println("Start Engine");
}
}
 class BatteryCar extends Car{
	void motor() {
		System.out.println("Start motor");
	}
}
class SportsCar extends BatteryCar{
	void engine() {
		System.out.println("Stop engine");
	}
//	void motor(){
//		System.out.println("Stop motor");
	}


