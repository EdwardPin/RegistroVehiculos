package registroDeVehiculosEnUnParqueadero;

public class Moto extends Vehiculo {
	private Boolean tieneCajuela;
	public Moto(String placa, String marca, String color, Boolean tieneCajuela) {
		super(placa, marca, color);
		this.tieneCajuela=tieneCajuela;
	}
	
	public Boolean getTieneCajuela() {
		return tieneCajuela;
	}
	
	@Override
	public void mostrarInfo() {
		super.mostrarInfo();{
			System.out.println("¿tiene cajuela? :"+getTieneCajuela());
		}
		
	}
}