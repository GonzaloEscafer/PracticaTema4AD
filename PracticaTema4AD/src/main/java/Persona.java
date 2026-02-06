public class Persona {
	//Atrbuto privado
    private String nombre;

    //metodos constructores
    public Persona() {}
    public Persona(String nombre) { this.nombre = nombre; }

   //getters y setters

    public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	//toString
	@Override
    public String toString() {
        return  nombre ;
    }
}