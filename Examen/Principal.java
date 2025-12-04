public class Principal {
    public static void main(String[] args) {

        GestorPedidos gestor = new GestorPedidos(10);

        PlatoComida p1 = new PlatoComida("007", "Hamburguesa", 18500, false);
        PlatoComida p2 = new PlatoComida("008", "Ensalada", 12000, true);

        Bebida b1 = new Bebida("010", "Jugo de naranja", 7000, 600);
        Bebida b2 = new Bebida("011", "Limonada", 6000, 600);

        gestor.agregarItem(p1);
        gestor.agregarItem(p2);
        gestor.agregarItem(b1);
        gestor.agregarItem(b2);

        double total = 0;

        for (int i = 0; i < gestor.getContador(); i++) {
            ItenMenu item = gestor.getListaItems()[i];
            System.out.println(item.obtenerDetalles());
            total += item.getPrecio();
        }

        System.out.println(" TOTAL A PAGAR: " + total);
    }
}
