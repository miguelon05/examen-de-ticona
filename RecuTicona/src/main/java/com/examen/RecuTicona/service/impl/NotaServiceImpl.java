package com.examen.RecuTicona.service.impl;

import com.examen.RecuTicona.controller.exceptions.ResourceNotFoundException;
import com.examen.RecuTicona.dto.NotaDTO;
import com.examen.RecuTicona.entity.Estudiante;
import com.examen.RecuTicona.entity.Materia;
import com.examen.RecuTicona.entity.Nota;
import com.examen.RecuTicona.mappers.NotaMapper;
import com.examen.RecuTicona.repository.EstudianteRepository;
import com.examen.RecuTicona.repository.MateriaRepository;
import com.examen.RecuTicona.repository.NotaRepository;
import com.examen.RecuTicona.service.service.NotaService;
import org.hibernate.service.spi.ServiceException;

import java.util.List;

public class NotaServiceImpl implements NotaService {
    private final NotaRepository notaRepository;
    private final NotaMapper notaMapper;
    private final EstudianteRepository estudianteRepository;
    private final MateriaRepository materiaRepository;

    public NotaServiceImpl(NotaRepository notaRepository,NotaMapper notaMapper, EstudianteRepository estudianteRepository, MateriaRepository materiaRepository) {
        this.notaRepository = notaRepository;
        this.notaMapper = notaMapper;
        this.estudianteRepository = estudianteRepository;
        this.materiaRepository = materiaRepository;
    }
    @Override
    public NotaDTO create(NotaDTO notaDTO) throws ServiceException {
        if (notaDTO == null) {
            throw new IllegalArgumentException("La nota no puede ser nulo.");
        }
        if (notaDTO.getNota() < 0 || notaDTO.getNota() > 20) {
            throw new IllegalArgumentException("La nota debe estar entre 0 y 20.");
        }

        Estudiante estudiante = estudianteRepository.findById(notaDTO.getEstudianteId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Estudiante no encontrado con ID: " + notaDTO.getEstudianteId()));

        Materia materia = materiaRepository.findById(notaDTO.getMateriaId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Materia no encontrada con ID: " + notaDTO.getMateriaId()));

        try {
            Nota nota = notaMapper.toEntity(notaDTO);

            // 🔑 Seteamos las relaciones
            nota.setEstudiante(estudiante);
            nota.setMateria(materia);
            nota.setNota(notaDTO.getNota());

            return notaMapper.toDTO(notaRepository.save(nota));
        } catch (Exception e) {
            throw new RuntimeException("Error al crear la nota", e);
        }
    }

    @Override
    public NotaDTO update(Long aLong, NotaDTO notaDTO) throws ServiceException {
        if (aLong == null || notaDTO == null) {
            throw new IllegalArgumentException("El ID y la nota no pueden ser nulos");
        }
        if (notaDTO.getNota() < 0 || notaDTO.getNota() > 20) {
            throw new IllegalArgumentException("La nota debe estar entre 0 y 20.");
        }
        Nota existente = notaRepository.findById(aLong)
                .orElseThrow(() -> new ResourceNotFoundException("Nota no encontrada con ID: " + aLong));

        Estudiante estudiante = estudianteRepository.findById(notaDTO.getEstudianteId())
                .orElseThrow(() -> new ResourceNotFoundException("Estudiante no encontrado con ID: " + notaDTO.getEstudianteId()));

        Materia materia = materiaRepository.findById(notaDTO.getMateriaId())
                .orElseThrow(() -> new ResourceNotFoundException("Colaborador no encontrado con ID: " + notaDTO.getMateriaId()));


        try {
            existente.setEstudiante(estudiante);
            existente.setMateria(materia);
            existente.setNota(notaDTO.getNota());

            Nota actualizado = notaRepository.save(existente);
            return notaMapper.toDTO(actualizado);

        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public NotaDTO findById(Long aLong) throws ServiceException {
        if (aLong == null) {
            throw new IllegalArgumentException("El ID no puede ser nulos");
        }
        Nota existente = notaRepository.findById(aLong)
                .orElseThrow(() -> new ResourceNotFoundException("Nota no encontrado con ID: " + aLong));
        try {
            return notaMapper.toDTO(existente);
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteById(Long aLong) throws ServiceException {
        if (aLong == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }
        Nota existente = notaRepository.findById(aLong)
                .orElseThrow(() -> new ResourceNotFoundException("Nota no encontrado con ID: " + aLong));
        try{
            notaRepository.delete(existente);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<NotaDTO> findAll() throws ServiceException {
        List<Nota> notas = notaRepository.findAll();
        if (notas.isEmpty()) {
            throw new ResourceNotFoundException("No se encontraron notas registradas");
        }

        return notas.stream()
                .map(notaMapper::toDTO)
                .toList();
    }
}
