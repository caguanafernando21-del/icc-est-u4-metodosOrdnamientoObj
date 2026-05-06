import controllers.PersonController;
import models.Person;

public class App {
    public static void main(String[] args) throws Exception {
        Person[] personas = {
            new Person("Juan", 20,new int[]{10,15,20}),
            new Person("Maria", 18,new int[]{15,15,20}),
            new Person("Pedro", 25,new int[]{20,15,20}),
            new Person("Ana", 25,new int[]{20,20,20}),
            new Person("Jorge", 15,new int[]{10,10,20}),

        };
        // imprimimos
        //instanciamos
        //ordenamos por edad
        //imprimimos
        
        System.out.println("----Principal----");
        for (Person person : personas){
            System.out.println(person);
        }
        System.out.println("------Edades------");

        PersonController pcontroller = new PersonController();
        pcontroller.sortPeopleByAge(personas);
        for (Person person : personas){
            System.out.println(person);
        }
        System.out.println("-----Nombres------");

        PersonController personaControllerN = new PersonController();
        personaControllerN.sortPeopleByName(personas); 
         for (Person person : personas){
            System.out.println(person);
        }

        System.out.println("-----Promedio-----");
        PersonController personaControllerAvg = new PersonController();
        personaControllerAvg.sortPeopleByAvr(personas); 
         for (Person person : personas){
            System.out.println(person);
        }


    }
}
