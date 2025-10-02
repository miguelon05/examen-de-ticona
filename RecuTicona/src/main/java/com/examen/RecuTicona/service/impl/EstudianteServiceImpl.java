package com.examen.RecuTicona.service.impl;

import com.examen.RecuTicona.controller.exceptions.ResourceNotFoundException;
import com.examen.RecuTicona.dto.EstudianteDTO;
import com.examen.RecuTicona.entity.Estudiante;
import com.examen.RecuTicona.entity.Nota;
import com.examen.RecuTicona.mappers.EstudianteMapper;
import com.examen.RecuTicona.repository.EstudianteRepository;
import com.examen.RecuTicona.service.service.EstudianteService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class EstudianteServiceImpl implements EstudianteService {

    private final EstudianteRepository estudianteRepository;
    private final EstudianteMapper estudianteMapper;

    public  EstudianteServiceImpl(EstudianteRepository estudianteRepository,EstudianteMapper estudianteMapper) {
        this.estudianteRepository = estudianteRepository;
        this.estudianteMapper = estudianteMapper;
    }
    @Override
    public EstudianteDTO create(EstudianteDTO estudianteDTO) throws ServiceException {
        try {
            Estudiante estudiante = estudianteMapper.toEntity(estudianteDTO);
            if (estudiante.getNotas() != null) {
                for (Nota nota : estudiante.getNotas()) {
                    nota.setEstudiante(estudiante);

                    if (nota.getNota() < 0 || nota.getNota() > 20) {
                        throw new IllegalArgumentException("La nota debe estar entre 0 y 20.");
                    }
                }
            }
            Estudiante estudianteSaved = estudianteRepository.save(estudiante);

            return estudianteMapper.toDTO(estudianteSaved);

        } catch (Exception e) {
            throw new ServiceException("Error al crear Estudiante: " + e.getMessage(), e);
        }
    }

    @Override
    public EstudianteDTO update(Long aLong, EstudianteDTO estudianteDTO) throws ServiceException {
        try {
            Estudiante estudiante1 = estudianteRepository.findById(aLong).orElseThrow(() -> new ServiceException("No existe el estudiante"));
            estudiante1.setNombre(estudianteDTO.getNombre());
            estudiante1.setApellido(estudianteDTO.getApellido());
            estudiante1.setDireccion(estudianteDTO.getDireccion());
            estudiante1.setTelefono(estudianteDTO.getTelefono());
            return estudianteMapper.toDTO(estudianteRepository.save(estudiante1));
        } catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar el estudiante: "+e);
        }
    }

    @Override
    public EstudianteDTO findById(Long aLong) throws ServiceException {
        try {
            Estudiante estudiante1 =  estudianteRepository.findById(aLong).orElseThrow(() -> new ServiceException("No existe el estudiante"));
            return estudianteMapper.toDTO(estudiante1);
        }catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al leer el estudiante con id " + aLong, e);
        }
    }

    @Override
    public void deleteById(Long aLong) throws ServiceException {
        try {
            if(!estudianteRepository.findById(aLong).isPresent()){
                throw new ServiceException("No existe el estudiante");
            }
            estudianteRepository.deleteById(aLong);
        }catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar el estudiante con id " + aLong, e);
        }
    }

    @Override
    public List<EstudianteDTO> findAll() throws ServiceException {
        try {
            return estudianteMapper.toDTOs(estudianteRepository.findAll());
        }catch (ResourceNotFoundException e) {
            throw (e);
        } catch (Exception e) {
            throw new ServiceException("Error al listar los estudiantes " + e);
        }
    }
}
