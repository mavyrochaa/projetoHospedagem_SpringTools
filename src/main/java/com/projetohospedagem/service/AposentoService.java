package com.projetohospedagem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetohospedagem.entity.Aposento;
import com.projetohospedagem.repository.AposentoRepository;

@Service
public class AposentoService {

	private final AposentoRepository aposentoRepository;

    public AposentoService(AposentoRepository aposentoRepository) {
        this.aposentoRepository = aposentoRepository;
    }

    public List<Aposento> buscarTodos() {
        return aposentoRepository.findAll();
    }

    public Aposento buscarPorId(Long id) {
        Optional<Aposento> aposento = aposentoRepository.findById(id);
        return aposento.orElse(null);
    }

    public Aposento salvar(Aposento aposento) {
        return aposentoRepository.save(aposento);
    }

    public Aposento atualizar(Long id, Aposento aposento) {
        Optional<Aposento> existe = aposentoRepository.findById(id);

        if (existe.isPresent()) {
            aposento.setId(id);
            return aposentoRepository.save(aposento);
        }
        return null;
    }

    public Boolean deletar(Long id) {
        Optional<Aposento> existe = aposentoRepository.findById(id);

        if (existe.isPresent()) {
            aposentoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
