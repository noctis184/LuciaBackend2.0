package storeapp.config;

import storeapp.domain.Admin;
import storeapp.persistence.database.DataBaseConnectionMySql;
import storeapp.persistence.repository.CustomerRepositoryAdapterMySql;
import storeapp.persistence.repository.CustomerRepositoryArray;
import storeapp.repository.CategoryRepository;
import storeapp.repository.ProductRepository;
import storeapp.services.AdminServiceImpl;
import storeapp.services.input.CustumerService;
import storeapp.services.CustumerServiceImpl;
import storeapp.services.outputport.CustomerPersistencePort;
import storeapp.services.ProductService;
import storeapp.services.ProductServiceImpl;
import storeapp.userinterface.MenuApp;
import storeapp.view.AdminView;
import storeapp.view.CategoryView;
import storeapp.view.CustomerView;
import storeapp.view.ProductView;

import java.sql.Connection;

public class Config {

    public static MenuApp createMenuApp() {

        Admin admin = new Admin();

        // Repositorio en arreglo (en memoria)
        CustomerPersistencePort customerRepositoryArray = new CustomerRepositoryArray();

        // Conexión y repositorio MySQL
        Connection connection = DataBaseConnectionMySql.getInstance().getConnection();
        CustomerPersistencePort custumerRepositoryDB = new CustomerRepositoryAdapterMySql(connection);

        // ⬇️ Aquí decides cuál usar — ahora usamos MySQL
        CustumerService customerService = new CustumerServiceImpl(custumerRepositoryDB);
        CustomerView customerView = new CustomerView(customerService);

        AdminServiceImpl adminService = new AdminServiceImpl(admin, custumerRepositoryDB);
        AdminView adminView = new AdminView(adminService, admin);

        // Productos y Categorías sin cambios
        CategoryRepository categoryRepository = new CategoryRepository();
        CategoryView categoryView = new CategoryView(categoryRepository);

        ProductRepository productRepository = new ProductRepository();
        ProductService productService = new ProductServiceImpl(productRepository);
        ProductView productView = new ProductView(productService, categoryRepository);

        return new MenuApp(customerView, adminView, productView, categoryView);
    }
}