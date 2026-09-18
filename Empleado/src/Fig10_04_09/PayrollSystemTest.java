package Fig10_04_09;

// PayrollSystemTest.java
// Employee hierarchy test program.
// Actualizado para pasar birthDate a cada constructor y para incluir
// el atributo estático additional y el método salary(LocalDate).

import java.time.LocalDate;

public class PayrollSystemTest 
{
   public static void main( String args[] ) 
   {
      // additional se aplica a TODOS los empleados (atributo estático)
      Employee.setAdditional( 100.00 );

      // create subclass objects
      SalariedEmployee salariedEmployee = 
         new SalariedEmployee( "John", "Smith", "111-11-1111", 
         LocalDate.of( 1985, 3, 12 ), 800.00 );
      HourlyEmployee hourlyEmployee = 
         new HourlyEmployee( "Karen", "Price", "222-22-2222", 
         LocalDate.of( 1990, 7, 4 ), 16.75, 40 );
      CommissionEmployee commissionEmployee = 
         new CommissionEmployee( "Sue", "Jones", "333-33-3333", 
         LocalDate.of( 1988, 11, 20 ), 10000, .06 );
      BasePlusCommissionEmployee basePlusCommissionEmployee = 
         new BasePlusCommissionEmployee( "Bob", "Lewis", "444-44-4444", 
         LocalDate.of( 1979, 1, 30 ), 5000, .04, 300 );

      // fecha de liquidación de ejemplo (marzo -> coincide con el
      // cumpleaños de salariedEmployee)
      LocalDate payrollDate = LocalDate.of( 2026, 3, 15 );

      System.out.println( "Employees processed individually:\n" );
      
      System.out.printf( "%s\n%s: $%,.2f\n%s: $%,.2f\n\n", 
         salariedEmployee, "earned", salariedEmployee.earnings(),
         "salary", salariedEmployee.salary( payrollDate ) );
      System.out.printf( "%s\n%s: $%,.2f\n%s: $%,.2f\n\n",
         hourlyEmployee, "earned", hourlyEmployee.earnings(),
         "salary", hourlyEmployee.salary( payrollDate ) );
      System.out.printf( "%s\n%s: $%,.2f\n%s: $%,.2f\n\n",
         commissionEmployee, "earned", commissionEmployee.earnings(),
         "salary", commissionEmployee.salary( payrollDate ) );
      System.out.printf( "%s\n%s: $%,.2f\n%s: $%,.2f\n\n", 
         basePlusCommissionEmployee, 
         "earned", basePlusCommissionEmployee.earnings(),
         "salary", basePlusCommissionEmployee.salary( payrollDate ) );

      // create four-element Employee array
      Employee employees[] = new Employee[ 4 ]; 

      // initialize array with Employees
      employees[ 0 ] = salariedEmployee;
      employees[ 1 ] = hourlyEmployee;
      employees[ 2 ] = commissionEmployee; 
      employees[ 3 ] = basePlusCommissionEmployee;

      System.out.println( "Employees processed polymorphically:\n" );
      
      // generically process each element in array employees
      for ( Employee currentEmployee : employees ) 
      {
         System.out.println( currentEmployee ); // invokes toString

         // determine whether element is a BasePlusCommissionEmployee
         if ( currentEmployee instanceof BasePlusCommissionEmployee ) 
         {
            // downcast Employee reference to 
            // BasePlusCommissionEmployee reference
            BasePlusCommissionEmployee employee = 
               ( BasePlusCommissionEmployee ) currentEmployee;

            double oldBaseSalary = employee.getBaseSalary();
            employee.setBaseSalary( 1.10 * oldBaseSalary );
            System.out.printf( 
               "new base salary with 10%% increase is: $%,.2f\n",
               employee.getBaseSalary() );
         } // end if

         System.out.printf( 
            "earned $%,.2f; salary (%s): $%,.2f\n\n", 
            currentEmployee.earnings(), payrollDate,
            currentEmployee.salary( payrollDate ) );
      } // end for

      // get type name of each object in employees array
      for ( int j = 0; j < employees.length; j++ )
         System.out.printf( "Employee %d is a %s\n", j, 
            employees[ j ].getClass().getName() ); 
   } // end main
} // end class PayrollSystemTest