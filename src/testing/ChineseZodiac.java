package testing;

public class ChineseZodiac {

    public static String obtenerSigno(int año) {
        String[] elementos = {"Madera", "Fuego", "Tierra", "Metal", "Agua"};
        String[] animales = {"Rata", "Buey", "Tigre", "Conejo", "Dragón", "Serpiente",
                "Caballo", "Oveja", "Mono", "Gallo", "Perro", "Cerdo"};

        int diferencia = año - 1984;
        while (diferencia < 0) {
            diferencia = diferencia + 60;
        }
        int indiceAnimal = diferencia % 12;
        int indiceElemento = (diferencia / 2) % 5;

        return elementos[indiceElemento] + " " + animales[indiceAnimal];
    }

    public static void main(String[] args) {
        System.out.println("1984: " + obtenerSigno(1984));
        System.out.println("2024: " + obtenerSigno(2024));
    }
}