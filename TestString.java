public class TestString {
    public static void main(String[] args) {
        String ville = "Mahdia";
        String activite = "Visite guidée";
        String texte = "Java et la POO";
        System.out.println("1. Longueur : " + ville.length());
        System.out.println("2. Premier caractère : " + ville.charAt(0));
        System.out.println("3. Trois premiers : " + ville.substring(0, 3));
        System.out.println("4. Concaténation : " + ville + " - " + activite);
        System.out.println("5. ville égale à activite ? " + ville.equals(activite));
        int nombre = 25;
        String s = String.valueOf(nombre);
        System.out.println("6. Nombre en String : " + s);
        String annee = "2026";
        int n = Integer.parseInt(annee);
        System.out.println("7. Chaîne en entier : " + n);
        System.out.println("8. Majuscules : " + ville.toUpperCase());
        String copie = ville;
        System.out.println("9. Copie : " + copie);
    }
}