package sample;

public class Sample {
	public static void main (String [] args) {
		System.out.println("Ejercicio de clonación completado");
		//-------------------
		//Semana tres: 
		System.out.println("Estado de supervivencia de mi semana");
		for(int dia=1 ; dia<=7 ; dia++)
			System.out.println("Día " + dia + ": sigo vivo");
		System.out.println("He sobrevivido a la semana!");
		//-----------
		double ahorro = 20;
		for (int semana = 1; semana <= 5; semana++) {
			ahorro = ahorro + 10;
			System.out.println("Semana " + semana + ": " + ahorro + " euros");
		}
		if (ahorro >= 50) {
			System.out.println("Ya puedo comprarme algo :)");
		}
		
		//------------
		String[] asignaturas = {"ALED", "SBIO", "RCOM", "Fisio", "MNUB"};
		int[] horas = {3, 5, 2, 4};
		int totalHoras = 0;
		int maxHoras = 0;
		String asignaturaMax = "";
		for (int i = 0; i < horas.length; i++) {
			totalHoras = totalHoras + horas[i];
			if (horas[i] > maxHoras) {
				maxHoras = horas[i];
				asignaturaMax = asignaturas[i];
			}
		}

		System.out.println("Esta semana he estudiado " + totalHoras + " horas");
		System.out.println("La asignatura a la que mas tiempo he dedicado es "
				+ asignaturaMax + " con " + maxHoras + " horas");
		
		System.out.println("Esta semana no he podido hacer mucho pero viva ALED");
		
		System.out.println(metodos.calculaPi(0.01));
		System.out.println(metodos.calcularFactorial(5));
		 
		int[] rick = {8, 9, 7, 10};

		System.out.println("Puntuacion de supervivencia de Rick en las primeras 4 temporadas de TWD: "+ metodos.puntuacionSupervivencia(rick) + " sobre "+ rick.length*10);
		
		//-----------------
		int[] suministros = {4, 7, 2, 6, 3};

		System.out.println("Suministros encontrados: " + metodos.totalSuministros(suministros));
		
		//--------------------
		System.out.println("Commit de la semana 12 completado");
		System.out.println("Commit de la semana 13 completado");
		//--------------------
		boolean reserva1 = metodos.verPeliculaDoomsday(3, 5, 20.30);

		System.out.println("Reserva fila 3, asiento 5: " + reserva1);
		
	}
}
