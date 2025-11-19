package lab.com;

import java.util.Scanner;

public class CarClassDesign {
	   public static void main(String[] args){
		   FourWheeler c=new FourWheeler();
	        Scanner sc=new Scanner(System.in);
	        System.out.println("Enter brand of car: ");
	        c.setBrand(sc.nextLine());
	        System.out.println("Enter model of car: ");
	        c.setModel(sc.nextLine());
	        System.out.println("Enter price of car: ");
	        c.setPrice(Double.parseDouble(sc.nextLine()));
	        c.showCarInfo();
	        sc.close();
	    }
	}

	class FourWheeler{
	    private String brand;
	    private String model;
	    private double price;

	    public FourWheeler(){
	        this.brand="Unknown brand";
	        this.model="Unknown model";
	        this.price=0.0;
	    }
	     
	    public FourWheeler(String brand, String model, double price) {
			this.brand = brand;
			this.model = model;
			this.price = price;
		}


		public void setBrand(String brand){
	        if(brand.isEmpty()){
	            System.out.println("Invalid Brand!");
	            System.exit(0);
	        }
	        else
	        this.brand=brand;
	    }
	    public String getBrand(){
	        return brand;
	    }

	    public void setModel(String model){
	        if(model.isEmpty()){
	            System.out.println("Invalid model!");
	            System.exit(0);
	        }
	        else
	        this.model=model;
	    }
	    public String getModel(){
	        return model;
	    }

	    public void setPrice(double price){
	        if(price<0){
	            System.out.println("Invalid Price!");
	            System.exit(0);
	        }
	        else
	        this.price=price;
	    }
	    public double getPrice(){
	        return price;
	    }

	    public void showCarInfo(){
	        System.out.println("Car Details:");
	        System.out.println("Brand : "+brand);
	        System.out.println("Model : "+model);
	        System.out.println("Price : "+price);
	    }

	}
