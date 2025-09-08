package br.com.washryan.dao.jpa;

import br.com.washryan.dao.generic.jpa.GenericJpaDB1DAO;
import br.com.washryan.domain.jpa.ClienteJpa;

public class ClienteJpaDAO extends GenericJpaDB1DAO<ClienteJpa, Long> implements IClienteJpaDAO<ClienteJpa> {

	public ClienteJpaDAO() {
		super(ClienteJpa.class);
	}

}
