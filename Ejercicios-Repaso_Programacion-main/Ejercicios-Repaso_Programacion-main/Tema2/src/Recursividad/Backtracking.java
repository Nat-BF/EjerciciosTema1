package Recursividad;

import java.util.ArrayList;
import java.util.List;

public class Backtracking {
	//LISTA- recuento de soluciones obtenidas. Método recursivo no tiene memoria de lo que ha ocurrido antes.
	
	//dar todas las posibles combinaciones de numeros de un array que suman un cierto numero. Ej, {1,2,3}, suma 4
	public static void backtracking(int []arr, int objetivo, int acumulado, List<Integer> solucion) {
		if(acumulado == objetivo) {
			System.out.println(solucion);
			return;
		}
		if(acumulado > objetivo) { //te pasas de suma
			return;
		}
		for(int i : arr) {//iterar array. i = valor del array
			//Probar
			solucion.add(i);
			//Explorar
			backtracking(arr, objetivo, acumulado + i, solucion); //añadir nueva solucion teniendo en cuenta que ya has sumado un num previo del array
			//Volver
			solucion.remove(solucion.size()-1); //eliminar ultima posicion xq vamos hacia atrás. Con recursividad si una solucion funciona no llega a este paso
		}
	}
	
	public static void main(String[] args) {
		backtracking(new int[] {1,2,3} , 4, 0, new ArrayList<>());
	}
}
//PASOS DE BACKTRACKING
	//1- Pruebo
	//2- Exploro
	//3- Vuelvo