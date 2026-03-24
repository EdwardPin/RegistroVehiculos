package registroDeVehiculosEnUnParqueadero;

public class Vehiculo {
	
	private String placa;
	private String marca;
	private String color;
	
	Vehiculo (String placa , String marca , String color){
		this.placa=placa;
		this.marca=marca;
		this.placa=placa;
	}
	
	public String getPlaca () {
		return placa;
	}
	
	public  void setPlaca (String placa) {
		this.placa=placa;
	}
	public String getMarca () {
		return marca;
	}
	public  void setMarca (String marca) {
		this.marca=marca;
	}
	public String getColor () {
		return color;
	}
	
	public  void setColor (String color) {
		this.color=color;
	}
	
	public void mostrarInfo() {
		System.out.println("La placa es :"+getPlaca());
		System.out.println("La marca es :"+getMarca());
		System.out.println("El color es :"+getColor());
	}
}