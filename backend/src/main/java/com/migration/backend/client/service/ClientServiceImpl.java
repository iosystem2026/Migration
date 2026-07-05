package com.migration.backend.client.service;

import com.migration.backend.client.domain.Client;
import com.migration.backend.client.mapper.ClientMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientServiceImpl implements ClientService {

    private final ClientMapper clientMapper;

    public ClientServiceImpl(ClientMapper clientMapper) {
        this.clientMapper = clientMapper;
    }

    @Override
    public List<Client> findAll() {
        return clientMapper.findAll();
    }

    @Override
    public Client findById(Long id) {
        return clientMapper.findById(id);
    }

    @Override
    public Client create(Client client) {
        clientMapper.insert(client);
        return client;
    }

    @Override
    public Client update(Long id, Client client) {
        client.setId(id);
        clientMapper.update(client);
        return client;
    }

    @Override
    public void delete(Long id) {
        clientMapper.deleteById(id);
    }
}
