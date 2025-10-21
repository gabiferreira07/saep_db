package com.saep.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.saep.entities.Estoque;
import com.saep.repository.EstoqueRepository;

@Service
public class EstoqueService {

	private final EstoqueRepository estoqueRepository;

	@Autowired
	public EstoqueService(EstoqueRepository estoqueRepository) {
		this.estoqueRepository = estoqueRepository;
	}

	public List<Estoque> getAllEstoque() {
		return estoqueRepository.findAll();
	}

	public Estoque getEstoqueById(Long id) {
		Optional<Estoque> estoque = estoqueRepository.findById(id);
		return estoque.orElse(null);
	}

	public Estoque salvarEstoque(Estoque estoque) {
		return estoqueRepository.save(estoque);
	}

	public Estoque updateEstoque(Long id, Estoque updatedEstoque) {
		Optional<Estoque> existingEstoque = estoqueRepository.findById(id);
		if (existingEstoque.isPresent()) {
			updatedEstoque.setId_estoque(id);
			return estoqueRepository.save(updatedEstoque);
		}
		return null;
	}

	public boolean deleteEstoque(Long id) {
		Optional<Estoque> existingEstoque = estoqueRepository.findById(id);
		if (existingEstoque.isPresent()) {
			estoqueRepository.deleteById(id);
			return true;
		}
		return false;
	}
}