package com.projetohospedagem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetohospedagem.entity.Hospede;
import com.projetohospedagem.repository.HospedeRepository;

@Service
public class HospedeService {

	private final HospedeRepository hospedeRepository;

    public HospedeService(HospedeRepository hospedeRepository) {
        this.hospedeRepository = hospedeRepository;
    }

    public List<Hospede> buscarTodos() {
        return hospedeRepository.findAll();
    }

    public Hospede buscarPorId(Long id) {
        Optional<Hospede> hospede = hospedeRepository.findById(id);
        return hospede.orElse(null);
    }

    public Hospede salvar(Hospede hospede) {
        return hospedeRepository.save(hospede);
    }

    public Hospede atualizar(Long id, Hospede hospede) {
        Optional<Hospede> existe = hospedeRepository.findById(id);

        if (existe.isPresent()) {
            hospede.setId(id);
            return hospedeRepository.save(hospede);
        }
        return null;
    }

    public Boolean deletar(Long id) {
        Optional<Hospede> existe = hospedeRepository.findById(id);

        if (existe.isPresent()) {
            hospedeRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
