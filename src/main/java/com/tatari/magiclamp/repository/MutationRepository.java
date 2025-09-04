package com.tatari.magiclamp.repository;


import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.tatari.magiclamp.domain.Mutation;


public interface MutationRepository extends MongoRepository<Mutation, String> {

	//public List<Mutation> findByConsequenceInAndGeneOrderByPatient(List<String> consequences, String gene);
	public List<Mutation> findByVariantClassificationInAndGeneAndHgvscOrderByPatient(List<String> consequences, String gene, String hgvsc);
	public List<Mutation> findByVariantClassificationInAndGeneAndHgvspOrderByPatient(List<String> consequences, String gene, String hgvsp);
	public List<Mutation> findByGeneAndHgvscOrderByPatient(String gene, String hgvsc);
	public List<Mutation> findByGeneAndHgvspOrderByPatient(String gene, String hgvsp);	
	
	public List<Mutation> findByVariantClassificationInAndGeneAndHgvspCodonGreaterThanEqualOrderByProtposAscPatientAsc(List<String> consequences, String gene, Integer protoposStart);
	
	
	//public List<Mutation> findByVariantClassificationInAndGeneAndProtposOrderByPatient(List<String> consequences, String gene, Integer protopos);
	//public List<Mutation> findByConsequenceInAndGeneAndProtposBetweenOrGeneAndProtposUpperBetweenOrderByProtposAscPatientAsc(List<String> consequences, String gene, Integer protoposStart, Integer protoposEnd, String geneRepeat, Integer protoposUpperStart, Integer protoposUpperEnd);
	//public List<Mutation> findByVariantClassificationInAndGeneAndProtposGreaterThanEqualOrderByProtposAscPatientAsc(List<String> consequences, String gene, Integer protoposStart);
	public List<Mutation> findByVariantClassificationInAndGeneOrderByProtposAscPatientAsc(List<String> consequences, String gene);
	
	//public List<Mutation> findByGeneAndProtposLessThanOrderByProtposAscPatientAsc(String gene, Integer protoposEnd);
	//public List<Mutation> findByGeneAndProtposGreaterThanOrderByProtposAscPatientAsc(String gene, Integer protoposStart);
	//public List<Mutation> findByGeneAndProtposBetweenOrderByProtposAscPatientAsc(String gene, Integer protoposStart, Integer protoposEnd);
	public List<Mutation> findByGeneOrderByProtposAscPatientAsc(String gene);
	
	//public List<Mutation> findByConsequenceContainingAndGeneAndProtposOrderByPatient(String consequence, String gene, Integer protopos);
	//public List<Mutation> findByVariantClassificationInAndGeneAndProtposBetweenOrderByProtposAscPatientAsc(List<String> consequences, String gene, Integer protoposStart, Integer protoposEnd);
	//public List<Mutation> findByConsequenceContainingAndGeneAndProtposGreaterThanEqualOrderByProtposAscPatientAsc(String consequence, String gene, Integer protoposStart);
	
	//public List<Mutation> findByGeneAndProtposBetweenOrderByProtpos(String gene, Integer protopos, Integer protoposEnd);
	//public List<Mutation> findByConsequenceContainingAndGeneOrderByProtpos(String consequence, String gene);
	//public List<Mutation> findByGeneOrderByProtpos(String gene);

}
