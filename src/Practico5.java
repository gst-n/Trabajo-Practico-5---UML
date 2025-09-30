
//import actividad2.Bateria;
//import actividad2.Celular;
//import actividad2.Usuario;
//import actividad3.Autor;
//import actividad3.Editorial;
//import actividad3.Libro;
//import actividad4.Banco;
//import actividad4.Cliente;
//import actividad4.TarjetaDeCredito;
//import actividad5.Computadora;
//import actividad5.PlacaMadre;
//import actividad5.Propietario;
//import Actividad7.Conductor;
//import Actividad7.Motor;
//import Actividad7.Vehiculo;
import Actividad12.Calculadora;
import Actividad12.Contribuyente;
import Actividad12.Impuesto;
import Actividad13.CodigoQR;
import Actividad13.GeneradorQR;
import Actividad13.Usuario;
import Actividad9.CitaMedica;
import Actividad9.Paciente;
import Actividad9.Profesional;
import actividad10.CuentaBancaria;
import actividad10.TitularCuentaBancaria;
import actividad11.Artista;
import actividad11.Cancion;
import actividad11.Reproductor;
import actividad14.EditorVideo;
import actividad14.Proyecto;
import actividad14.Render;
//import actividad6.Cliente;
//import actividad6.Mesa;
//import actividad6.Reserva;
//import actividad8.Documento;
//import actividad8.Usuario;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author gast-n
 */
public class Practico5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        System.out.println("### Relaciones UML 1 a 1");
        
//        Titular titular = new Titular("Tito", 3232131);
//        Pasaporte pasaporte = new Pasaporte("ABSD12345", "14/4");
//        Foto foto = new Foto();
//        titular.setPasaporte(pasaporte);
//        
//        System.out.println("El titular del pasaporte "+titular.getPasaporte() + " con nombre: "+pasaporte.getTitular());

//    System.out.println("Actividad 2");
//        Bateria bateria = new Bateria("modelo", 5500);
//        Celular nokia = new Celular(123123, "1100", "nokia", bateria);
//        Usuario user = new Usuario("Coco", 123213);
//        
//        System.out.println("El usuario: "+user.getNombre() + " utiliza un celular: "+ nokia.getModelo()+ " y de capacidad: "+bateria.getCapacidad()+"MhA");

//        System.out.println("Actividad 3");
//        Editorial editorial = new Editorial("ataraxia", "calle falsa 123");
//        Autor autor = new Autor("Julio", "Paris, Francia");
//        Libro libro = new Libro("Todas las horas", "12DDS", editorial);
//        libro.setAutor(autor);
//        System.out.println("El autor "+autor.getNombre()+" del libro: "+libro.getTitulo()+" tiene como editorial a: "+editorial.getNombre());

//        System.out.println("Actividad 4");
//        Banco santander = new Banco("Santander Rio", 203344332);
//        
//        TarjetaDeCredito visa = new TarjetaDeCredito(332323232, "12-23-29", santander);
//        Cliente usuario = new Cliente("Gilberto", 3344343);
//        usuario.setTarjeta(visa);
//        System.out.println(usuario);

//        System.out.println("Actividad 5");
//        Propietario prop1 = new Propietario("Mateo", 2323442);
//        Computadora compu = new Computadora("Asus", 000323232, "Modelo A222", "Ch19920" );
//        prop1.setComputadora(compu);
//        System.out.println(prop1);
//        
    
//        System.out.println("Actividad 6");
//        
//        Mesa mesa = new Mesa(6, 2);
//        Cliente cliente = new Cliente("Clemen", 154993932);
//        Reserva reserva = new Reserva("30/9/25", "19:00", mesa);
//        reserva.setCliente(cliente);
//        
//        System.out.println(reserva);

//        System.out.println("Actividad 7");
//        
//        Motor motor = new Motor("V8", 32323441);
//        Vehiculo vehiculo = new Vehiculo(222, "Biturbo", motor);
//        Conductor conductor = new Conductor("Gaston", 222333);
//        conductor.setVehiculo(vehiculo);
//        System.out.println(conductor);
//        System.out.println(vehiculo);
        

//        System.out.println("Actividad 8");
//        
//        Usuario usuario = new Usuario("Pedrito", "pp8@gmail.com");
//        Documento doc = new Documento("TP 5", "Trabajo practico UML", 123123, "30/09", usuario);
//        System.out.println(doc);


//        System.out.println("Actividad 9");
//        
//        Paciente paciente = new Paciente("Perla", "Seros");
//        Profesional profesional = new Profesional("kiko", "Quiropractico");
//        CitaMedica cita = new CitaMedica("30-9", "11:11");
//        cita.setPaciente(paciente);
//        cita.setProfesional(profesional);
//        System.out.println(cita);

//        System.out.println("Actividad 10");
//        
//        CuentaBancaria cuenta = new CuentaBancaria(93323223, 9000.0, 2012, "29/5/18");
//        TitularCuentaBancaria titular1 = new TitularCuentaBancaria("Laura", 37031999);
//        cuenta.setTitular(titular1);
//        System.out.println(cuenta);


//          System.out.println("Actividad 11");
//          Artista artista = new Artista("Daft Punk", "Electronica");
//          Cancion song = new Cancion("Digital Love");
//          song.setArtista(artista);
//          Reproductor walkman = new Reproductor();
//          walkman.reproducir(song);

//        System.out.println("Actividad 12");
//        Impuesto impuestito = new Impuesto(19.99);
//        Contribuyente monotributriste = new Contribuyente("Rogelio Deudor", 20334303);
//        impuestito.setContribuyente(monotributriste);
//        Calculadora calculadora = new Calculadora();
//        calculadora.calcular(impuestito);

//        System.out.println("Actividad 13");
//        
//        CodigoQR codigo = new CodigoQR();
//        Usuario usuario = new Usuario("Dom Whiting",".co.uk/sing-up");
//        codigo.setUser(usuario);
//        GeneradorQR generadorQR = new GeneradorQR();
//        generadorQR.generar("a223", usuario);

        System.out.println("Actividad 14 (al fin :D)");
        Render render = new Render();
        Proyecto pelicula = new Proyecto("Bob Esponja", 2.30);
        render.setProyecto(pelicula);
        EditorVideo editor = new EditorVideo();
        
        editor.exportar("mp4", pelicula);
        
        
    }
}
