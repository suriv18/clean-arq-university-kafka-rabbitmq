package org.softprimesolutions.cleanarquniversity.application.service;

import org.softprimesolutions.cleanarquniversity.application.dto.command.ActualizarContactoProfesorCommand;
import org.softprimesolutions.cleanarquniversity.application.dto.command.ActualizarCredencialesProfesorCommand;
import org.softprimesolutions.cleanarquniversity.application.dto.command.ActualizarDisponibilidadProfesorCommand;
import org.softprimesolutions.cleanarquniversity.application.dto.command.CrearProfesorCommand;
import org.softprimesolutions.cleanarquniversity.application.dto.query.BuscarProfesorQuery;
import org.softprimesolutions.cleanarquniversity.application.dto.response.ProfesorResponse;
import org.softprimesolutions.cleanarquniversity.application.mapper.ProfesorMapper;
import org.softprimesolutions.cleanarquniversity.application.port.in.ActualizarContactoProfesorUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.ActualizarCredencialesProfesorUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.ActualizarDisponibilidadProfesorUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.BuscarProfesorPorIdUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.BuscarProfesoresUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.CrearProfesorUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.ListarProfesoresActivosUseCase;
import org.softprimesolutions.cleanarquniversity.domain.entity.Profesor;
import org.softprimesolutions.cleanarquniversity.domain.exception.BusinessRuleException;
import org.softprimesolutions.cleanarquniversity.domain.exception.EntityNotFoundException;
import org.softprimesolutions.cleanarquniversity.domain.repository.ProfesorRepository;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.DocumentoIdentidad;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.Email;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.Telefono;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProfesorApplicationService implements
        CrearProfesorUseCase,
        BuscarProfesorPorIdUseCase,
        ListarProfesoresActivosUseCase,
        ActualizarContactoProfesorUseCase,
        ActualizarCredencialesProfesorUseCase,
        ActualizarDisponibilidadProfesorUseCase,
        BuscarProfesoresUseCase {

    private final ProfesorRepository profesorRepository;

    public ProfesorApplicationService(ProfesorRepository profesorRepository) {
        this.profesorRepository = profesorRepository;
    }

    @Override
    public Profesor ejecutar(CrearProfesorCommand command) {
        DocumentoIdentidad documento = new DocumentoIdentidad(
                command.getTipoDocumento(),
                command.getNumeroDocumento()
        );

        Email email = new Email(command.getEmail());

        if (profesorRepository.existePorDocumentoIdentidad(documento)) {
            throw new BusinessRuleException(
                    "Ya existe un profesor con el documento: " + documento.getNumero()
            );
        }

        if (profesorRepository.existePorEmail(email)) {
            throw new BusinessRuleException(
                    "Ya existe un profesor con el email: " + email.getValue()
            );
        }

        Profesor profesor = Profesor.crear(
                command.getNombre(),
                command.getApellido(),
                documento,
                email,
                command.getEspecialidad(),
                command.getTituloAcademico()
        );

        if (command.getTelefono() != null) {
            Telefono telefono = new Telefono(command.getTelefono());
            profesor.actualizarInformacionContacto(email, telefono);
        }

        return profesorRepository.guardar(profesor);
    }

    @Override
    public Profesor ejecutar(Long id) {
        return profesorRepository.buscarPorId(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Profesor no encontrado con ID: " + id
                ));
    }

    @Override
    public List<Profesor> ejecutar() {
        return profesorRepository.listarActivos();
    }

    @Override
    public void ejecutar(ActualizarContactoProfesorCommand command) {
        Profesor profesor = ejecutar(command.getProfesorId());
        profesorRepository.guardar(profesor);
    }

    @Override
    public void ejecutar(ActualizarCredencialesProfesorCommand command) {
        Profesor profesor = ejecutar(command.getProfesorId());
        profesorRepository.guardar(profesor);
    }

    @Override
    public void ejecutar(ActualizarDisponibilidadProfesorCommand command) {
        Profesor profesor = ejecutar(command.getProfesorId());
        profesorRepository.guardar(profesor);
    }

    @Override
    public List<ProfesorResponse> ejecutar(BuscarProfesorQuery query) {
        List<Profesor> profesores = profesorRepository.listarActivos();
        return profesores.stream()
                .map(ProfesorMapper::toResponse)
                .toList();
    }
}

