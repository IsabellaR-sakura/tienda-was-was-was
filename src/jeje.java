import persona.Direccion;
import persona.Persona;

public class jeje {
    public static void main(String[] args) {
        Persona juanita = new Persona(1L,"Juanita","Apellido","Lopez");
        juanita.setEmail("sapapandnd@gmail.com");
        Direccion d = new Direccion("Calle 10","Medellin","Antioquia","766732743","Colombia");
        Direccion d1 = new Direccion("Calle 11","Medellin","Antioquia","766732743","Colombia");
        juanita.agregarDireciion(d);
        juanita.agregarDireciion(d1);
            juanita.verDirecciones();

    }
}
