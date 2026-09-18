package test;

// TestEmployee.java
// Pruebas JUnit para el método earnings() y el nuevo método
// salary(LocalDate date) de cada tipo de empleado.
//
// salary(date) = earnings() + additional (SOLO si el mes de "date"
// coincide con el mes de nacimiento del empleado).
//
// Requiere JUnit 5 (org.junit.jupiter) en el classpath.

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import Fig10_04_09.*;


//polimorfismo de herencia. final



class TestEmployee
{
   private static final double DELTA = 1e-9; // tolerancia para comparar doubles
   private static final double ADDITIONAL = 100.00; // bono de cumpleaños

   private SalariedEmployee salariedEmployee;
   private HourlyEmployee hourlyEmployee;
   private CommissionEmployee commissionEmployee;
   private BasePlusCommissionEmployee basePlusCommissionEmployee;

   @BeforeEach
   void setUp()
   {
      // additional es estático: se define una sola vez y aplica a
      // TODOS los empleados de la jerarquía
      Employee.setAdditional( ADDITIONAL );

      // cada empleado nace en un mes distinto para poder probar
      // por separado el caso "coincide" y el caso "no coincide"
      salariedEmployee = new SalariedEmployee(
         "John", "Smith", "111-11-1111",
         LocalDate.of( 1985, 3, 12 ), 800.00 ); // cumpleaños: marzo

      hourlyEmployee = new HourlyEmployee(
         "Karen", "Price", "222-22-2222",
         LocalDate.of( 1990, 7, 4 ), 16.75, 40 ); // cumpleaños: julio

      commissionEmployee = new CommissionEmployee(
         "Sue", "Jones", "333-33-3333",
         LocalDate.of( 1988, 11, 20 ), 10000, .06 ); // cumpleaños: noviembre

      basePlusCommissionEmployee = new BasePlusCommissionEmployee(
         "Bob", "Lewis", "444-44-4444",
         LocalDate.of( 1979, 1, 30 ), 5000, .04, 300 ); // cumpleaños: enero
   } // end setUp

   // ---------------------------------------------------------------
   // earnings()
   // ---------------------------------------------------------------

   @Test
   void testSalariedEmployeeEarnings()
   {
      assertEquals( 800.00, salariedEmployee.earnings(), DELTA );
   }

   @Test
   void testHourlyEmployeeEarnings()
   {
      assertEquals( 670.00, hourlyEmployee.earnings(), DELTA ); // 16.75 * 40
   }

   @Test
   void testCommissionEmployeeEarnings()
   {
      assertEquals( 600.00, commissionEmployee.earnings(), DELTA ); // 10000 * .06
   }

   @Test
   void testBasePlusCommissionEmployeeEarnings()
   {
      assertEquals( 500.00, basePlusCommissionEmployee.earnings(), DELTA ); // 300 + 5000*.04
   }

   // ---------------------------------------------------------------
   // salary(LocalDate) - SalariedEmployee (cumpleaños: marzo)
   // ---------------------------------------------------------------

   @Test
   void testSalariedEmployeeSalary_MesCoincideConCumpleanos()
   {
      LocalDate payrollDate = LocalDate.of( 2026, 3, 15 ); // marzo
      assertEquals( 800.00 + ADDITIONAL,
         salariedEmployee.salary( payrollDate ), DELTA );
   }

   @Test
   void testSalariedEmployeeSalary_MesNoCoincideConCumpleanos()
   {
      LocalDate payrollDate = LocalDate.of( 2026, 4, 15 ); // abril
      assertEquals( 800.00,
         salariedEmployee.salary( payrollDate ), DELTA );
   }

   // ---------------------------------------------------------------
   // salary(LocalDate) - HourlyEmployee (cumpleaños: julio)
   // ---------------------------------------------------------------

   @Test
   void testHourlyEmployeeSalary_MesCoincideConCumpleanos()
   {
      LocalDate payrollDate = LocalDate.of( 2026, 7, 1 ); // julio
      assertEquals( 670.00 + ADDITIONAL,
         hourlyEmployee.salary( payrollDate ), DELTA );
   }

   @Test
   void testHourlyEmployeeSalary_MesNoCoincideConCumpleanos()
   {
      LocalDate payrollDate = LocalDate.of( 2026, 8, 1 ); // agosto
      assertEquals( 670.00,
         hourlyEmployee.salary( payrollDate ), DELTA );
   }

   // ---------------------------------------------------------------
   // salary(LocalDate) - CommissionEmployee (cumpleaños: noviembre)
   // ---------------------------------------------------------------

   @Test
   void testCommissionEmployeeSalary_MesCoincideConCumpleanos()
   {
      LocalDate payrollDate = LocalDate.of( 2026, 11, 30 ); // noviembre
      assertEquals( 600.00 + ADDITIONAL,
         commissionEmployee.salary( payrollDate ), DELTA );
   }

   @Test
   void testCommissionEmployeeSalary_MesNoCoincideConCumpleanos()
   {
      LocalDate payrollDate = LocalDate.of( 2026, 12, 1 ); // diciembre
      assertEquals( 600.00,
         commissionEmployee.salary( payrollDate ), DELTA );
   }

   // ---------------------------------------------------------------
   // salary(LocalDate) - BasePlusCommissionEmployee (cumpleaños: enero)
   // ---------------------------------------------------------------

   @Test
   void testBasePlusCommissionEmployeeSalary_MesCoincideConCumpleanos()
   {
      LocalDate payrollDate = LocalDate.of( 2026, 1, 5 ); // enero
      assertEquals( 500.00 + ADDITIONAL,
         basePlusCommissionEmployee.salary( payrollDate ), DELTA );
   }

   @Test
   void testBasePlusCommissionEmployeeSalary_MesNoCoincideConCumpleanos()
   {
      LocalDate payrollDate = LocalDate.of( 2026, 2, 5 ); // febrero
      assertEquals( 500.00,
         basePlusCommissionEmployee.salary( payrollDate ), DELTA );
   }
} // end class TestEmployee