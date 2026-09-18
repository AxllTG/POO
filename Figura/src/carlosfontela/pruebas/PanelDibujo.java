package carlosfontela.pruebas;

// Fig. 8.19: PanelDibujo.java
// Programa que utiliza la clase MiLinea
// para dibujar líneas al azar.
import java.awt.Color;
import java.awt.Graphics;

import javax.swing.JPanel;

import carlosfontela.geometria.Elipse;
import carlosfontela.geometria.Figura;
import carlosfontela.geometria.FiguraCompuesta;
import carlosfontela.geometria.Poligono;
import carlosfontela.geometria.Punto;

public class PanelDibujo extends JPanel {

	private Elipse elipseGirada, elipseCentrada, circulo;
	private Poligono triangulo, cuadrado, rectangulo;
	private FiguraCompuesta fc;

	public PanelDibujo() {

	}

	public void paintComponent(Graphics g) {
		super.paintComponent(g);

		// elipse con radios 2 y 1, girada 90º y con centro en 3;3
		elipseGirada = new Elipse(20, 10, new Punto(30, 30), Math.PI / 2, Color.red);

		// elipse con radios 3 y 2, sin girar y con centro en 0;0
		elipseCentrada = new Elipse(30, 20, Color.green);

		// círculo con centro en 0;0:
		circulo = new Elipse(20, 20, Color.blue);
		circulo.trasladar(50, 50);

		// triángulo rectángulo:
		Punto[] t = { new Punto(30, 30), new Punto(30, 60), new Punto(70, 30) };
		triangulo = new Poligono(t, Color.black);
		triangulo.trasladar(10, 10);

		// cuadrado:
		Punto[] c = { new Punto(0, 0), new Punto(0, 30), new Punto(30, 30), new Punto(30, 0) };
		cuadrado = new Poligono(c, Color.black);
		cuadrado.trasladar(70, 70);

		// rectángulo:
		Punto[] r = { new Punto(0, 0), new Punto(0, 30), new Punto(50, 30), new Punto(50, 0) };
		rectangulo = new Poligono(r, Color.black);

		elipseGirada.dibujar(g);
		elipseCentrada.dibujar(g);
		circulo.dibujar(g);

		// figura compuesta:
		Figura[] f = { triangulo, cuadrado, rectangulo };
		fc = new FiguraCompuesta(f);
		fc.trasladar(100, 100);
		fc.dibujar(g);
	}
}
