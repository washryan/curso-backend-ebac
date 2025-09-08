package br.com.washryan.dao.jpa;

import br.com.washryan.dao.generic.jpa.GenericJpaDB3DAO;
import br.com.washryan.domain.jpa.ClienteJpa2;

public class ClienteJpaDB3DAO extends GenericJpaDB3DAO<ClienteJpa2, Long> implements IClienteJpaDAO<ClienteJpa2> {

	public ClienteJpaDB3DAO() {
		super(ClienteJpa2.class);
	}

}
