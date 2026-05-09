public class Alumno {
    //Alumno
    //Atributos: matricula, nombre, carrera, promedio.
    //Constructor para inicializar los datos.
    String matricula;
    String nombre;
    String carrera;
    double promedio ;


    public Alumno (String matricula, String nombre, String carrera , double promedio){
        this.matricula=matricula;
        this.nombre=nombre;
        this.carrera=carrera;
        this.promedio=promedio;
    }

    //Métodos que debe tener


    //mostrarFicha(): imprime matrícula, nombre, carrera y promedio.
    public void mostarFicha(){
        System.out.println("Matricula: "+ matricula + "\n Carrera: "+ carrera + "\n Promedio: "+ promedio);
    }
    //estaAprobado(): devuelve o muestra si promedio >= 6.
    public void estaAprobado(){
        if (promedio >= 6){
            System.out.println("Aprobado");
        }else
            System.out.println("Reprobado");
    }

}
