
/**
 *
 * @author Jorge
 */
public class Dron {

    // atributos de la clase dron
    int altura;
    int bateria;
    boolean enVuelo;

    // constructores
    Dron() {
        altura = 0;
        bateria = 100;
        enVuelo = false;
    }

    Dron(int altura, int bateria, boolean enVuelo) {
        this.altura = altura;
        this.bateria = bateria;
        this.enVuelo = enVuelo;
    }

    // ahora vamos a crear los metodos de la clase
    // en este caso despegar, subir, bajar y aterrizar

    int subir() {
        if (bateria > 0 && enVuelo) {
            if (altura + 10 <= 120) {
                altura = altura + 10;
            } else {
                altura = 120;
            }
            bateria = bateria - 5;
        }
        return altura;
    }

    int bajar() {
        if (enVuelo) {
            if (altura - 10 >= 0) {
                altura = altura - 10;
            } else {
                altura = 0;
            }
        }
        return altura;
    }

    boolean despegar() {
        if (bateria >= 10) {
            enVuelo = true;
            altura = 5;
        }
        return enVuelo;
    }

    void mostrarEstado() {
        System.out.println("DRON -> Altura: " + altura + " m | Batería: " + bateria + "% | En vuelo: " + enVuelo);
    }
    
    //esto es un cambio porque antes añadi mostrar estado sin querer

}
