public class Main {
    public static void main(String[] args) {

        //Primo oggetto con valori di default
        User user1 = new User("Mario", 30);
        user1.stampaInfo();

        User user2 = new User("Default", 12);
        //Modifica della informazioni

        user2.setNome("Luca");
        user2.setEtà(25);
        user2.stampaInfo();
    }
}