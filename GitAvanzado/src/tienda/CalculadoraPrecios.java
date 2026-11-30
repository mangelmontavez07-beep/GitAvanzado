package tienda;

public class CalculadoraPrecios {

	public static double calcularIVA(double precio) {
		return precio * 0.21;
	}

	public static double calcularPrecioFinal(double precio) {
		return precio + calcularIVA(precio);
	}

	public static double aplicarDescuento(double precio, double porcentaje) {
		return precio - (precio * porcentaje / 100);
	}

	public static double calcularTotalCompra(double precioUnitario, int cantidad) {
		return precioUnitario * cantidad;
	}
	
    public static void mostrarBienvenida() {
        System.out.println("Bienvenido a nuestra tienda");
    }
    
    public static double calcularGastosEnvio(double importe) {
        if (importe >= 50) {
            return 0.0;
        }
        return 5.0;
    }
    
	public static void main(String[] args) {
		double precio = 100;
		System.out.println("Precio base: " + precio);
		System.out.println("IVA: " + calcularIVA(precio));
		System.out.println("Precio final: " + calcularPrecioFinal(precio));
		System.out.println("Precio con descuento: " + aplicarDescuento(precio, 10));
		System.out.println("Total compra: " + calcularTotalCompra(25, 4));
		System.out.println("Envío compra 30: " + calcularGastosEnvio(30));
		System.out.println("Envío compra 50: " + calcularGastosEnvio(50));
		System.out.println("Envío compra 100: " + calcularGastosEnvio(100));
	}
}
