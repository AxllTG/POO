package Fig10_04_09;

// Employee.java
// Employee abstract superclass.
// Se agrega el atributo de instancia birthDate y el atributo estático
// additional, junto con el método salary(LocalDate date).

import java.time.LocalDate;

public abstract class Employee 
{
   private String firstName;
   private String lastName;
   private String socialSecurityNumber;
   private LocalDate birthDate; // fecha de nacimiento del empleado

   // monto adicional (compartido por TODOS los empleados) que se suma
   // al sueldo cuando el mes de la liquidación coincide con el mes
   // de cumpleaños del empleado
   private static double additional = 100;

   // four-argument constructor
   public Employee( String first, String last, String ssn, 
      LocalDate birthDate )
   {
      firstName = first;
      lastName = last;
      socialSecurityNumber = ssn;
      this.birthDate = birthDate;
   } // end four-argument Employee constructor

   // set first name
   public void setFirstName( String first )
   {
      firstName = first;
   } // end method setFirstName

   // return first name
   public String getFirstName()
   {
      return firstName;
   } // end method getFirstName

   // set last name
   public void setLastName( String last )
   {
      lastName = last;
   } // end method setLastName

   // return last name
   public String getLastName()
   {
      return lastName;
   } // end method getLastName

   // set social security number
   public void setSocialSecurityNumber( String ssn )
   {
      socialSecurityNumber = ssn; // should validate
   } // end method setSocialSecurityNumber

   // return social security number
   public String getSocialSecurityNumber()
   {
      return socialSecurityNumber;
   } // end method getSocialSecurityNumber

   // set birth date
   public void setBirthDate( LocalDate birthDate )
   {
      this.birthDate = birthDate;
   } // end method setBirthDate

   // return birth date
   public LocalDate getBirthDate()
   {
      return birthDate;
   } // end method getBirthDate

   // set additional (atributo estático, compartido por todos los Employee)
   public static void setAdditional (double additional) {
	   Employee.additional = additional;
   }

   // return additional
   public static double getAdditional()
   {
      return additional;
   } // end method getAdditional

   // return String representation of Employee object
   public String toString()
   {
      return String.format( "%s %s\nsocial security number: %s", 
         getFirstName(), getLastName(), getSocialSecurityNumber() );
   } // end method toString

   // abstract method overridden by subclasses
   public abstract double earnings(); // no implementation here

   // calcula el sueldo a liquidar en la fecha "date": el sueldo base
   // (earnings(), invocado polimórficamente) más "additional" si el mes
   // de "date" coincide con el mes de nacimiento del empleado
   public double salary( LocalDate date )
   {
      double result = earnings(); // despacho polimórfico

      if ( birthDate != null && date != null &&
         date.getMonthValue() == birthDate.getMonthValue() )
         result += additional;

      return result;
   } // end method salary
} // end abstract class Employee