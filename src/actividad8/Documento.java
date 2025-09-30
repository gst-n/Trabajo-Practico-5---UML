/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad8;

/**
 *
 * @author gast-n
 */
public class Documento {
    private String titulo;
    private String contenido;
    
    private FirmaDigital firmaDigital;
    private Usuario user;

    public Documento(String titulo, String contenido, int codigoHash, String fecha, Usuario user) {
        this.titulo = titulo;
        this.contenido = contenido;
        this.firmaDigital = new FirmaDigital(codigoHash, fecha);
        this.user = user;
        
     
        
    }

    @Override
    public String toString() {
        return "Documento{" + "titulo=" + titulo + ", contenido=" + contenido + ", firmaDigital=" + firmaDigital + ", user=" + user + '}';
    }
}
