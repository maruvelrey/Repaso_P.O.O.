package service;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class Producto {
    private String sku;

    public Producto( String sku ) {
        this.sku = sku;
    }

    public Producto() {
        this("");
    }
}
