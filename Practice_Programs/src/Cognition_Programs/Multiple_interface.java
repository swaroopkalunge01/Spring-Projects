package Cognition_Programs;
interface Character
{
	void attack();
}
interface Weapon
{
	void use();
}
class Warrior implements Character,Weapon
{
	@Override
	public void use() {
		System.out.println("Warrior use with a sword");
	}
	@Override
	public void attack() {
		System.out.println("Warrior attack with a sword");
	}
}
class Mage implements Character,Weapon
{
public void use() {
		System.out.println("Warrior use with a sword");
	}
	@Override
	public void attack() {
		System.out.println("Warrior attck with a sword");
	}
}
public class Multiple_interface {
	public static void main(String[] args) {
		Warrior war=new Warrior();
		Mage mg=new Mage();
		war.attack();
		war.use();
		mg.attack();
		mg.use();
	}
}