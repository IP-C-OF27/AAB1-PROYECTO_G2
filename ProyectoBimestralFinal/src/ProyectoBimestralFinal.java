import java.util.Scanner;
public class ProyectoBimestralFinal {
    public static void main(String[] args) {
        //DECLARACION DE VARIABLES
        Scanner tcl = new Scanner(System.in);
        int dia, momento, condicionComida, tipo, totalComidasOmi = 0, 
                frutas = 0, cereales = 0, carnes = 0, otros = 0, totalDesayunos 
                = 0, totalAlmuerzos = 0, totalCenas = 0, diasCompletos = 0;
        double promedio, porcentaje, totalComidasReali = 0;
        String nombreMomento = null, nombreDia = null;
        //INICIO PROCESO
        for (int contDias = 1; contDias <= 7; contDias++) { //Inicio ciclo para cada dia
            dia = contDias;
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
            //Inicio ciclo para momentos del dia
            for (int contMomento = 1; contMomento <= 3; contMomento++) {
                momento = contMomento;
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
                System.out.print("- Completaste tu " + nombreMomento + "? (1= "
                        + "Si, 2= No): ");
                condicionComida = tcl.nextInt();
                System.out.println(" ");
                while (condicionComida != 1 && condicionComida != 2){
                    System.out.print("Asegurese de ingresar una de las opciones "
                            + "(1= Si, 2= No):");
                    condicionComida = tcl.nextInt();
                    System.out.println(" ");
                }
                if (condicionComida == 1){
                    totalComidasReali+=1;
                    realizadasDia+=1;
                    System.out.println("Que tipo de comida predomino?");
                    System.out.println("  1. Frutas y vegetales");
                    System.out.println("  2. Cereales y tuberculos");
                    System.out.println("  3. Carne, huevos y legumbres");
                    System.out.println("  4. Otros");
                    System.out.print("Ingrese el numero de su respuesta: ");
                    tipo = tcl.nextInt();
                    while (tipo<1 || tipo>4){
                        System.out.print("Asegurese de ingresar una de las "
                                + "opciones (1, 2 ,3 o 4): ");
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
                    System.out.println(" ");
                }
                else {
                    totalComidasOmi +=1;
                    omitidasDia += 1;
                }
                if (momento == 1 && condicionComida == 1)
                    totalDesayunos += 1;
                if (momento == 2 && condicionComida == 1)
                    totalAlmuerzos += 1;
                if (momento == 3 && condicionComida == 1)
                    totalCenas += 1;
            }//Fin ciclo de tres momentos
            System.out.println("- RESUMEN DIARIO -");
            System.out.println(" Comidas realizadas: " + realizadasDia);
            System.out.println(" Comidas omitidas: " + omitidasDia);
            System.out.println("  ");
            if (realizadasDia == 3)
                diasCompletos += 1;
        }//Fin ciclo para cada dia
        promedio = totalComidasReali / 7;
        porcentaje = (totalComidasReali * 100) / 21;//FIN PROCESO
        //SALIDAS
        System.out.printf("---- RESUMEN SEMANAL ----\nComidas realizadas en "
                + "la semana: %.0f\n"
                + "Cantidad de desayunos: %d\nCantidad de almuerzos: "
                + "%d\nCantidad de cenas: %d\n"
                + "Comidas omitidas en la semana: %d\nFrutas y verduras "
                + "consumidas: %d\nCereales y tuberculos consumidos: %d\n"
                + "Carnes, huevos y legumbres consumidos: %d\nOtros consumidos: "
                + "%d\nPromedio de comidas diarias: %.2f\n"
                + "Porcentaje de comidas en la semana: %.2f\nDias que "
                + "completaste las tres comidas: %d\n",
                totalComidasReali, totalDesayunos, totalAlmuerzos, totalCenas, 
                totalComidasOmi, frutas, cereales, carnes, otros,
                promedio, porcentaje, diasCompletos);
    }
}
/***
EVIDENCIA DEL RUN
* run-single:
---- DIA LUNES ----
- Completaste tu desayuno? (1= Si, 2= No): 1
 
Que tipo de comida predomino?
  1. Frutas y vegetales
  2. Cereales y tuberculos
  3. Carne, huevos y legumbres
  4. Otros
Ingrese el numero de su respuesta: 1
Se ha registrado tu desayuno
 
- Completaste tu almuerzo? (1= Si, 2= No): 1
 
Que tipo de comida predomino?
  1. Frutas y vegetales
  2. Cereales y tuberculos
  3. Carne, huevos y legumbres
  4. Otros
Ingrese el numero de su respuesta: 3
Se ha registrado tu almuerzo
 
- Completaste tu cena? (1= Si, 2= No): 2
 
-RESUMEN DIARIO-
 Comidas realizadas: 2
 Comidas omitidas: 1
  
---- DIA MARTES ----
- Completaste tu desayuno? (1= Si, 2= No): 1
 
Que tipo de comida predomino?
  1. Frutas y vegetales
  2. Cereales y tuberculos
  3. Carne, huevos y legumbres
  4. Otros
Ingrese el numero de su respuesta: 3
Se ha registrado tu desayuno
 
- Completaste tu almuerzo? (1= Si, 2= No): 1
 
Que tipo de comida predomino?
  1. Frutas y vegetales
  2. Cereales y tuberculos
  3. Carne, huevos y legumbres
  4. Otros
Ingrese el numero de su respuesta: 3
Se ha registrado tu almuerzo
 
- Completaste tu cena? (1= Si, 2= No): 2
 
-RESUMEN DIARIO-
 Comidas realizadas: 2
 Comidas omitidas: 1
  
---- DIA MIERCOLES ----
- Completaste tu desayuno? (1= Si, 2= No): 1
 
Que tipo de comida predomino?
  1. Frutas y vegetales
  2. Cereales y tuberculos
  3. Carne, huevos y legumbres
  4. Otros
Ingrese el numero de su respuesta: 2
Se ha registrado tu desayuno
 
- Completaste tu almuerzo? (1= Si, 2= No): 1
 
Que tipo de comida predomino?
  1. Frutas y vegetales
  2. Cereales y tuberculos
  3. Carne, huevos y legumbres
  4. Otros
Ingrese el numero de su respuesta: 3
Se ha registrado tu almuerzo
 
- Completaste tu cena? (1= Si, 2= No): 2
 
-RESUMEN DIARIO-
 Comidas realizadas: 2
 Comidas omitidas: 1
  
---- DIA JUEVES ----
- Completaste tu desayuno? (1= Si, 2= No): 1
 
Que tipo de comida predomino?
  1. Frutas y vegetales
  2. Cereales y tuberculos
  3. Carne, huevos y legumbres
  4. Otros
Ingrese el numero de su respuesta: 3
Se ha registrado tu desayuno
 
- Completaste tu almuerzo? (1= Si, 2= No): 2
 
- Completaste tu cena? (1= Si, 2= No): 2
 
-RESUMEN DIARIO-
 Comidas realizadas: 1
 Comidas omitidas: 2
  
---- DIA VIERNES ----
- Completaste tu desayuno? (1= Si, 2= No): 1
 
Que tipo de comida predomino?
  1. Frutas y vegetales
  2. Cereales y tuberculos
  3. Carne, huevos y legumbres
  4. Otros
Ingrese el numero de su respuesta: 1
Se ha registrado tu desayuno
 
- Completaste tu almuerzo? (1= Si, 2= No): 1
 
Que tipo de comida predomino?
  1. Frutas y vegetales
  2. Cereales y tuberculos
  3. Carne, huevos y legumbres
  4. Otros
Ingrese el numero de su respuesta: 4
Se ha registrado tu almuerzo
 
- Completaste tu cena? (1= Si, 2= No): 1
 
Que tipo de comida predomino?
  1. Frutas y vegetales
  2. Cereales y tuberculos
  3. Carne, huevos y legumbres
  4. Otros
Ingrese el numero de su respuesta: 2
Se ha registrado tu cena
 
-RESUMEN DIARIO-
 Comidas realizadas: 3
 Comidas omitidas: 0
  
---- DIA SABADO ----
- Completaste tu desayuno? (1= Si, 2= No): 2
 
- Completaste tu almuerzo? (1= Si, 2= No): 1
 
Que tipo de comida predomino?
  1. Frutas y vegetales
  2. Cereales y tuberculos
  3. Carne, huevos y legumbres
  4. Otros
Ingrese el numero de su respuesta: 3
Se ha registrado tu almuerzo
 
- Completaste tu cena? (1= Si, 2= No): 2
 
-RESUMEN DIARIO-
 Comidas realizadas: 1
 Comidas omitidas: 2
  
---- DIA DOMINGO ----
- Completaste tu desayuno? (1= Si, 2= No): 1
 
Que tipo de comida predomino?
  1. Frutas y vegetales
  2. Cereales y tuberculos
  3. Carne, huevos y legumbres
  4. Otros
Ingrese el numero de su respuesta: 1
Se ha registrado tu desayuno
 
- Completaste tu almuerzo? (1= Si, 2= No): 2
 
- Completaste tu cena? (1= Si, 2= No): 1
 
Que tipo de comida predomino?
  1. Frutas y vegetales
  2. Cereales y tuberculos
  3. Carne, huevos y legumbres
  4. Otros
Ingrese el numero de su respuesta: 4
Se ha registrado tu cena
 
-RESUMEN DIARIO-
 Comidas realizadas: 2
 Comidas omitidas: 1
  
---- RESUMEN SEMANAL ----
Comidas realizadas en la semana: 13
Cantidad de desayunos: 6
Cantidad de almuerzos: 5
Cantidad de cenas: 2
Comidas omitidas en la semana: 8
Frutas y verduras consumidas: 3
Cereales y tuberculos consumidos: 2
Carnes, huevos y legumbres consumidos: 6
Otros consumidos: 2
Promedio de comidas diarias: 1.86
Porcentaje de comidas en la semana: 61.90
Dias que completaste las tres comidas: 1
BUILD SUCCESSFUL (total time: 2 minutes 51 seconds)
*/