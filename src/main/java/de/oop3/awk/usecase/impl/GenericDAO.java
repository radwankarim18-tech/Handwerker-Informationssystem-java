package de.oop3.awk.usecase.impl;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import jakarta.persistence.criteria.CriteriaQuery;

public abstract class GenericDAO<T> {

	private final static String UNIT_NAME = "HA1_OOP3";

	private static EntityManagerFactory emf = Persistence.createEntityManagerFactory(UNIT_NAME);
	protected static EntityManager em = emf.createEntityManager();
	protected static EntityTransaction tr = em.getTransaction();

	private Class<T> entityClass;

	public GenericDAO() {
	}

	public GenericDAO(Class<T> entityClass) {
		this.entityClass = entityClass;

	}

	public void save(T entity) {
		tr.begin();
		em.persist(entity);
		tr.commit();
	}

	public T update(T entity) {
		T ret;
		tr.begin();
		ret = em.merge(entity);
		tr.commit();
		return ret;
	}

	// id ist Object und nicht int, da getReference Class<T> UND Object annimmt,
	// somit ist es flexibler als nur int oder String usw.
	protected boolean delete(Object id, Class<T> classe) {
		try {
			T entityToBeRemoved = em.getReference(classe, id);
			tr.begin();
			em.remove(entityToBeRemoved);
			tr.commit();
			return true;
		} catch (Exception e) {
			System.out.println("Fehler beim Loeschen der Id: " + id.toString());
			return false;
		}
	}

	public T find(Object entityId) {
		return em.find(entityClass, entityId);
	}

	// CriteriaQuery ist andere Art als:
	// String query = "SELECT e from " + entityClass.getSimpleName();
	// Query q = em.createQuery(query);
	// List<T> liste = q.getResultList(); --> Beide Wege sind gleich.
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public List<T> findAll() {
		CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
		cq.select(cq.from(entityClass));
		return em.createQuery(cq).getResultList();
	}

	@SuppressWarnings("unchecked")
	protected T findOneResult(String namedQuery, Map<String, Object> parameters) {
		T result = null;
		try {
			Query query = em.createNamedQuery(namedQuery);
			if (parameters != null && !parameters.isEmpty()) {
				populateQueryParameters(query, parameters);
			}

			// getSingleResult() damit man nur 1 Objekt bekommt, wenn 0 oder mehr als 1,
			// dann Exception und return null;
			result = (T) query.getSingleResult();

		} catch (Exception e) {
			System.out.println("Fehler bei der Query: " + e.getMessage());
			e.printStackTrace();
		}

		return result;
	}

	@SuppressWarnings("unchecked")
	protected List<T> findListResult(String namedQuery, Map<String, Object> parameters) {
		List<T> result = null;
		try {
			Query query = em.createNamedQuery(namedQuery);
			if (parameters != null && !parameters.isEmpty()) {
				populateQueryParameters(query, parameters);
			}

			// anders als getSingleResult() will man hier 1 oder mehrere Objekte
			// wenn nichts, dann return null;
			result = (List<T>) query.getResultList();
		} catch (Exception e) {
			System.out.println("Fehler bei der Query: " + e.getMessage());
		}
		return result;
	}

	// iteriert über map von findListResult() und gibt Key und Value -->
	// findListResult() kann damit arbeiten
	private void populateQueryParameters(Query query, Map<String, Object> parameters) {
		for (Entry<String, Object> entry : parameters.entrySet()) {
			query.setParameter(entry.getKey(), entry.getValue());
		}
	}

}
