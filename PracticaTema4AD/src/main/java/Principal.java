import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Principal {
    public static void main(String[] args) {
        // 1. Cargamos el contexto de Spring desde el archivo XML
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
        
        // 2. Cogemos el Bean "miCasa" configurado en el XML
        Casa miCasa = (Casa) context.getBean("miCasa");
        
        // 3. Mostramos el resultado por consola
       
        System.out.println(miCasa.toString());
        
    }
}