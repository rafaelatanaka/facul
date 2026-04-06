package com.tc.facul.Service;


import com.tc.facul.Model.Cliente;
import com.tc.facul.Repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public List<Cliente> findall(){
        return clienteRepository.findAll();
    }

    public Cliente criarcliente(Cliente cliente){
        return clienteRepository.save(cliente);
    }

}
