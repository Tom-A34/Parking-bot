
public class Main {

    public static void main(String[] args) {
        int length = 180;                       //longueur de la voiture
        int width = 120;                        //largeur de la voiture
        int surface =  length * width;          //longueur multiplier par la largeur
        int perimetrer = (length + width) * 2;  //Périmètre de la voiture
        int difference = length - width;        //longueur - largeur
        float ratio = (float) width / length;            //ration de la largeur sur la longueur

        System.out.println("La surface de votre voiture est de: "+ surface);
        System.out.println("Le périmètre de la voiture est de : "+ perimetrer);
        System.out.println("Le delta entre la longueur et la largeur est de : " + difference);
        System.out.println("Le ratio entre la largeur et la longueur est de : " + ratio);
 
    }
}
