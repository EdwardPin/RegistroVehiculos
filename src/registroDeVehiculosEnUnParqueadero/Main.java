package registroDeVehiculosEnUnParqueadero;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner (System.in);
		System.out.println("Ingrese el tipo de vehiculo ( Carro / Moto ) :");
		String tipoVehiculo = sc.nextLine();	
		System.out.println("Ingrese la placa del vehiculo :");
		String placa = sc.nextLine();
		System.out.println("Ingrese la Marca del vehiculo :");
		String Marca = sc.nextLine();
		System.out.println("Ingrese el Color del vehiculo :");
		String color = sc.nextLine();
		
		if (tipoVehiculo.equalsIgnoreCase("Carro")) {
			System.out.println("Ingrese la cantidad de puertas del carro :");
			int puertas = sc.nextInt();
			sc.nextLine();
			Vehiculo carro1 = new Carro (placa,Marca,color,puertas);
			System.out.println("Ingrese la hora de entrada  del carro :");
			String horaEntrada = sc.nextLine();
			System.out.println("Ingrese la hora de salida  del carro :");
			String horaSalida = sc.nextLine();
			Tiquete t1 = new Tiquete (carro1,horaEntrada,horaSalida,2000);
			System.out.println("Total a pagar es al entrar a la hora "+ t1.getHoraEntrada()+ "  y retirar el carro a la hora  "+ t1.getHoraSalida()+"  es "+t1.calcularValor());

		}else if (tipoVehiculo.equalsIgnoreCase( "Moto")) {
			
			System.out.println("¿Tiene cajuela? ( true / faLse)");
			Boolean cajuela = sc.nextBoolean();
			sc.nextLine();
			Moto moto1 = new Moto(placa,Marca,  color , cajuela);
			System.out.println("Ingrese la hora de entrada  de la moto  :");
			String horaEn = sc.nextLine();
			System.out.println("Ingrese la hora de salida  de  la moto  :");
			String horaSal = sc.nextLine();
			Tiquete t2 = new Tiquete (moto1,horaEn,horaSal,1000);
			System.out.println("Total a pagar es al entrar a la hora "+ t2.getHoraEntrada()+ "  y retirar la moto a la hora  "+ t2.getHoraSalida()+"  es "+t2.calcularValor());

			
		}else {
			System.out.println("Opcion no valida");

		}
		
		Vehiculo v = new Carro ("ABC123","Toyota","Rojo",4);
		Tiquete t = new Tiquete (v,"10:30","12:10",2000);
		
		Vehiculo m = new Moto ("EFG456","MARCA","Negra",true);
		Tiquete t2= new Tiquete (m,"8:30","15:30",1000);
		
		System.out.println("Total a pagar es al entrar a la hora "+ t.getHoraEntrada()+ "  y retirar el vehiculo a la hora  "+ t.getHoraSalida()+"  es "+t.calcularValor());
		System.out.println("Total a pagar es al entrar a la hora "+ t2.getHoraEntrada()+ " y retirar el vehiculo a la hora  "+ t2.getHoraSalida()+"  es "+t2.calcularValor());
	

	}

}
