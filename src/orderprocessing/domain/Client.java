package orderprocessing.domain;

import java.util.Objects;

public record Client(String name, Cpf cpf, CustomerTier tier) {

    public Client {
        name = Validation.requireText(name, "name");
        Objects.requireNonNull(cpf, "cpf must not be null");
        Objects.requireNonNull(tier, "tier must not be null");
    }

    public boolean isPremium() {
        return tier == CustomerTier.PREMIUM;
    }
}
