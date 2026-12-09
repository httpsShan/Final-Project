package FunctionsProduct;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class ProductFile {

    
    public static void save(ProductList products) {
        try (FileWriter out = new FileWriter("Products.txt")) {
            for (int i = 0; i < products.size(); i++) {
                Product p = products.get(i);
                out.write(p.getName() + "|" + p.getPrice() + "|" + p.getStock() + "|" + p.getQty() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error File.");
        }
    }

   
    public static void load(ProductList products) {
        try (Scanner in = new Scanner(new File("Products.txt"))) {
            while (in.hasNextLine()) {
                String[] a = in.nextLine().split("\\|");
                Product p = new Product(a[0], Double.parseDouble(a[1]));
                p.setStock(Integer.parseInt(a[2]));
                p.setQty(Integer.parseInt(a[3]));
                products.add(p);
            }
        } catch (Exception e) {
            
        }
    }
}
