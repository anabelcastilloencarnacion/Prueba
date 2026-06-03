public class tv { 
String marca; 
int pulgada; 
int volumen; 
boolean encendido;

public void encender() { 
System.out.println("TV encendida"); 
} 
public void apagar() { 
System.out.println("TV apagada"); 
} 
public void subirVolumen() { 
volumen++; 
System.out.println("Volumen: " + volumen); 
} 
public void bajarVolumen() { 
volumen--; 
System.out.println("Volumen: " + volumen); 
} 
}