package uo.cpm.modulo.util;

import java.io.*;
import java.util.*;

import uo.cpm.modulo.model.alojamiento.Alojamiento;
import uo.cpm.modulo.model.alojamiento.TipoAlojamiento;
import uo.cpm.modulo.model.parqueTematico.ParqueTematico;
import uo.cpm.modulo.model.reserva.Reserva;

public abstract class FileUtil {

	public static void loadFileAlojamientos(String nombreFicheroEntrada, List<Alojamiento> listaAlojamientos) {

		String linea;
		String[] datosAlojamiento = null;

		try {
			BufferedReader fichero = new BufferedReader(new FileReader(nombreFicheroEntrada));
			while (fichero.ready()) {
				linea = fichero.readLine();
				datosAlojamiento = linea.split("@");
				listaAlojamientos.add(new Alojamiento(datosAlojamiento[0],								// Código
													 	TipoAlojamiento.valueOf(datosAlojamiento[1]),	// Tipo
														Integer.parseInt(datosAlojamiento[2]),			// Categoría
														datosAlojamiento[3],							// Denominación
														datosAlojamiento[4],							// Código Parque
														Float.parseFloat(datosAlojamiento[5])));		// Precio
			}
			fichero.close();
		} catch (FileNotFoundException fnfe) {
			System.out.println("El archivo no se ha encontrado.");
		} catch (IOException ioe) {
			new RuntimeException("Error de entrada/salida.");
		}
	}
	
	public static void loadFileParquesTematicos(String nombreFicheroEntrada, List<ParqueTematico> listaParquesTematicos) {

		String linea;
		String[] datosParqueTematico = null;

		try {
			BufferedReader fichero = new BufferedReader(new FileReader(nombreFicheroEntrada));
			while (fichero.ready()) {
				linea = fichero.readLine();
				datosParqueTematico = linea.split("@");
				listaParquesTematicos.add(new ParqueTematico(datosParqueTematico[0],							// Código Parque
																datosParqueTematico[1],							// Denominacion
																datosParqueTematico[2],							// Pais
																datosParqueTematico[3],							// Localidad
																datosParqueTematico[4],							// Descripción
																Float.parseFloat(datosParqueTematico[5]),		// Precio Adulto
																Float.parseFloat(datosParqueTematico[6])));		// Precio Niño
			}
			fichero.close();
		} catch (FileNotFoundException fnfe) {
			System.out.println("El archivo no se ha encontrado.");
		} catch (IOException ioe) {
			new RuntimeException("Error de entrada/salida.");
		}
	}
	
	public static void saveToFile(Reserva reserva) { 
		try {
			BufferedWriter fichero = new BufferedWriter(new FileWriter("files/" + reserva.generarNombreReserva() + ".dat"));
			fichero.write(reserva.toString());
			fichero.close();
		}

		catch (FileNotFoundException fnfe) {
			System.out.println("El archivo no se ha podido guardar");
		} catch (IOException ioe) {
			new RuntimeException("Error de entrada/salida");
		}
	}
}
