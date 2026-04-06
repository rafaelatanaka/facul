package com.tc.facul.Controller;


import com.tc.facul.Model.Cliente;
import com.tc.facul.Repository.ClienteRepository;
import com.tc.facul.Service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public List<Cliente> findall(){
        return  clienteService.findall();
    }

    @PostMapping
    public Cliente criarCliente(@RequestBody Cliente cliente){
        return clienteService.criarcliente(cliente);
    }






}
