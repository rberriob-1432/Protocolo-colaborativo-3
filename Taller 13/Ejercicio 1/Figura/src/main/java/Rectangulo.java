
import com.mycompany.figura.Figura;
public class Rectangulo extends Figura{
    private double altura;
    private double base;
    public Rectangulo(double altura, double base){
        this.altura=altura;
        this.base=base;
    }
    public double getAltura(){
        return altura;
    }
    public double getBase(){
        return base;
    }
    @Override
    public void calcularArea(){
        System.out.println("El area es igual a: "+(getAltura()*getBase()));
    }
}
