package br.com.washryan.dao.jpa;

import br.com.washryan.dao.generic.jpa.GenericJpaDB2DAO;
import br.com.washryan.domain.jpa.ClienteJpa;

public class ClienteJpaDB2DAO extends GenericJpaDB2DAO<ClienteJpa, Long> implements IClienteJpaDAO<ClienteJpa> {

	public ClienteJpaDB2DAO() {
		super(ClienteJpa.class);
	}

}
