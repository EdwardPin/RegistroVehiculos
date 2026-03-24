package registroDeVehiculosEnUnParqueadero;

public class Tiquete {
	
	private Vehiculo vehiculo ;
	private String horaEntrada;
	private String horaSalida;
	private double tarifaHora;
	
	Tiquete (Vehiculo vehiculo , String horaEntrada , String horaSalida, double tarifaHora){
		
		this.vehiculo=vehiculo;
		this.horaEntrada=horaEntrada;
		this.horaSalida=horaSalida;
		this.tarifaHora=tarifaHora;
		
		
	}
	
	public String getHoraEntrada() {
		return horaEntrada;
	}
	public String getHoraSalida() {
		return horaSalida;
	}
	
	public double calcularValor() {
		String [] entrada = horaEntrada.split(":");
		String [] salida = horaSalida.split(":");
		
		int horaEn = Integer.parseInt(entrada[0]);
		int minEn = Integer.parseInt(entrada[1]);
		int horaSal = Integer.parseInt(salida[0]);
		int minSal = Integer.parseInt(salida[1]);
		
		int totalEntrada= horaEn*60+minEn;
		int totalSalida= horaSal*60+minSal;
		
		int diferenciaMin = totalSalida - totalEntrada;
		
		double horas = Math.ceil(diferenciaMin/60.0);
		
		return horas*tarifaHora;
	}
}