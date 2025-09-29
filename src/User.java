class User {

    // campi privati

    private String nome;
    private int età;

    //costruttore con parametri
    public User(String nome, int età) {
        this.nome = nome;
        this.età = età;

    }

    //getter per nome
    public String getNome() {
        return nome;

    }

    //setter per nome
    public void setNome(String nome) {
        this.nome = nome;

    }

    //getter per età
    public int getEtà() {
        return età;

    }

    //setter per età
    public void setEtà(int eta) {
        this.età = età;

    }

    //metodo per stampare le info
    public void stampaInfo() {
        System.out.println("Nome: " + nome + ",Età: " + età);
    }
}
