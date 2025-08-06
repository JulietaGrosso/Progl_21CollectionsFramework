package collections;

import model.Auto;
import model.enums.Marca;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class EjSets {

  public static void main(String[] args) {

    Auto auto1 = new Auto("Abc123", "Rojo", 2020, 14000, "Focus", Marca.FORD);
    Auto auto2= new Auto("efg456", "Gris", 2019, 15000, "Onix", Marca.CHEVROLET);
    Auto auto3 = new Auto("hi789l", "Blanco", 2021, 13000, "Sandero", Marca.RENAULT);
    Auto auto4 = new Auto("jkm332", "Negro", 2022, 17000, "Corolla", Marca.TOYOTA);
    Auto auto5 = new Auto("lem442", "Azul", 2024, 16000, "Yaris", Marca.TOYOTA);


    //creo set
    Set <Auto> setAutos= new HashSet<Auto>();

    //agrego elementos con metodo add
    setAutos.add(auto5);
    setAutos.add(auto1);
    setAutos.add(auto2);
    setAutos.add(auto2);
    setAutos.add(auto3);
    setAutos.add(auto4);
    setAutos.add(auto5);


    //recorro y muestro
    extracted("Recorro el set con for each", setAutos);


    System.out.println("Recorro el set con iterator");
    Iterator<Auto>it = setAutos.iterator();
    while (it.hasNext()){
      Auto a = it.next();
      System.out.println(a.toString());
    }

    //ver si contiene un elemento
    System.out.println("Está el Onix en la lista? " + setAutos.contains(auto2));


    setAutos.clear();
    System.out.println("Tamaño de set luego de clear " + setAutos.size());
    System.out.println("Está vacio el Set?" +  setAutos.isEmpty());
    extracted("--------------Recorro el set con for each luego de clear", setAutos);


  }

  private static void extracted(String s, Set<Auto> setAutos) {
  }

  private static void mostrarSet(String x, Set<Auto> setAutos) {
    System.out.println(x);
    for (Auto a : setAutos) {
      System.out.println(a.toString());
    }
  }
}
