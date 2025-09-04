package com.tatari.magiclamp.service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tatari.magiclamp.domain.Mutation;
import com.tatari.magiclamp.exception.InvalidInputException;

@Service
public class DuplicationServiceImpl implements DuplicationService {

	private static Logger LOGGER = LoggerFactory.getLogger(DuplicationServiceImpl.class);

	
	@Autowired
	public DuplicationServiceImpl() {}

	/**
	 * The rules for removal of duplicates are:
	 * A duplicate has the same patient, gene and consequence and either the same hgvsp or hgvsc.	 * 
	 * If one is a primary and the rest are not then keep the primary. 
	 * If there is more than one primary and one has an oncotree code and the rest don’t then keep the one with the code. 
	 * If there is more than one primary with an oncotree code then just keep the first one that is found. 
	 * If there no primaries, look at the rest and if and one has an oncotree code and the rest don’t then keep the one with the code.  
	 * If there is more than one non-primary with an oncotree code then just keep the first one that is found. 
	 * Only 8 entries in the json subset of v17.0 have empty hgvsp values and 2 have empty hgvsc. The logic cannot remove duplicates correctly 
	 * for these entries. These entries have consequence‘stop_retained_variant, 3_primeUTR_variant’ or ‘coding_sequence_variant, 3_primeUTR_variant’
	 * and are not currently searched for.
	 * @param comparator
	 * @return
	 * @throws InvalidInputException 
	 */
	@Override
	public List<Mutation> removeAndAnnotateDuplicates(List<Mutation> mutations, String comparator) throws InvalidInputException {
		
		System.out.println("In removeDuplicates parsing " +  mutations.size() + " mutations, using additional comparator " + comparator);
		//LinkedHashMap to preserve insertion order
		LinkedHashMap<String,Mutation> patientMutationMap = new LinkedHashMap<>();
		String key = null;
		List<Mutation> nonDuplicatedMutations = new ArrayList<>();
		for(Mutation mutation: mutations) {
	
			if(comparator.equals("hgvsp")) {
				key = mutation.getKeyForDuplicateRemovalMapBasedOnHgvsp();
			}
			else if(comparator.equals("hgvsc")) {
				key = mutation.getKeyForDuplicateRemovalMapBasedOnHgvsc();
			}
			else if(comparator.equals("none")) {
				key = mutation.getPatient();
			} else {
				throw new InvalidInputException("Comparator must be one of hgvsp, hgvsc or none.");
			}
			//If there is a need to process ‘stop_retained_variant, 3_primeUTR_variant’ or ‘coding_sequence_variant, 3_primeUTR_variant’ variants they will need a different comparator
			  
			 
			if(!patientMutationMap.containsKey(key)) {

				patientMutationMap.put(key, mutation);

			} else {
				
				//if(!patientMutationMap.get(key).getHgvsp().equals(mutation.getHgvsp())) {
				//	System.out.println("Key " + key + " " + patientMutationMap.get(key).getHgvsp() + " " + mutation.getHgvsp());
				//}
				//there is a duplicate entry
				patientMutationMap.get(key).setDuplicate(true);
				mutation.setDuplicate(true);
				//swap a non-primary for a primary
				if(!patientMutationMap.get(key).isPrimary() && mutation.isPrimary()) {

					//patientMutationMap.get(key).setCountable(false);
					patientMutationMap.replace(key, mutation);
				}
				//if both are primary or both are non-primary, swap one without an oncotree code for one with a code
				// or if they both dont have or both have oncotree codes and one is more recent (patient age is greater) then replace the entry
				else if ((patientMutationMap.get(key).isPrimary() && mutation.isPrimary()) || (!patientMutationMap.get(key).isPrimary() && !mutation.isPrimary())) {
					
					if(!patientMutationMap.get(key).hasOncotreeCode() && mutation.hasOncotreeCode()) {

						//patientMutationMap.get(key).setCountable(false);
						patientMutationMap.replace(key, mutation);
					}
					else if((!patientMutationMap.get(key).hasOncotreeCode() && !mutation.hasOncotreeCode()) || (patientMutationMap.get(key).hasOncotreeCode() && mutation.hasOncotreeCode())) {

						if(mutation.isMoreRecentThan(patientMutationMap.get(key))) {

							//patientMutationMap.get(key).setCountable(false);
							patientMutationMap.replace(key, mutation);
						}
					}	
				}				
			}			
		}	

		nonDuplicatedMutations.addAll(patientMutationMap.values());
		for(Mutation mutation: mutations) {
			
			if(nonDuplicatedMutations.contains(mutation)) {
				mutation.setCountable(true);
			}
		}
		//LOGGER.debug("In removeDuplicates returning {} unique mutations.", nonDuplicatedMutations.size());
		//System.out.println("Returning " + nonDuplicatedMutations.size() + " variants.");
		return nonDuplicatedMutations;
	}
	
	


}
