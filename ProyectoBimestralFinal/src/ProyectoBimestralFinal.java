import java.util.Scanner;
public class ProyectoBimestralFinal {
    public static void main(String[] args) {
        //DECLARACION DE VARIABLES
        Scanner tcl = new Scanner(System.in);
        int dia, momento, condicionComida, tipo, totalComidasOmi = 0; 
        int frutas = 0, cereales = 0, carnes = 0, otros = 0, totalDesayunos = 0,
                totalAlmuerzos = 0, totalCenas = 0, comidasDia = 0, 
                diasCompletos = 0;
        double promedio, porcentaje, totalComidasReali = 0;
        String nombreMomento = null, nombreDia = null;
        //INICIO PROCESO
        for (int i = 1; i <= 7; i++) { //INICIO CICLO PARA CADA DIA
            dia = i;
            switch (dia) {
                case 1:
                    nombreDia = "LUNES";
                    break;
                case 2:
                    nombreDia = "MARTES";
                    break;
                case 3:
                    nombreDia = "MIERCOLES";
                    break;
                case 4:
                    nombreDia = "JUEVES";
                    break;
                case 5:
                    nombreDia = "VIERNES";
                    break;
                case 6:
                    nombreDia = "SABADO";
                    break;
                case 7:
                    nombreDia = "DOMINGO";
                    break;
            }
            System.out.println("---- DIA " + nombreDia + " ----");
            int realizadasDia = 0;
            int omitidasDia = 0;
            for (int j = 1; j <= 3; j++) {//INICIO CICLO PARA MOMENTO DEL DIA
                momento = j;
                switch (momento) {
                    case 1:
                        nombreMomento = "desayuno";
                        break;
                    case 2:
                        nombreMomento = "almuerzo";
                        break;
                    case 3:
                        nombreMomento = "cena";
                        break;
                }
                System.out.print("Completaste tu " + nombreMomento + "? (1= "
                        + "Si, 2= No): ");
                condicionComida = tcl.nextInt();
                while (condicionComida != 1 && condicionComida != 2){
                    System.out.print("Ingrese una de las opciones (1= Si, 2"
                            + "= No):");
                    condicionComida = tcl.nextInt();
                }
                if (condicionComida == 1){
                    totalComidasReali +=1;
                    comidasDia +=1;
                    System.out.println("Que tipo de comida predomino?");
                    System.out.println("  1. Frutas y vegetales");
                    System.out.println("  2. Cereales y tuberculos");
                    System.out.println("  3. Carne, huevos y legumbres");
                    System.out.println("  4. Otros");
                    System.out.print("Ingrese el numero de su respuesta: ");
                    tipo = tcl.nextInt();
                    while (tipo<1 || tipo>4){
                        System.out.print("Ingrese una de las opciones (1, 2 ,"
                                + "3 o 4):");
                        tipo = tcl.nextInt();
                    }
                    switch (tipo) {
                        case 1:
                            frutas += 1;
                            break;
                        case 2:
                            cereales += 1;
                            break;
                        case 3:
                            carnes += 1;
                            break;
                        case 4:
                            otros += 1;
                            break;
                    }
                    System.out.println("Se ha registrado tu " + nombreMomento);
                }
                else {
                    totalComidasOmi += 1;
                    omitidasDia += 1;
                }
                if (momento == 1 && condicionComida == 1)
                    totalDesayunos += 1;
                if (momento == 2 && condicionComida == 1)
                    totalAlmuerzos += 1;
                if (momento == 3 && condicionComida == 1)
                    totalCenas += 1;
            }
            System.out.println("-RESUMEN DIARIO-");
            System.out.println(" Comidas realizadas: " + realizadasDia);
            System.out.println(" Comidas omitidas: " + omitidasDia);
            System.out.println("  ");
            if (realizadasDia == 3)
                diasCompletos += 1;
        }
        promedio = totalComidasReali / 7;
        porcentaje = (totalComidasReali * 100) / 21;
        System.out.println("---- RESUMEN SEMANAL ----");
        System.out.println("Comidas realizadas en la semana: " + totalComidasReali);
        System.out.println("Cantidad de desayunos: " + totalDesayunos);
        System.out.println("Cantidad de almuerzos: " + totalAlmuerzos);
        System.out.println("Cantidad de cenas: " + totalCenas);
        System.out.println("Comidas omitidas: " + totalComidasOmi);
        System.out.println("Frutas y verduras consumidas: " + frutas);
        System.out.println("Cereales y tuberculos: " + cereales);
        System.out.println("Carnes, huevos y legumbres: " + carnes);
        System.out.println("Otros consumidos: " + otros);
        System.out.println("Promedio de comidas diarias: " + promedio);
        System.out.println("Porcentaje de comidas en la semana: " + porcentaje);
        System.out.println("Dias que completaste las tres comidas: " + diasCompletos);
    }           
}
    

