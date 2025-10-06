import com.mycompany.figura.Figura;
public class Triangulo extends Figura {
  private double altura;
private double base;
public Triangulo(double altura, double base){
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
      System.out.println("El area de l triangulo es: "+(getAltura()*getBase())/2);
}
}
