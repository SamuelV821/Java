package Bucles;

public class Main {
    public  static void main(String[] args){
        System.out.println("El total de la sumatoria: " + sumatoria());
        int[] numeros = {1,2,30,8,9,5};
        System.out.println("Dado los siguientes numeros:");
        for (int n: numeros){
            System.out.println(n);
        }
        System.out.println("El numero mayor es: " + encontrarMayor(numeros));
        System.out.println("Generador de onda cuadrada:");
        generadorSeñal();

        double[] temps = {20.5, 45.2, 18.0, 32.1, 60.0};
        System.out.println("Filtramos las siguientes temperaturas");
        for (double n: temps){
            System.out.println(n);
        }
        System.out.println("Filtradas:");
        filtro(temps);
    }

    public static int sumatoria(){
        int resultado = 0;

        for (int cont = 0; cont < 100 ; cont++){
            resultado++;
        }

        return resultado;
    }

    public  static int encontrarMayor(int[] num){
        int max = num[0];
        for (int cont = 0; cont < num.length; cont++){
            if(max < num[cont]){
                max = num[cont];
            }
        }
        return max;
    }

    public static void generadorSeñal(){
        for (int cont = 0; cont < 10 ; cont++){
            if(cont % 2 == 0){
                System.out.println("1");
            }
            else {
                System.out.println("0");
            }
        }
    }

    public static void filtro(double[] temps){
        for (int cont = 0; cont < temps.length; cont++){
            if(temps[cont] >= 15 && temps[cont] <=35){
                System.out.println(temps[cont]);
            }
        }
    }
}
