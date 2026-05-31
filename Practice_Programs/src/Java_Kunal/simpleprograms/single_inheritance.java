package Java_Kunal.simpleprograms;
class employee
{
float salary=4000;
}
class inheritancejava extends employee
{
int bonus=1000;

public static void main(String[] args) {

inheritancejava ob=new inheritancejava();

System.out.println("programmer salary is"+ob.salary);

System.out.println("bonus of programmer"+ob.bonus);
}
}