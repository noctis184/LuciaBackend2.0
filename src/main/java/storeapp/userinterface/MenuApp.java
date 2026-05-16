package storeapp.userinterface;

import storeapp.persistence.database.DataBaseConnectionMySql;
import storeapp.view.AdminView;
import storeapp.view.CategoryView;
import storeapp.view.CustomerView;
import storeapp.view.ProductView;

import java.util.Scanner;

public class MenuApp {

    Scanner sc = new Scanner(System.in);
    private final CustomerView customerView;
    private final AdminView adminView;
    private final ProductView productView;
    private final CategoryView categoryView;

    public MenuApp(CustomerView customerView, AdminView adminView, ProductView productView, CategoryView categoryView) {
        this.customerView = customerView;
        this.adminView = adminView;
        this.productView = productView;
        this.categoryView = categoryView;
    }

    public void showMainMenu() {

        System.out.println("Bienvenido a la tienda online");
        System.out.println("Presione 1 para iniciar la aplicacion");

        int init = sc.nextInt();
        sc.nextLine();

        while (init != 0) {

            DataBaseConnectionMySql.getInstance().getConnection();

            System.out.println("Selecione 1. Registrar Usuario 2. Iniciar Sesion 3. Salir");
            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    System.out.println("Registrar Usuario");
                    System.out.println("1. Cliente 2. Administrador");
                    int userType = sc.nextInt();
                    sc.nextLine();
                    if (userType == 1) {
                        customerView.createCustomer();
                    } else if (userType == 2) {
                        adminView.createAdmin();
                    } else {
                        System.out.println("Opcion no valida");
                    }
                    break;
                case 2:
                    System.out.println("Iniciar Sesion");
                    profileSelector("admin");
                    break;
                case 3:
                    System.out.println("Saliendo de la aplicacion");
                    init = 0;
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
        }
    }

    public void profileSelector(String profile) {
        if (profile.equals("admin")) {
            showMenuAdmin();
        } else if (profile.equals("customer")) {
            showMenuCustomer();
        }
    }

    public void showMenuAdmin() {

        while (true) {
            System.out.println("Menu Administrador");
            System.out.println("1. Gestionar Productos 2. Gestionar Categorias 3. Gestionar Clientes 4. Salir");
            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    productMenuAdmin();
                    break;
                case 2:
                    categoryMenuAdmin();
                    break;
                case 3:
                    customerMenuAdmin();
                    break;
                case 4:
                    System.out.println("Saliendo del menu de administrador");
                    return;
                default:
                    System.out.println("Opcion no valida");
            }
        }
    }

    public void showMenuCustomer() {

        System.out.println("Menu Cliente");
        while (true) {
            System.out.println("1. Crear mi perfil 2. Ver mi perfil por id 3. Modificar mi perfil");
            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    customerView.createCustomer();
                    break;
                case 2:
                    System.out.println("Ingrese su id");
                    int id = sc.nextInt();
                    customerView.getCustumerById(id);
                    break;
                case 3:
                    customerView.updateCustumer();
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
        }
    }

    public void customerMenuAdmin() {

        while (true) {
            System.out.println("1. Crear Perfil 2. Ver por id 3. Modificar 4. Ver todos 5. Eliminar 6. Salir");
            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    customerView.createCustomer();
                    break;
                case 2:
                    System.out.println("Ingrese el id");
                    int id = sc.nextInt();
                    customerView.getCustumerById(id);
                    break;
                case 3:
                    customerView.updateCustumer();
                    break;
                case 4:
                    adminView.getAllCustomers();
                    break;
                case 5:
                    customerView.deleteCustomer();
                    break;
                case 6:
                    System.out.println("Volviendo al menu anterior");
                    return;
                default:
                    System.out.println("Opcion no valida");
            }
        }
    }

    public void productMenuAdmin() {
        while (true) {
            System.out.println("1. Crear producto 2. Ver por Id 3. Modificar 4. Ver todos 5. Eliminar 6. Salir");
            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    productView.createProduct();
                    break;
                case 2:
                    productView.getProductById();
                    break;
                case 3:
                    productView.updateProduct();
                    break;
                case 4:
                    productView.getAllProducts();
                    break;
                case 5:
                    productView.deleteProduct();
                    break;
                case 6:
                    System.out.println("Volviendo al menu anterior");
                    return;
                default:
                    System.out.println("Opcion no valida");
            }
        }
    }

    public void categoryMenuAdmin() {
        while (true) {
            System.out.println("1. Ver todas 2. Modificar categoria 3. Salir");
            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    categoryView.getAllCategories();
                    break;
                case 2:
                    categoryView.updateCategory();
                    break;
                case 3:
                    System.out.println("Volviendo al menu anterior");
                    return;
                default:
                    System.out.println("Opcion no valida");
            }
        }
    }
}