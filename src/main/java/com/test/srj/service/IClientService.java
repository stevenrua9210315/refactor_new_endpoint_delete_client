package com.test.srj.service;

import java.util.List;
import com.test.srj.model.dtos.ClientDto;

public interface IClientService {
	public List<ClientDto> findAll();
	public int  save(ClientDto client);
	public int  delete(Integer id);
}
