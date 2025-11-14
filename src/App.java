import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner ent=new Scanner(System.in);

        int[][]hospital=new int[3][6];

        System.out.println("Complete los datos del Hospital, solo puede usar: ");
        System.out.println("1) Para Disponible");
        System.out.println("0) Para NO Disponible");


        boolean salirwhile=false;
        for (int i = 0; i < hospital.length; i++) {
            for (int j = 0; j < hospital.length; j++) {
                System.out.println("Piso "+i+","+" Fila "+j);
                int disponible=ent.nextInt();
                    if (!(disponible>1||disponible<0)) {
                        hospital[i][j]=disponible;
                    }else{
                        System.out.println("Solo se puede ingresar 1 o 0.");
                    }
             }
        }
    

        for (int i = 0; i < hospital.length; i++) {
            for (int j = 0; j < hospital.length; j++) {
                System.out.print("Habitación: "+i+":"+j+"\t");
                System.out.println("["+hospital[i][j]+"]\t");
            }
            System.out.println();
        }

        System.out.println("X=Ocupada ; J= Disponible");
        System.out.println("Mapa de camas:-----------");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 6; j++) {
                
                if (hospital[i][j]==1) {
                    System.out.print("[J]\t");
                }
                if (hospital[i][j]==0) {
                    System.out.print("[X]\t");
                }
            }
            System.out.println();
        }

        int counter=0;
        
        for (int i = 0; i < hospital.length; i++) {
            for (int j = 0; j < hospital.length; j++) {
                if (hospital[i][j]==1) {
                    counter++;
                }    
            }
        }
        System.out.println("\nTotal de camas disponibles en el Hospital: "+counter);

        int counter2=0;

        System.out.println("Total de camas ocupadas en cada piso: ");

        for (int i = 0; i < 6; i++) {
            if (hospital[0][i]==0) {
                counter2++;
            }
        }
        System.out.println("El piso 3, hay: "+counter2+" habitaciones ocupadas.");

        
        int counter3=0;

        for (int i = 0; i < 6; i++) {
            if (hospital[1][i]==0) {
                counter3++;
            }
        }
        System.out.println("El piso 2, hay: "+counter3+" habitaciones ocupadas.");

        int counter4=0;

        for (int i = 0; i < 6; i++) {
            if (hospital[2][i]==0) {
                counter4++;
            }
        }
        System.out.println("El piso 1, hay: "+counter4+" habitaciones ocupadas.");
        
        
        int[] disponibl ={counter2,counter3,counter4};
        int mejor = 0;
        double mayor = disponibl[0];
       
            for (int i = 1; i < disponibl.length; i++) {
                if (disponibl[i] < mayor) {
                    mayor = disponibl[i];
                    mejor = i;
                }
            }
            
            if (disponibl[mejor]==disponibl[0]) {
                System.out.println("\nEl piso con mas disponibilidad es: 3");
            }
            if (disponibl[mejor]==disponibl[1]) {
                System.out.println("\nEl piso con mas disponibilidad es: 2");
            }
            if (disponibl[mejor]==disponibl[2]) {
                System.out.println("\nEl piso con mas disponibilidad es: 1");
            }
            int pisonue=0;
            System.out.println("=== BÚSQUEDA DE CAMA ===");
        while (!salirwhile) {
            System.out.println("Ingrese Piso: ");
            int pisoorg=ent.nextInt();
            if (pisoorg==3) {
                pisonue=1;
            }else if (pisoorg==1) {
                pisonue=3;
            }
        
        
            System.out.println("Ingrese habitacion: ");
            int habitacion=ent.nextInt();

        
       
            if (hospital[pisonue-1][habitacion-1]==1) {
                System.out.println("La habitación "+(pisoorg)+":"+(habitacion)+" está disponible J");
            }else if (hospital[pisonue-1][habitacion-1]==0) {
                System.out.println("La habitación "+(pisoorg)+":"+(habitacion)+" está ocupada X");
            }

            System.out.println("Desea buscar otra habitación? 1) si . 2) No");
            int optn=ent.nextInt();
            if (optn==1) {
                salirwhile=false;
            }else{
                salirwhile=true;
            }
        }

        boolean salirwhile2=false;

        while (!salirwhile2) {
            
            System.out.println("=== ACTUALIZAR CAMA ===");
            System.out.println("Ingrese el piso de la cama a actualizar: ");
            int pison=ent.nextInt();
            System.out.println("Ingrese la habitación de la cama a actualizar: ");
            int habitacionn=ent.nextInt();
            System.out.println("Ingrese una nueva ocupación: 1) Disponible J ; 0) Ocupada X");
            int ocupacion=ent.nextInt();

            System.out.println("Actualizando cama: "+pison+":"+habitacionn);
            hospital[pison-1][habitacionn-1]=ocupacion;
        
            System.out.println("Desea actualizar otra cama? 1) si 2) no");
            int optn2=ent.nextInt();
            if (optn2==1) {
                salirwhile2=false;
            }else{
                salirwhile2=true;
            }

        }
            
        System.out.println("===Nuevo MAPA DE CAMAS===");
        System.out.println("X=Ocupada ; J= Disponible");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 6; j++) {
                
                if (hospital[i][j]==1) {
                    System.out.print("[J]\t");
                }
                if (hospital[i][j]==0) {
                    System.out.print("[X]\t");
                }
            }
            System.out.println();
        }

        


        
        


    }
}
