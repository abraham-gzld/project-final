package magd.app_employee.Mapper;

import javax.annotation.processing.Generated;
import magd.app_employee.Entity.Departament;
import magd.app_employee.dto.DepartamentRequest;
import magd.app_employee.dto.DepartamentResponse;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-02T06:49:24-0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 25.0.5 (Eclipse Adoptium)"
)
@Component
public class DepartamentMapperImpl implements DepartamentMapper {

    @Override
    public DepartamentResponse toResponse(Departament departament) {
        if ( departament == null ) {
            return null;
        }

        Integer departamentId = null;
        String departamentName = null;

        departamentId = departament.getDepartamentId();
        departamentName = departament.getDepartamentName();

        DepartamentResponse departamentResponse = new DepartamentResponse( departamentId, departamentName );

        return departamentResponse;
    }

    @Override
    public Departament toEntity(DepartamentRequest request) {
        if ( request == null ) {
            return null;
        }

        Departament departament = new Departament();

        departament.setDepartamentName( request.departamentName() );

        return departament;
    }

    @Override
    public void updateEntity(Departament departament, DepartamentRequest request) {
        if ( request == null ) {
            return;
        }

        departament.setDepartamentName( request.departamentName() );
    }
}
