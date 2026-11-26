package com.test.srj.respository;

import java.util.List;

import com.test.srj.model.Client;

public interface IClientRepository {
	
  public List<Client> findAll(); 
  public int  save(Client client);
  public int  delete(Integer id);
  
}
