package AgendaCh67;

public class contacto {
//    ¿Por qué usamos private?
//    Los atributos deben estar protegidos para que no puedan modificarse directamente desde otras clases.

//    ¿Por qué usamos String?
//    Porque tanto el nombre como el teléfono se manejan como texto.


    private String nombre;
    private String telefono;


//    Parámetros del constructor
//    String nombre, String telefono

//    this hace referencia al atributo del objeto actual.
//    Sin this, Java no sabría si te refieres al atributo o al parámetro porque tienen el mismo nombre.

    public contacto(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }


//    getNombre()
//    Devuelve el nombre del contacto.
    public String getNombre() {
        return nombre;
    }

//    setNombre(String nombre)
//    Permite modificar el nombre del contacto.
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

//    getTelefono()
//    Devuelve el telefono del contacto.
    public String getTelefono() {
        return telefono;
    }

//    setTelefono(String telefono)
//    Permite modificar el telefono del contacto.
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public boolean equals(Object obj) {

//  1. Verificar si es el mismo objeto
        if (this == obj) {
            return true;
        }

//  2. Verificar si es el mismo objeto
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

//  3. Convertir el objeto
        contacto otro = (contacto) obj;

//  4. Comparar nombres
        return nombre.equalsIgnoreCase(otro.nombre);
    }
}
