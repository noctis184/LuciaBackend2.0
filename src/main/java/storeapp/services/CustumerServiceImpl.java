package storeapp.services;

import storeapp.domain.Customer;
import storeapp.services.input.CustumerService;
import storeapp.services.outputport.CustomerPersistencePort;
import storeapp.utils.CustomerFormValidation;

import java.util.Optional;
import java.util.Scanner;

public class CustumerServiceImpl implements CustumerService {

    Scanner sc = new Scanner(System.in);

    private final CustomerPersistencePort customerRepository;

    public CustumerServiceImpl(CustomerPersistencePort customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public Customer createCustomer() {

        Customer customer = new Customer();

        int id;
        do {
            id = CustomerFormValidation.validateInt("Ingrese el id del cliente");
            if (customerRepository.existsById(id)) {
                System.out.println("El cliente con id " + id + " ya existe, intente con otro.");
            }
        } while (customerRepository.existsById(id));

        customer.setId(id);
        customer.setName(CustomerFormValidation.validateString("Ingrese el nombre del cliente"));
        customer.setLastName(CustomerFormValidation.validateString("Ingrese el apellido"));
        customer.setEmail(CustomerFormValidation.validateString("Ingrese el email"));
        customer.setPassword(CustomerFormValidation.validateString("Ingrese el password"));

        System.out.println("Estado Cliente");
        customer.setStatus(CustomerStateSelector.selectCustomerState());

        customer.setQuote(CustomerFormValidation.validatePositiveDouble("Ingrese el cupo"));

        System.out.println("Tipo de Cliente");
        customer.setCustomerType(CustomerTypeSelector.selectTypeCustomer());

        Customer saved = customerRepository.saveCustomer(customer);

        if (saved != null) {
            System.out.println("Cliente creado exitosamente!");
        }

        return saved;
    }

    @Override
    public Customer getCustomerById(int id) {
        return customerRepository.findCustomerById(id);
    }

    @Override
    public Optional<Customer> getCustomerByEmail(String email) {
        return Optional.empty();
    }

    @Override
    public Customer updateCustomer(int id) {

        Customer customer = customerRepository.findCustomerById(id);

        if (customer != null && customer.getId() == id) {

            System.out.println("Actualizar 1. id 2. Nombre 3. Apellido 4. Correo 5. Contraseña");
            int option = CustomerFormValidation.validateInt("Opcion");

            switch (option) {
                case 1:
                    customer.setId(CustomerFormValidation.validateInt("Actualizar id"));
                    break;
                case 2:
                    customer.setName(CustomerFormValidation.validateString("Actualizar nombre"));
                    break;
                case 3:
                    customer.setLastName(CustomerFormValidation.validateString("Actualizar Apellido"));
                    break;
                case 4:
                    customer.setEmail(CustomerFormValidation.validateString("Actualizar Email"));
                    break;
                case 5:
                    customer.setPassword(CustomerFormValidation.validateString("Actualizar contraseña"));
                    break;
                default:
                    System.out.println("Seleccione una opcion");
                    break;
            }

            customerRepository.updateCustomer(customer);
        } else {
            System.out.println("Cliente no encontrado");
        }

        return customer;
    }

    @Override
    public void deleteCustomer(int id) {
        customerRepository.deleteCustomer(id);
    }
}
