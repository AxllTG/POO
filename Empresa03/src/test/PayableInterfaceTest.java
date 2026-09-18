package test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;


import business.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Clase de test JUnit que prueba cada uno de los métodos implementados
 * en las clases Payable, Invoice, Employee y SalariedEmployee.
 */
class PayableInterfaceTest {

	private Invoice invoice;
	private SalariedEmployee empleado;

	@BeforeEach
	void setUp() {
		invoice = new Invoice("01234", "seat", 2, 375.00);
		empleado = new SalariedEmployee("John", "Smith", "111-11-1111", 800.00);
	}

	// ---------- Tests de Invoice ----------

	@Nested
	@DisplayName("Métodos de Invoice")
	class InvoiceTests {

		@Test
		@DisplayName("Constructor asigna correctamente todos los atributos")
		void constructor() {
			assertEquals("01234", invoice.getPartNumber());
			assertEquals("seat", invoice.getPartDescription());
			assertEquals(2, invoice.getQuantity());
			assertEquals(375.00, invoice.getPricePerItem());
		}

		@Test
		@DisplayName("setPartNumber y getPartNumber")
		void partNumber() {
			invoice.setPartNumber("99999");
			assertEquals("99999", invoice.getPartNumber());
		}

		@Test
		@DisplayName("setPartDescription y getPartDescription")
		void partDescription() {
			invoice.setPartDescription("tire");
			assertEquals("tire", invoice.getPartDescription());
		}

		@Test
		@DisplayName("setQuantity almacena valores válidos")
		void quantityValida() {
			invoice.setQuantity(10);
			assertEquals(10, invoice.getQuantity());
		}

		@Test
		@DisplayName("setQuantity rechaza valores negativos y los pone en 0")
		void quantityNegativa() {
			invoice.setQuantity(-5);
			assertEquals(0, invoice.getQuantity());
		}

		@Test
		@DisplayName("setPricePerItem almacena valores válidos")
		void precioValido() {
			invoice.setPricePerItem(49.99);
			assertEquals(49.99, invoice.getPricePerItem());
		}

		@Test
		@DisplayName("setPricePerItem rechaza valores negativos y los pone en 0.0")
		void precioNegativo() {
			invoice.setPricePerItem(-10.0);
			assertEquals(0.0, invoice.getPricePerItem());
		}

		@Test
		@DisplayName("getPaymentAmount calcula cantidad * precio por unidad")
		void paymentAmount() {
			assertEquals(750.00, invoice.getPaymentAmount(), 0.001);
		}

		@Test
		@DisplayName("toString incluye número de parte, descripción, cantidad y precio")
		void testToString() {
			String texto = invoice.toString();
			assertTrue(texto.contains("01234"));
			assertTrue(texto.contains("seat"));
			assertTrue(texto.contains("2"));
			assertTrue(texto.contains("375.00"));
		}

		@Test
		@DisplayName("Invoice es Payable (implementa la interfaz)")
		void esPayable() {
			assertTrue(invoice instanceof Payable);
		}
	}

	// ---------- Tests de Employee (a través de una subclase concreta) ----------

	@Nested
	@DisplayName("Métodos de Employee")
	class EmployeeTests {

		// Employee es abstracta: se prueba a través de un stub concreto mínimo
		// y también a través de SalariedEmployee, que hereda de Employee.
		private class EmployeeStub extends Employee {
			EmployeeStub(String first, String last, String ssn) {
				super(first, last, ssn);
			}

			public double getPaymentAmount() {
				return 0.0;
			}
		}

		private Employee stub;

		@BeforeEach
		void setUpStub() {
			stub = new EmployeeStub("Ana", "Lopez", "222-22-2222");
		}

		@Test
		@DisplayName("Constructor asigna nombre, apellido y número de seguro social")
		void constructor() {
			assertEquals("Ana", stub.getFirstName());
			assertEquals("Lopez", stub.getLastName());
			assertEquals("222-22-2222", stub.getSocialSecurityNumber());
		}

		@Test
		@DisplayName("setFirstName y getFirstName")
		void firstName() {
			stub.setFirstName("Marta");
			assertEquals("Marta", stub.getFirstName());
		}

		@Test
		@DisplayName("setLastName y getLastName")
		void lastName() {
			stub.setLastName("Diaz");
			assertEquals("Diaz", stub.getLastName());
		}

		@Test
		@DisplayName("setSocialSecurityNumber y getSocialSecurityNumber")
		void ssn() {
			stub.setSocialSecurityNumber("333-33-3333");
			assertEquals("333-33-3333", stub.getSocialSecurityNumber());
		}

		@Test
		@DisplayName("toString incluye nombre, apellido y número de seguro social")
		void testToString() {
			String texto = stub.toString();
			assertTrue(texto.contains("Ana"));
			assertTrue(texto.contains("Lopez"));
			assertTrue(texto.contains("222-22-2222"));
		}

		@Test
		@DisplayName("Employee es Payable (implementa la interfaz)")
		void esPayable() {
			assertTrue(stub instanceof Payable);
		}
	}

	// ---------- Tests de SalariedEmployee ----------

	@Nested
	@DisplayName("Métodos de SalariedEmployee")
	class SalariedEmployeeTests {

		@Test
		@DisplayName("Constructor asigna datos heredados de Employee y el salario")
		void constructor() {
			assertEquals("John", empleado.getFirstName());
			assertEquals("Smith", empleado.getLastName());
			assertEquals("111-11-1111", empleado.getSocialSecurityNumber());
			assertEquals(800.00, empleado.getWeeklySalary());
		}

		@Test
		@DisplayName("setWeeklySalary almacena valores válidos")
		void salarioValido() {
			empleado.setWeeklySalary(1000.00);
			assertEquals(1000.00, empleado.getWeeklySalary());
		}

		@Test
		@DisplayName("setWeeklySalary rechaza valores negativos y los pone en 0.0")
		void salarioNegativo() {
			empleado.setWeeklySalary(-50.0);
			assertEquals(0.0, empleado.getWeeklySalary());
		}

		@Test
		@DisplayName("getPaymentAmount devuelve el salario semanal")
		void paymentAmount() {
			assertEquals(800.00, empleado.getPaymentAmount());
			empleado.setWeeklySalary(950.0);
			assertEquals(950.0, empleado.getPaymentAmount());
		}

		@Test
		@DisplayName("toString incluye datos de Employee y el salario semanal")
		void testToString() {
			String texto = empleado.toString();
			assertTrue(texto.contains("John"));
			assertTrue(texto.contains("Smith"));
			assertTrue(texto.contains("800.00"));
		}

		@Test
		@DisplayName("SalariedEmployee es Payable (herencia + interfaz)")
		void esPayable() {
			assertTrue(empleado instanceof Payable);
			assertTrue(empleado instanceof Employee);
		}
	}

	// ---------- Tests de polimorfismo con Payable ----------

	@Nested
	@DisplayName("Uso polimórfico de Payable")
	class PayablePolimorfismoTests {

		@Test
		@DisplayName("Un arreglo de Payable calcula el pago correcto para cada tipo")
		void arregloPolimorfico() {
			Payable[] payableObjects = new Payable[4];
			payableObjects[0] = new Invoice("01234", "seat", 2, 375.00);
			payableObjects[1] = new Invoice("56789", "tire", 4, 79.95);
			payableObjects[2] = new SalariedEmployee("John", "Smith", "111-11-1111", 800.00);
			payableObjects[3] = new SalariedEmployee("Lisa", "Barnes", "888-88-8888", 1200.00);

			assertEquals(750.00, payableObjects[0].getPaymentAmount(), 0.001);
			assertEquals(319.80, payableObjects[1].getPaymentAmount(), 0.001);
			assertEquals(800.00, payableObjects[2].getPaymentAmount(), 0.001);
			assertEquals(1200.00, payableObjects[3].getPaymentAmount(), 0.001);
		}
	}
}