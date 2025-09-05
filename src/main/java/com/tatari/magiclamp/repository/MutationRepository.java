package com.tatari.magiclamp.repository;


import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.tatari.magiclamp.domain.Mutation;


public interface MutationRepository extends MongoRepository<Mutation, String> {

	public List<Mutation> findByVariantClassificationInAndGeneAndHgvscOrderByPatient(List<String> consequences, String gene, String hgvsc);
	public List<Mutation> findByVariantClassificationInAndGeneAndHgvspOrderByPatient(List<String> consequences, String gene, String hgvsp);
	public List<Mutation> findByGeneAndHgvscOrderByPatient(String gene, String hgvsc);
	public List<Mutation> findByGeneAndHgvspOrderByPatient(String gene, String hgvsp);	
	public List<Mutation> findByVariantClassificationInAndGeneAndHgvspCodonGreaterThanEqualOrderByProtposAscPatientAsc(List<String> consequences, String gene, Integer protoposStart);
	public List<Mutation> findByVariantClassificationInAndGeneOrderByProtposAscPatientAsc(List<String> consequences, String gene);
	public List<Mutation> findByGeneOrderByProtposAscPatientAsc(String gene);
}
