public class CalculoMedia9 {
    public static void main(String[] args) {
        Double n1 = 10.0;
        Double n2 = 9.5;
        Double n3 = 9.0;
        Double media = (n1+n2+n3)/3;
        System.out.println("A média final é: "+media);
        if (media>= 7.0){
            System.out.println("Aprovado!");
        } else {
            System.out.println("Reprovado!");
        }
    }
}