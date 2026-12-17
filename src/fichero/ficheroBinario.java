package fichero;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;

public class ficheroBinario {


	
	public static  void ficheroBinario() {
		File fichero = new File("FichBytes.dat");
		try {
			FileOutputStream fileout= new FileOutputStream(fichero); //crea flujo de salida hacia el fichero
			FileInputStream filein= new FileInputStream(fichero); //crea flujo de entrada
			int j;
			byte i;
			for(i = 1; i < 100; i++) {
				fileout.write(i); //escribe datos en el flujo de salida
			}
			
			fileout.close(); // cerrar stream de salida
			//visualizar los datos del fichero
			while((j=filein.read()) != -1) {
				System.out.println(j);//lee dato del flujo de entrada
			}	
			filein.close(); //cerrar stream de entrada
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
	
	}
}
