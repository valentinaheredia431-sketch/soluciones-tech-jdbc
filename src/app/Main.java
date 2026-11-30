package app;

import dao.SedeDAO;
import java.util.List;
import modelo.Sede;

public class Main {

    public static void main(String[] args) {
        SedeDAO sedeDao = new SedeDAO();
        String codigoPrueba = "SD-TEST-01";

        System.out.println("--- 1. CREATE ---");
        System.out.println("Insertado: " + sedeDao.insertarSede(new Sede(codigoPrueba, "Sede Prueba", "Calle 10 # 20-30")));

        System.out.println("\n--- 2. READ ---");
        List<Sede> sedes = sedeDao.listarSedes();
        for (Sede s : sedes) {
            System.out.println(s.getCodigo() + " | " + s.getNombre() + " | " + s.getDireccion());
        }

        System.out.println("\n--- 3. UPDATE ---");
        System.out.println("Actualizado: " + sedeDao.actualizarSede(new Sede(codigoPrueba, "Sede Prueba Editada", "Carrera 15 # 45-60")));

        System.out.println("\n--- 4. DELETE ---");
        System.out.println("Eliminado: " + sedeDao.eliminarSede(codigoPrueba));
    }
}