package br.com.washryan.dao.jpa;

import br.com.washryan.dao.generic.jpa.IGenericJapDAO;
import br.com.washryan.domain.jpa.Persistente;

public interface IClienteJpaDAO<T extends Persistente> extends IGenericJapDAO<T, Long>{

}
