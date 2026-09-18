package pruebas;
import cuentas.*;


public class PruebaExcepcion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Persona persona = new Persona("Juan", "Perez", 12345678,
					"Calle Falsa", 123, "", "", "1900", "1122334455", "juan@mail.com");

			CajaAhorro caja = new CajaAhorro(1, persona);
			caja.depositar(1000);

			caja.extraer(1500); // esto va a lanzar SaldoInsuficienteException

		} catch (SaldoInsuficienteException e) {
			System.out.println("No se pudo extraer: " + e.getMessage());
		} catch (MontoInvalidoException e) {
			// esta no hace falta capturarla (es unchecked), pero podés hacerlo si querés
			System.out.println("Monto inválido: " + e.getMessage());
		}
	}
}
