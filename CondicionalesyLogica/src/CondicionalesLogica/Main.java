package CondicionalesLogica;

public class Main {
    public  static void main(String[] args){
        String pass ="contraseña";
        System.out.println("La contraseña: " + pass + ".");
        if (validadorPass(pass)){
            System.out.println("Cumple con los requisitos");
        }
        else {
            System.out.println("No cumple con los requisitos");
        }

        pass ="";
        System.out.println("La contraseña: " + pass + ".");
        if (validadorPass(pass)){
            System.out.println("Cumple con los requisitos");
        }
        else {
            System.out.println("No cumple con los requisitos");
        }

        System.out.println("El si el voltaje es de 3v su categoria es: " + categorizadorDeVoltajes(3));
        System.out.println("El si el voltaje es de 5v su categoria es: " + categorizadorDeVoltajes(5));
        System.out.println("El si el voltaje es de 20v su categoria es: " + categorizadorDeVoltajes(20));

        System.out.println("Usuario: Admin Contraseña:1234 Estado: " + login("Admin","1234"));
        System.out.println("Usuario: Samuel Contraseña:pass Estado: " + login("Samuel","pass"));

    }
    //Metodo que valida si el password tiene 8 o mas caracteres.
    public static boolean validadorPass(String pass){
        boolean flag = false;
        //Usamos length para saber cuantos caracteres tiene la contraseña y isBlank negado para no aceptar contraseñas vacias
        //Aunque uno anula al otro, no puede existir contraseña vacia si es mayor a 7 caracteres.
        flag = (pass.length() >= 8) && (!pass.isBlank());

        return flag;
    }
    //Categorizamos el voltaje en 3 categorias
    public static  String categorizadorDeVoltajes(int v){
        String mensaje;
        //Realizamos las comparaciones
        if (v < 5){
            mensaje = "Low Voltage";
        }
        else{
            if (v > 12){
                mensaje = "Power";
            }
            else {
                mensaje = "Control Voltage";
            }
        }
        return mensaje;
    }

    //Comparamos que el usuario y la contraseña coincidan.
    public  static  String login(String user, String pass){
        String mensaje = "Error";
        if (user.equals("Admin") && pass.equals("1234")){
            mensaje = "Acceso concedido";
        }

        return mensaje;
    }
}
