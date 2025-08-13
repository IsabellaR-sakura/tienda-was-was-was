package persona;

import java.util.ArrayList;

public class Persona {
    private Long id;
    private String nombre;
    private String apellido;
    private String email;
    private ArrayList<Direccion> direcciones;
    private ArrayList<CuentaBancaria> cuentas;
    public  Persona() {}

    public Persona(Long id,String nombre, String apellido, String email) {

        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.direcciones = new ArrayList<>();
        this.cuentas = new ArrayList<>();
    }
    public void agregarDireciion(Direccion d){
        this.direcciones.add(d);
    }
    public void verDirecciones(){
        for (int i = 0; i < this.direcciones.size(); i++) {
            System.out.println(this.direcciones.get(i));
        }
    }
    public void agregarCuenta(CuentaBancaria c){
        this.cuentas.add(c);
    }
    public void verCuenta(){
        for (CuentaBancaria c : this.cuentas) {
            System.out.println(c);
        }
    }
    public void retirardinero(long idCuenta,long saldo){
        for(int i=0;i<this.cuentas.size();i++){
            if(this.cuentas.get(i).getNumero() == idCuenta){
                this.cuentas.get(i).retiro(saldo);
                return;
            }
        }
        System.out.println("La cuenta no existe");
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public ArrayList<Direccion> getDirecciones() {
        return direcciones;
    }

    public void setDirecciones(ArrayList<Direccion> direcciones) {
        this.direcciones = direcciones;
    }

    public ArrayList<CuentaBancaria> getCuentas() {
        return cuentas;
    }

    public void setCuentas(ArrayList<CuentaBancaria> cuentas) {
        this.cuentas = cuentas;
    }
}
