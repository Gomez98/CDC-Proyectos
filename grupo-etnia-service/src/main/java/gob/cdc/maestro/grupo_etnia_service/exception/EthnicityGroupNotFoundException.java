package gob.cdc.maestro.grupo_etnia_service.exception;

public class EthnicityGroupNotFoundException extends RuntimeException {
    public EthnicityGroupNotFoundException(Long id) {
        super("Grupo de etnia no encontrado: " + id);
    }
}
