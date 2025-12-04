public class GestorPedidos {

    private ItenMenu[] listaItems;
    private int contador;

    public GestorPedidos(int capacidad) {
        listaItems = new ItenMenu[capacidad];
        contador = 0;
    }

    public void agregarItem(ItenMenu item) {
        if (contador < listaItems.length) {
            listaItems[contador] = item;
            contador++;
        } else {
            System.out.println("El pedido está lleno.");
        }
    }

    public ItenMenu[] getListaItems() {
        return listaItems;
    }

    public int getContador() {
        return contador;
    }
}
