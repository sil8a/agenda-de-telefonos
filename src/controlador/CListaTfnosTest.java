package controlador;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import modelo.CPersona;

public class CListaTfnosTest {
    
    private CListaTfnos lista;
    private CPersona p1;
    private CPersona p2;

    @Before
    public void setUp()  {
        lista = new CListaTfnos();
        // creamos 2 personas de prueba 
        p1 = new CPersona("Pepe","pepe@gmail.com","666111222");
        p2 = new CPersona("Ana","ana@gmail.com","666333444");
        
        // añadimos a Pepe para que no empiece vacía
        lista.añadir(p1);
    }

    @Test
    public void testConstructorValido() {
        assertNotNull("La lista debería haberse inicializado", lista);  
        assertEquals("La lista debería tener 1 elemento inicial", 1, lista.longitud());
    }

    @Test
    public void testAñadirDatoCorrecto() {
        lista.añadir(p2);
        assertEquals("Debería haber 2 personas tras añadir", 2, lista.longitud());
        assertEquals("666333444", lista.registro(1).getTelefono());
    }

    @Test
    public void testAñadirDatoVacio() {
        CPersona pVacia = new CPersona("","","");   
        lista.añadir(pVacia);
        assertEquals("El sistema debe permitir añadir personas con datos vacíos", 2, lista.longitud());
        assertEquals("", lista.registro(1).getNombre());
    }

    @Test
    public void testAñadirDatoIncorrecto() {
        // añadimos un null explícitamente
        lista.añadir(null);
        assertEquals("Si añado null, el tamaño aumenta igualmente", 2, lista.longitud());
        assertNull("El registro en la posición 1 debería ser null", lista.registro(1));
    }

    @Test
    public void testEliminarTelefonoExistente() {
        boolean resultado = lista.eliminar("666111222");
        assertTrue("Debería devolver true al eliminar un teléfono existente", resultado);
        assertEquals("La lista debería quedar vacía (0 elementos)", 0, lista.longitud());
    }

    @Test
    public void testEliminarTelefonoNoExistente() {
        boolean resultado = lista.eliminar("999999999");
        assertFalse("Debería devolver false al intentar borrar algo que no existe", resultado);
        assertEquals("El tamaño no debería cambiar", 1, lista.longitud());  
    }

    @Test
    public void testRegistroExistente() {
        CPersona p = lista.registro(0);
        assertNotNull("Debería devolver un objeto", p);
        assertEquals("El nombre debería ser Pepe", "Pepe", p.getNombre());
    }

    @Test
    public void testRegistroNegativo() {
        CPersona p = lista.registro(-1);
        assertNull("Debería devolver null si pido índice negativo", p);
    }

    @Test
    public void testRegistroMayorQueLongitud() {
        CPersona p = lista.registro(100);
        assertNull("Debería devolver null si pido índice fuera de límites", p);
    }

    @Test
    public void testLongitud() {
        assertEquals(1, lista.longitud());
        lista.añadir(p2);
        assertEquals(2, lista.longitud());
        lista.eliminar("666111222");
        assertEquals(1, lista.longitud());
    }

    @Test
    public void testBuscarCadenaExistente() {
        int pos = lista.buscar("Pepe");
        assertEquals("Pepe está en la posición 0", 0, pos);
        int posParcial = lista.buscar("ep");
        assertEquals("Debería encontrar 'Pepe' buscando 'ep'", 0, posParcial);
    }
}
