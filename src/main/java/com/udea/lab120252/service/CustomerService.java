package com.udea.lab120252.service;

import com.udea.lab120252.DTO.CustomerDTO;
import com.udea.lab120252.entity.Customer;
import com.udea.lab120252.mapper.CustomerMapper;
import com.udea.lab120252.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerMapper  customerMapper;

    @Autowired
    public CustomerService(CustomerRepository customerRepository, CustomerMapper customerMapper) {
        this.customerRepository = customerRepository;
        this.customerMapper = customerMapper;
    }

    //Obtener la informacion de todos los clientes
    public List<CustomerDTO> getAllCustomers(){
        return customerRepository.findAll().stream()
                .map(customerMapper::toDTO).collect(Collectors.toList());
    }

    //Obtener el dato de un cliente por un ID
    public CustomerDTO getCustomerById(Long id){
        return customerRepository.findById(id).map(customerMapper::toDTO)
                .orElseThrow(()-> new RuntimeException("Cliente no encontrado"));
    }

    //Crer un nuevo cliente
    public CustomerDTO createCustomer(CustomerDTO customerDTO){
        Customer customer = customerMapper.toEntity(customerDTO);
        return customerMapper.toDTO(customerRepository.save(customer));
    }

}
