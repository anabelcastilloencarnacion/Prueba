public class main {

    public static void main(String[] args) {

        // Crear objetos
        tv tv1 = new tv();
        tv tv2 = new tv();
        tv tv3 = new tv();

        // Asignar valores a tv1
        tv1.marca = "TCL";
        tv1.pulgada = 65;
        tv1.encendido = false;
        tv1.volumen = 34;

        // Asignar valores a tv2
        tv2.marca = "Samsung";
        tv2.pulgada = 75;
        tv2.encendido = false;
        tv2.volumen = 60;

        // Asignar valores a tv3
        tv3.marca = "LG";
        tv3.pulgada = 55;
        tv3.encendido = false;
        tv3.volumen = 78;

        // Invocar métodos de tv1
        System.out.println("=== TV 1 ===");
        System.out.println("Marca: " + tv1.marca);
        System.out.println("Pulgadas: " + tv1.pulgada);
        System.out.println("Volumen: " + tv1.volumen);
        tv1.encender();
        tv1.subirVolumen();
        tv1.bajarVolumen();
        tv1.apagar();

        System.out.println();

        // Invocar métodos de tv2
        System.out.println("=== TV 2 ===");
        System.out.println("Marca: " + tv2.marca);
        System.out.println("Pulgadas: " + tv2.pulgada);
        System.out.println("Volumen: " + tv2.volumen);
        tv2.encender();
        tv2.subirVolumen();
        tv2.bajarVolumen();
        tv2.apagar();

        System.out.println();

        // Invocar métodos de tv3
        System.out.println("=== TV 3 ===");
        System.out.println("Marca: " + tv3.marca);
        System.out.println("Pulgadas: " + tv3.pulgada);
        System.out.println("Volumen: " + tv3.volumen);
        tv3.encender();
        tv3.subirVolumen();
        tv3.bajarVolumen();
        tv3.apagar();
    }
}