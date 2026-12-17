package fichero;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class fichero {
//attrib .classpath
//attrib +r fichero
/*
 * Programa que coja el fichero a numere las letras 
 */
//-----------------------------------------------
	public static void main(String[] args) {
		//escribeFichero();
		//leerFichero();
		//verDir();
		//leerInfo();
		//creaRenombra();
		//escribePrint();
		numeraLineas();
	}
	//
	
	public static void numeraLineas() {
		File fichero = new File("a.txt");
		File fichero2 = new File("auxiliar.txt");
		try {
			String linea, numerado;
			int contador = 1;
			FileReader gafas = new FileReader(fichero);
			BufferedReader bfGafas = new BufferedReader(gafas);
			FileWriter lapiz = new FileWriter(fichero2);
			while((linea = bfGafas.readLine())!= null) {
				numerado = contador +". "+linea+"\n";
				contador++;
				lapiz.write(numerado);
			}
			gafas.close();
			lapiz.close();
			fichero.delete();
			fichero2.renameTo(fichero);
			
			
		}catch (Exception e) {
			System.out.println(e);
		}
	}
	
	//------------------------------------------
	public static void leerFichero() {
		File fichero = new File("a.txt");
		try {
			FileReader gafa = new FileReader(fichero);
			BufferedReader bfGafas = new BufferedReader(gafa);
			String linea ;
			while((linea = bfGafas.readLine())!= null) {
				System.out.println(linea);
			}
			bfGafas.close();
			gafa.close();
			
		}catch (IOException e) {
			System.out.println(e);	}
		/*
		try {
			FileReader fic = new FileReader(fichero); // crear el flujo de entrada
			int i;
			while ((i = fic.read()) != -1) // se va leyendo un carácter
			System.out.println((char) i);
			fic.close(); // cerrar fichero
			
		}catch (IOException e) {
			System.out.println(e);
		}
		
		*/
	}
	//------------------------------------------
	public static void escribeFichero() {
		
		File fichero = new File("a.txt");
		try {
			FileWriter lapiz = new FileWriter(fichero, true);
			lapiz.write("HOLA mundo");
			lapiz.append('*');
			lapiz.close();
		}catch (IOException e) {
			System.out.println(e);
		}
		/*
		try {
			File fichero = new File("a.txt");
			FileWriter fic = new FileWriter(fichero); // crear el flujo de salida
			String cadena = "Esto es una prueba de FileWriter";
			char[] cad = cadena.toCharArray(); //convierte un String a un array de caracteres.
			for (int i=0; i<cad.length; i++)
			fic.write(cad[i]); //se va escribiendo un carácter
			fic.append('*'); //añadimos al final un *
			fic.close(); // cerramos el fichero
		}catch (IOException e) {
			System.out.println(e);
		}*/
	}
	//------------------------------------------
	public static void verDir() {
		System.out.println("Ficheros en el directorio actual:");
		File f = new File(".");
		String[] archivos = f.list();
		for (int i= 0; i < archivos.length; i++) {
			System.out.println(archivos[i]);

		}
	}
	//------------------------------------------
	public static void leerInfo() {
		System.out.println("Información sobre el fichero:");
		File f = new File("a.txt");
		if (f.exists()){

		System.out.println("Nombre del fichero: "+f.getName());
		System.out.println("Ruta : "+f.getPath());
		System.out.println("Se puede escribir : "+f.canWrite());
		System.out.println("Tamaño : "+f.length());
		System.out.println("Es un directorio : "+f.isDirectory());
		System.out.println("Es un fichero : "+f.isFile());
		System.out.println("Esta oculto: "+f.isHidden());
		}
	}
	//------------------------------------------
	public static void creaRenombra() {
		File d = new File("NUEVODIR");
		d.mkdir();
		File f1 = new File(d, "Fichero1.txt");
		File f2 = new File(d, "Fichero2.txt");
		try{
		if (f1.createNewFile()) System.out.println("Fichero1 creado correctamente");
		else System.out.println("No se puede crear Fichero1.txt");
		if (f2.createNewFile()) System.out.println("Fichero2 creado correctamente");
		else System.out.println("No se puede crear Fichero2.txt");
		}catch (IOException ioe) {ioe.printStackTrace();}
		f1.renameTo(new File(d, "Fichero1Nuevo.txt"));
		
	}
	//------------------------------------------
	public static void escribePrint() {
		try {
			PrintWriter fichero = new PrintWriter(new FileWriter("a.txt"));
			for(int i=1; i < 11; i++)
				fichero.println("Fila número: "+i);
			fichero.close();
		}catch (Exception e) {
			System.err.println(e);
		}
	}
	//------------------------------------------
}
