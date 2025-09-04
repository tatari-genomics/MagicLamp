package com.tatari.magiclamp.controller.mvc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.tatari.magiclamp.domain.Mutation;
import com.tatari.magiclamp.exception.InvalidInputException;
import com.tatari.magiclamp.report.MutationReport;
import com.tatari.magiclamp.repository.MutationRepository;
import com.tatari.magiclamp.service.DuplicationService;
import com.tatari.magiclamp.service.MutationService;
import com.tatari.magiclamp.view.ExcelGenieView;

import jakarta.validation.Valid;



@Controller
@SessionAttributes({ "querySpecification", "mutations", "mutationsWithoutDuplications", "rawCount", "filteredCount", "mutationReport" })
public class QueryController {
	
	private static Logger LOGGER = LoggerFactory.getLogger(QueryController.class);
	private static final String VIEW_QUERY_FORM = "query";
	private static final String VIEW_RESULTS = "results";

	@Autowired MutationRepository mutationRepository;
	@Autowired MutationService mutationService;
	//@Autowired QueryVariantClassificationService queryConsequenceService;
	@Autowired DuplicationService duplicationService;
	
	/**
	 * This renders empty strings as NULL, thus empty fields submit NULL and so there is no need to check for empty or blank search strings
	 * @param binder
	 */
	@InitBinder
	public void initBinder(WebDataBinder binder) {

		binder.registerCustomEditor(String.class, new StringTrimmerEditor(true));
	}

    
    @RequestMapping(value = "/query", method = RequestMethod.GET)
    public String showSearchForm(Map<String, Object> model) {
   	
    	LOGGER.debug("showSearchForm.....");
        model.put("querySpecification", new QuerySpecification());       
        return VIEW_QUERY_FORM;       
    }
    
    @RequestMapping(value = "/query", method = RequestMethod.POST)
    public String processSearchForm(@Valid QuerySpecification querySpecification, BindingResult result, RedirectAttributes ra, Map<String, Object> model) {
   	
    	System.out.println("processSearchForm.....looking for " + querySpecification.getConsequenceCategory() + ", " + querySpecification.getGene() + ", " + querySpecification.getProtposStart());
	  	if (result.hasErrors()) {

    		return VIEW_QUERY_FORM;
	  	}
	  	String consequence = querySpecification.getConsequenceCategory();
	  	List<Mutation> matchingMutations = null;
	  	List<String> consequences = new ArrayList<String>(Arrays.asList(consequence.split(",")));
	  	querySpecification.setConsequences(consequences);
	  	List<Mutation> mutationsWithoutDuplications = new ArrayList<Mutation>();

	  	//if(querySpecification.getConsequenceCategory().equals("Not_Specified")) {
	  		
	  		//User has not specified a variant classification so search on gene and one of HGVSc or HGVSp
	  		//One use case for this would be delins where the search term is HGVSc
		  	//if (querySpecification.getHgvs() == null) {

			//	result.rejectValue("hgvs", "query.hgvsporhgvscrequired");
	    	////	return VIEW_QUERY_FORM;
		  //	} 
		  	//if (!(querySpecification.getHgvs().startsWith("p.") || querySpecification.getHgvs().startsWith("c."))) {

			//	result.rejectValue("hgvs", "query.hgvsporhgvscformat");
	    	//	return VIEW_QUERY_FORM;
		  	//}
		  //	matchingMutations = mutationService.findAllMutationsInGeneAndAnnotateMatchingMutations(querySpecification.getGene(), querySpecification.getProtposStart(), querySpecification.getProtposEnd(), querySpecification.getHgvsQueryString());
	  //}
	  	/*
	  	else if(consequence.equals("Missense_Mutation")) { 
	  		
		  	if (querySpecification.getHgvs() == null) {

				result.rejectValue("hgvsp", "query.hgvsporhgvscrequired");
	    		return VIEW_QUERY_FORM;
		  	} 
		  	if (!(querySpecification.getHgvs().startsWith("p.") || querySpecification.getHgvs().startsWith("c."))) {

				result.rejectValue("hgvsp", "query.hgvsporhgvscformat");
	    		return VIEW_QUERY_FORM;
		  	}
		  	if (querySpecification.getProtposStart() != null && querySpecification.getProtposEnd() == null) {

				result.rejectValue("protposEnd", "query.bothprotposrequired");
	    		return VIEW_QUERY_FORM;
		  	} 
		  	if (querySpecification.getProtposStart() == null && querySpecification.getProtposEnd() != null) {

				result.rejectValue("protposStart", "query.bothprotposrequired");
	    		return VIEW_QUERY_FORM;
		  	} 
		  	
	  		//consequences = queryConsequenceService.findAllMissenseVariantClassifications();
		  	//consequences = new ArrayList<String>(Arrays.asList(consequence.split(",")));
	  		//querySpecification.setConsequences(consequences);
	  		/*
		  	if (querySpecification.getProtposStart() != null) {

		  		mutations = mutationRepository.findByVariantClassificationInAndGeneAndProtposOrderByPatient(consequences, querySpecification.getGene(), querySpecification.getProtposStart());
		  	} else if (querySpecification.getHgvsp() != null) {

		  		mutations = mutationRepository.findByVariantClassificationInAndGeneAndHgvspOrderByPatient(consequences, querySpecification.getGene(), querySpecification.getHgvsp());
		  	}	*/
		  	//matchingMutations = mutationService.findMatchingMissenseMutationsInGene(consequences,
			//		querySpecification.getGene(), querySpecification.getHgvsQueryString());
	  		
	  //	} */

	  	if(consequence.equals("Frame_Shift_Del,Frame_Shift_Ins,Nonsense_Mutation")) { 
	  		
		  	if (querySpecification.getProtposStart() == null) {

				result.rejectValue("protposStart", "query.protposstartrequired");
	    		return VIEW_QUERY_FORM;
		  	} 
	  		//consequences = queryConsequenceService.findAllFrameshiftAndNonsenseVariantClassifications();
	  		//querySpecification.setConsequences(consequences);
		  	matchingMutations = mutationService.findFrameshiftAndNonsenseMutationsInGene(
					consequences, querySpecification.getGene(), querySpecification.getProtposStart());
	  		//mutations = mutationRepository.findByVariantClassificationInAndGeneAndProtposGreaterThanEqualOrderByProtposAscPatientAsc(consequences, querySpecification.getGene(), querySpecification.getProtposStart());	  		
	  	} 
		else if (consequence.equals("In_Frame_Del")) {

			if (querySpecification.getHgvs() == null) {

				result.rejectValue("hgvs", "query.hgvscdetails");
				return VIEW_QUERY_FORM;
			}
			System.out.println("Checking for deletions matching " + querySpecification.getHgvs());
			matchingMutations = mutationService.findMatchingInframeDeletionsInGene(
					consequences, querySpecification.getGene(), querySpecification.getHgvsQueryString());

		} 
	  	else if(consequence.equals("In_Frame_Ins") || consequence.equals("Missense_Mutation") || consequence.equals("Splice_Region,Splice_Site") || consequence.equals("Translation_Start_Site") || consequence.equals("Not_Specified")) { 

		  	System.out.println("Checking for variant classification " + consequence + " mutations in " + querySpecification.getGene() + "  matching " + querySpecification.getHgvs());
		  	matchingMutations = mutationService.findMatchingMutationsInGeneByHgvs(consequences, querySpecification.getGene(), querySpecification.getHgvsQueryString());
	  			  		
	  	} 
	  	System.out.println("Got " + matchingMutations.size() + " variants before deduplication..");
	
		//if(consequence.equals("Splice_Region,Splice_Site")) {
	  	//if(querySpecification.getHgvs() != null && querySpecification.getHgvs().startsWith("c.")) {

		//	mutationsWithoutDuplications = duplicationService.removeDuplicates(matchingMutations);
		//} else {
		//	mutationsWithoutDuplications = duplicationService.removeDuplicates(matchingMutations);
		//}
	  	
	  	//if(querySpecification.getDeduplicate()) {

		  	if(querySpecification.getDuplicationParameter().equals("hgvsc")) {

				try {
					mutationsWithoutDuplications = duplicationService.removeAndAnnotateDuplicates(matchingMutations, "hgvsc");
				} catch (InvalidInputException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			} 		  	
		  	else if(querySpecification.getDuplicationParameter().equals("hgvsp")) {

				try {
					mutationsWithoutDuplications = duplicationService.removeAndAnnotateDuplicates(matchingMutations, "hgvsp");
				} catch (InvalidInputException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			} if(querySpecification.getDuplicationParameter().equals("none")) {
				try {
					mutationsWithoutDuplications = duplicationService.removeAndAnnotateDuplicates(matchingMutations, "none");
				} catch (InvalidInputException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			System.out.println("Got " + mutationsWithoutDuplications.size() + " variants after deduplication..");
	  	//} else {
	  	//	mutationsWithoutDuplications = matchingMutations;
	  	//	System.out.println("Not applying deduplication!");
	  	//}
	  	
	  	

		//List<Mutation> matchingMutations = mutationService.getMatchingMutations(mutationsWithoutDuplications);
		//List<Mutation> totalMatchingMutationsIncludingDuplicates = mutationService.getMatchingMutations(mutations);
		Integer uniquePatientCount = mutationService.getUniquePatientCount(mutationsWithoutDuplications);
		//model.put("mutations", mutations);
		//model.put("mutationsWithoutDuplications", mutationsWithoutDuplications);
	  	//model.put("rawCount", matchingMutations.size() );
	  	//model.put("filteredCount", mutationsWithoutDuplications.size());  
	  	model.put("matches", mutationsWithoutDuplications.size());
		//MutationReport mutationReport = new MutationReport(querySpecification.getConsequenceCategory(), querySpecification.getConsequences(), querySpecification.getGene(), querySpecification.getProtposStart(), querySpecification.getProtposEnd(), querySpecification.getHgvsc(), querySpecification.getHgvsp(), querySpecification.getHgvspQueryString());
	  	MutationReport mutationReport = new MutationReport(querySpecification.getConsequenceCategory(), querySpecification.getConsequences(), querySpecification.getGene(), querySpecification.getProtposStart(), querySpecification.getHgvs(), querySpecification.getHgvsQueryString());
	  	//mutationReport.setMutationsRaw(mutations);
		//mutationReport.setMutationsFiltered(mutationsWithoutDuplications);
		mutationReport.setMutationsMatched(matchingMutations);
		mutationReport.setMatches(mutationsWithoutDuplications.size());
		mutationReport.setTotalMatches(matchingMutations.size());
		mutationReport.setUniquePatients(uniquePatientCount);
		//mutationReport.setDeduplicate(querySpecification.getDeduplicate());
		mutationReport.setDuplicationParameter(querySpecification.getDuplicationParameter());
		model.put("mutationReport", mutationReport);
	  	return VIEW_RESULTS;
    }

	@RequestMapping(value = "/query/download", method = RequestMethod.GET)
	public ModelAndView downloadMutationList(Map<String, Object> model) {

		LOGGER.debug("downloadRawMutationList");
		//QuerySpecification query = (QuerySpecification) model.get("querySpecification");
		//MutationReport mutationReport = new MutationReport(query.getConsequenceCategory(), query.getConsequences(), query.getGene(), query.getProtposStart(), query.getProtposEnd(), query.getHgvsc(), query.getHgvsp());
		//mutationReport.setMutationsRaw((List<Mutation>) model.get("mutations"));
		//mutationReport.setMutationsFiltered((List<Mutation>) model.get("mutationsWithoutDuplications"));
		//model.put("mutationReport", mutationReport);
		return new ModelAndView(new ExcelGenieView(), model);
	}
}