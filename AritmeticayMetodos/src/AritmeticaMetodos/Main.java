package AritmeticaMetodos;

public class Main {
    public  static  void  main(String[] args){

        System.out.println("Vamos a calcular la tension si la I=2A y tenemos una resistencia de 110ohms");
        int voltaje = calcularVoltaje(2,110);
        System.out.println("Voltaje:" + voltaje);

        System.out.println("Calculamos el tiempo que tarda en completarse un ciclo si tenemos una frecuencia de 60hz");
        double tiempo = conversorFrecuencia(60);
        System.out.println("Cada ciclo se completa en:" + tiempo + "seg");



        System.out.println("Calculo de promedio de los siguientes numeros:");
        double[] sensores = {1.5,0.3,1.2,3.1,1};
        for (double n : sensores){
            System.out.println(n);
        }
        double resultado = promedioNumeros(sensores);
        System.out.println("El resultado es:" + resultado);


    }

    //Creamos un metodo para calcular el voltaje a traves de la ley d ohm.
    public static int  calcularVoltaje(int I, int R){
        //Multiplicamos intensidad por resistencia para calcular el voltaje.
        return I*R;
    }
    //Creamos un metodo para calcular el tiempo que tarda en completarse un ciclo en determinada frecuencia (Hz-seg).
    public static double conversorFrecuencia(double F){
        //Creamos una variable float por se nos da resultado en decimales.
        double Tiempo;
        //Si es mayor a 0 calculamos sino es una señal de CC y no tiene frecuencia.
        if(F>0) {
            Tiempo = 1 / F;
        }
        else{
            Tiempo = 0;
        }
        return Tiempo;
    }
    //Creamos un metodo para calcular promedio de un array de doubles.
    public static   double promedioNumeros(double[] nums){
        //Creamos una variable para guardar los calculos.
        double promedio = 0;
        //Usamos un foreach para recorrer el array
        for (double n: nums){
            //Sumamos el nuevo numero al total sumado.
            promedio = promedio + n;
        }
        //Dividimos la suma total sobre la cantidad de elementos del array
        promedio = promedio/nums.length;

        return promedio;
    }
}


