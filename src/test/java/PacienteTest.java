import org.example.Paciente;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PacienteTest {
    @Test
    void deveCalcularImcComFormula() {
        Paciente paciente = new Paciente();
        paciente.setPeso(80.0);
        paciente.setAltura(2.0);

        assertEquals(20.0, paciente.calcularImc());
    }

    @Test
    void deveCalcularImcComAlturaDecimal() {
        Paciente paciente = new Paciente();
        paciente.setPeso(72.25);
        paciente.setAltura(1.7);

        assertEquals(25.0, paciente.calcularImc(), 0.01);
    }
}