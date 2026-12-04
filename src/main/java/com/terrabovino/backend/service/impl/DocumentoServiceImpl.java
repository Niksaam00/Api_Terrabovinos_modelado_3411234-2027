package com.terrabovino.backend.service.impl;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.DocumentoRequestDTO;
import com.terrabovino.backend.dto.response.DocumentoResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Documento;
import com.terrabovino.backend.repository.DocumentoRepository;
import com.terrabovino.backend.service.DocumentoService;

import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class DocumentoServiceImpl implements DocumentoService {
private final DocumentoRepository repo;
public List<DocumentoResponseDTO> listar() { return repo.findAll().stream().map(this::convertir).toList(); }
public DocumentoResponseDTO actualizar(Long id,DocumentoRequestDTO r) { var e=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Registro no encontrado")); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public DocumentoResponseDTO guardar(DocumentoRequestDTO r) { var e=new Documento(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public void eliminar(Long id) { repo.deleteById(id); }
private void aplicar(Documento e,DocumentoRequestDTO r) {
        e.setFincaId(r.getFincaId());
        e.setTituloDocumento(r.getTituloDocumento());
        e.setCategoria(r.getCategoria());
        e.setArchivoUrl(r.getArchivoUrl());
        e.setSubidoPorId(r.getSubidoPorId());
}
private DocumentoResponseDTO convertir(Documento e) { var o=new DocumentoResponseDTO();
        o.setId(e.getId());
        o.setFincaId(e.getFincaId());
        o.setTituloDocumento(e.getTituloDocumento());
        o.setCategoria(e.getCategoria());
        o.setArchivoUrl(e.getArchivoUrl());
        o.setFechaCarga(e.getFechaCarga());
        o.setSubidoPorId(e.getSubidoPorId());
return o; }
}
