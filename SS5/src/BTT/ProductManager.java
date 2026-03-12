package BTT;

import java.util.*;
import java.util.stream.Collectors;

public class ProductManager {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product p) throws InvalidProductException{
        if(products.stream().allMatch(prod -> prod.getId() == p.getId())){
            throw new InvalidProductException("ID đã tồn tại");
        }
    }

    public void displayProducts(){
        System.out.println(   System.out.printf("%-5s %-15s %-10s %-10s %-10s\n",
                "ID", "Name", "Price", "Quantity", "Category") );
        products.forEach(System.out::println);
    }

    public void updateQuantity(int id, int newQuantity) throws InvalidProductException{
        Optional<Product> opt = products.stream().filter(prod -> prod.getId() == id).findFirst();
        if(opt.isPresent()){
            opt.get().setQuantity(newQuantity);
        }else {
            throw new InvalidProductException("Không tim thấy sản phầm");
        }

    }

    public void removeProduct(){
        products = products.stream().filter(p -> p.getQuantity() > 0).collect(Collectors.toList());
    }

}
