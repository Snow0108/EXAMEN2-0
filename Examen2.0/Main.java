public class Main {
    public static void main(String[] args) {
        
        GestorReservas gestor = new GestorReservas(4);
       
        SalaTradicional st1 = new SalaTradicional("T001", "Matrix", 15000, 120);
        SalaTradicional st2 = new SalaTradicional("T002", "Titanic", 18000, 195);
        
        Sala3D s3d1 = new Sala3D("3D001", "Avatar", 25000, 5000);
        Sala3D s3d2 = new Sala3D("3D002", "Avengers", 22000, 4000);
     
        gestor.agregarReserva(st1);
        gestor.agregarReserva(st2);
        gestor.agregarReserva(s3d1);
        gestor.agregarReserva(s3d2);

        gestor.mostrarReservas();
    }
}