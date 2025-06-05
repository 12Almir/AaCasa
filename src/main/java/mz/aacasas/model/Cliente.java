
package mz.aacasas.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Transient;

@Entity
public class Cliente extends Usuario {

    @Override
    @Transient
    public String getTipo() {
        return "CLIENTE";
    }
}
