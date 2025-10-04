package murach.data;

import jakarta.servlet.ServletContext;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

import murach.business.Product;

public class ProductIO {

    /** Đọc toàn bộ danh sách sản phẩm từ /WEB-INF/products.txt */
    public static ArrayList<Product> getProducts(ServletContext sc) throws IOException {
        ArrayList<Product> list = new ArrayList<>();

        // Đọc file trong WEB-INF bằng classpath stream (khỏi lo đường dẫn hệ điều hành)
        try (InputStream in = sc.getResourceAsStream("/WEB-INF/products.txt");
             BufferedReader br = new BufferedReader(new InputStreamReader(in, "UTF-8"))) {

            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue; // bỏ dòng trống / comment

                // Mỗi dòng: code|description|price
                String[] parts = line.split("\\|");
                if (parts.length >= 3) {
                    Product p = new Product();
                    p.setCode(parts[0]);
                    p.setDescription(parts[1]);
                    p.setPrice(Double.parseDouble(parts[2]));
                    list.add(p);
                }
            }
        }
        return list;
    }

    /** Tìm sản phẩm theo code */
    public static Product getProduct(String code, ServletContext sc) throws IOException {
        for (Product p : getProducts(sc)) {
            if (p.getCode().equalsIgnoreCase(code)) {
                return p;
            }
        }
        return null;
    }
}
