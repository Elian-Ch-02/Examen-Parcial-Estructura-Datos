/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package desarrollo.practico;

/**
 *
 * @author Elian
 */
public class Data {
    String NombreCurso;
    String Inicio;
    String Horas;
    int Precio;
    String NombreProfe;

    public Data() {
        this.NombreCurso = "";
        this.Inicio = "";
        this.Horas = "";
        this.Precio = 0;
        this.NombreProfe = "";
        
        
    }

    public Data(String NombreCurso, String Inicio, String Horas, int Precio, String NombreProfe) {
        this.NombreCurso = NombreCurso;
        this.Inicio = Inicio;
        this.Horas = Horas;
        this.Precio = Precio;
        this.NombreProfe = NombreProfe;
    }

    public String getNombreCurso() {
        return NombreCurso;
    }

    public String getInicio() {
        return Inicio;
    }

    public String getHoras() {
        return Horas;
    }

    public int getPrecio() {
        return Precio;
    }

    public String getNombreProfe() {
        return NombreProfe;
    }

    public void setNombreCurso(String NombreCurso) {
        this.NombreCurso = NombreCurso;
    }

    public void setInicio(String Inicio) {
        this.Inicio = Inicio;
    }

    public void setHoras(String Horas) {
        this.Horas = Horas;
    }

    public void setPrecio(int Precio) {
        this.Precio = Precio;
    }

    public void setNombreProfe(String NombreProfe) {
        this.NombreProfe = NombreProfe;
    }

    @Override
    public String toString() {
        return "Data{" + "NombreCurso=" + NombreCurso + ", Inicio=" + Inicio + ", Horas=" + Horas + ", Precio=" + Precio + ", NombreProfe=" + NombreProfe + '}';
    }
    
    
    
}
