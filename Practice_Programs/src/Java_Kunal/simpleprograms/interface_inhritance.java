package Java_Kunal.simpleprograms;

interface Drawable{  



void draw();  //abstract method



}  



//Implementation: by second user  



class Rectangle implements Drawable{  

//interface supports multiple inheritance
	//but multiple does not
	

public void draw(){System.out.println("drawing rectangle");}  



}  



class Circle implements Drawable{  



public void draw(){System.out.println("drawing circle");}  



}  



//Using interface: by third user  



class interface2{  



public static void main(String args[]){  



Drawable d=new Circle();//In real scenario, object is provided by method e.g. getDrawable()  



d.draw();  



}}   

