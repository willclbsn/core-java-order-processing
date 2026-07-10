package ecommerce.model;

public class Client {
    private final String name;
    private final String cpf;
    private boolean isPremium;

    public Client(String name, String cpf, boolean isPremium) {
        this.name = name;
        this.cpf = cpf;
        this.isPremium = isPremium;
    }

    public String getName() {
        return name;
    }

    public String getCpf() {
        return cpf;
    }

    public boolean isPremium() {
        return isPremium;
    }

    public void setPremium(boolean premium) {
        isPremium = premium;
    }
}
