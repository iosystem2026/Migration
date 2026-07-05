package com.migration.backend.client.mapper;

import com.migration.backend.client.domain.Client;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ClientMapper {
    List<Client> findAll();
    Client findById(Long id);
    int insert(Client client);
    int update(Client client);
    int deleteById(Long id);
}
