package registroDeVehiculosEnUnParqueadero;

public class Carro extends Vehiculo {
	private int numeroPuertas;
	public Carro(String placa, String marca, String color, int numeroPuertas) {
		super(placa, marca, color);
		this.numeroPuertas=numeroPuertas;
	}
	public int getNumeroPuertas() {
		return numeroPuertas;
	}

	@Override
	public void mostrarInfo() {
		super.mostrarInfo();{
			System.out.println("El numero de puertas es :"+getNumeroPuertas());
		}
		
	}
}	