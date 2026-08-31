package com.ejemplo.testing;

import org.junit.Test;
import static org.junit.Assert.*;

public class EstudianteTest {

    @Test
    public void debeCrearEstudianteConDatosCorrectos() {
        Estudiante e = new Estudiante(12345, "Jesus", "Lopez");
        assertEquals(12345, e.getCarnet());
        assertEquals("Jesus", e.getNombre());
        assertEquals("Lopez", e.getApellidos());
    }

    @Test
    public void debeActualizarNombreCorrectamente() {
        Estudiante e = new Estudiante(1, "Ana", "Ruiz");
        e.setNombre("Maria");
        assertEquals("Maria", e.getNombre());
    }

    @Test
    public void toStringDebeContenerCarnet() {
        Estudiante e = new Estudiante(999, "Luis", "Perez");
        assertTrue(e.toString().contains("999"));
    }

    @Test
    public void toStringDebeContenerNombreYApellidos() {
        Estudiante e = new Estudiante(1, "Carlos", "Mendez");
        String resultado = e.toString();
        assertTrue(resultado.contains("Carlos"));
        assertTrue(resultado.contains("Mendez"));
    }
}
