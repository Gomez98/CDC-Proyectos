package gob.cdc.mastersservice.web.dto;

public record CondicionDto(
        Integer id,String descripcion,String abrevSql,boolean aplica,boolean activo,String updatedAt){}