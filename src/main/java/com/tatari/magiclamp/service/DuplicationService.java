package com.tatari.magiclamp.service;

import java.util.List;

import com.tatari.magiclamp.domain.Mutation;
import com.tatari.magiclamp.exception.InvalidInputException;

public interface DuplicationService {

	List<Mutation> removeAndAnnotateDuplicates(List<Mutation> mutations, String comparator) throws InvalidInputException;
}
