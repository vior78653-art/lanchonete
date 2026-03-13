package model;

public class Pedido {
    private Cliente Cliente;
    private Hamburguer Hamburguer;

    public Pedido(model.Cliente cliente, model.Hamburguer hamburguer) {
        Cliente = cliente;
        Hamburguer = hamburguer;
    }

    public Cliente getCliente() {
        return Cliente;
    }

    public void setCliente(Cliente cliente) {
        Cliente = cliente;
    }

    public Hamburguer getHamburguer() {
        return Hamburguer;
    }

    public void setHamburguer(Hamburguer hamburguer) {
        Hamburguer = hamburguer;
    }
}

