package br.com.washryan.dao.jpa;

import br.com.washryan.dao.generic.jpa.GenericJpaDB1DAO;
import br.com.washryan.domain.jpa.ProdutoJpa;

public class ProdutoJpaDAO extends GenericJpaDB1DAO<ProdutoJpa, Long> implements IProdutoJpaDAO {

	public ProdutoJpaDAO() {
		super(ProdutoJpa.class);
	}

}
