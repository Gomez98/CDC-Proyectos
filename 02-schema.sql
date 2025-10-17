-- 02-schema.sql
SET NAMES utf8mb4;
USE interoperabilidad;

-- 1) Tablas base sin dependencias
CREATE TABLE IF NOT EXISTS `MAE_interOper_Pais` (
  `inIdPais` INT PRIMARY KEY AUTO_INCREMENT,
  `inIdPais_CDC` INT,
  `chIdPais_iso_3166_alfa2` CHAR(2),
  `chIdPais_iso_3166_alfa3` CHAR(3),
  `chIdPais_iso_3166_num` CHAR(3),
  `inIdPais_Descripcion` VARCHAR(200),
  `biEliminado` TINYINT(1),
  `dtAudit_FechaCreacion` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `dtAudit_FechaModificacion` DATETIME,
  `chAudit_TipoOperacion` CHAR(1) DEFAULT 'I',
  `inAudit_UsuarioId` INT,
  `vcAudit_NombreSistema` VARCHAR(100),
  `vcAudit_NombreModulo` VARCHAR(100),
  `vcAudit_NombreProcedimiento` VARCHAR(200)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS `TAB_interoper_Sync_MaestroCambios` (
  `in_IdCambio` INT PRIMARY KEY AUTO_INCREMENT,
  `dt_FechaCambio` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `in_Version` INT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS `MAE_interOper_tipo_documento` (
  `inTipoDoc` INT PRIMARY KEY AUTO_INCREMENT,
  `inTipoDoc_CDC` INT,
  `vcTipoDoc_Minsa` VARCHAR(20),
  `vcTipoDoc_Descripcion` VARCHAR(200),
  `biEliminado` TINYINT(1),
  `dtAudit_FechaCreacion` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `dtAudit_FechaModificacion` DATETIME,
  `chAudit_TipoOperacion` CHAR(1) DEFAULT 'I',
  `inAudit_UsuarioId` INT,
  `vcAudit_NombreSistema` VARCHAR(100),
  `vcAudit_NombreModulo` VARCHAR(100),
  `vcAudit_NombreProcedimiento` VARCHAR(200)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 2) Empresa (referenciada por ApiUsuario)
CREATE TABLE IF NOT EXISTS `TAB_Interop_EmpresasIntegrada` (
  `inIdEmpresa` INT PRIMARY KEY AUTO_INCREMENT,
  `vcEntidad_RazonSocial` VARCHAR(200) COMMENT 'Razon Social de Entidad',
  `vcEntidad_RUC` VARCHAR(11) COMMENT 'Descripcion del RUC',
  `biEliminado` TINYINT(1),
  `dtAudit_FechaCreacion` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `dtAudit_FechaModificacion` DATETIME,
  `chAudit_TipoOperacion` CHAR(1) DEFAULT 'I',
  `inAudit_IdUsuario` INT,
  `vcAudit_NombreSistema` VARCHAR(100),
  `vcAudit_NombreModulo` VARCHAR(100),
  `vcAudit_NombreProcedimiento` VARCHAR(200)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 3) ApiUsuario (FK -> Empresa)
CREATE TABLE IF NOT EXISTS `TAB_interOper_ApiUsuario` (
  `inIdApiUsuario` INT PRIMARY KEY AUTO_INCREMENT,
  `inIdEmpresa` INT,
  `vcClient_Nombre` VARCHAR(100) COMMENT 'Nombre del cliente/Usuario',
  `vcClient_Usuario` VARCHAR(100) COMMENT 'Identificador público de la API (Usuario)',
  `vcClient_Contrasenia` VARCHAR(200) COMMENT 'Secreto de autenticación',
  `inClient_Token_val_hours` INT COMMENT 'Tiempo de vigencia del token en horas',
  `inClient_Expiracion` DATETIME COMMENT 'Fecha de Expiracion de Uso',
  `biEliminado` TINYINT(1),
  `dtAudit_FechaCreacion` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `dtAudit_FechaModificacion` DATETIME,
  `chAudit_TipoOperacion` CHAR(1) DEFAULT 'I',
  `inAudit_UsuarioId` INT,
  `vcAudit_NombreSistema` VARCHAR(100),
  `vcAudit_NombreModulo` VARCHAR(100),
  `vcAudit_NombreProcedimiento` VARCHAR(200),
  CONSTRAINT `fk_ApiUsuario_Empresa`
    FOREIGN KEY (`inIdEmpresa`) REFERENCES `TAB_Interop_EmpresasIntegrada` (`inIdEmpresa`)
    ON UPDATE RESTRICT ON DELETE RESTRICT,
  INDEX `idx_ApiUsuario_Empresa` (`inIdEmpresa`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 4) RequestLog (FK -> ApiUsuario)
CREATE TABLE IF NOT EXISTS `TAB_interOper_Api_RequestLog` (
  `inIdRequest` INT PRIMARY KEY AUTO_INCREMENT,
  `inIdApiUsuario` INT,
  `vcApiReq_Endpoint` VARCHAR(100) COMMENT 'Ruta del endpoint consumido',
  `vcApiReq_Http_Method` VARCHAR(100) COMMENT 'Método HTTP (GET, POST, etc.)',
  `vcApiReq_Payload` VARCHAR(200) COMMENT 'Cuerpo de la petición',
  `vcApiReq_Resp_Status` VARCHAR(100) COMMENT 'Código HTTP devuelto (200, 400, 500, etc.)',
  `vcApiReq_Resp_Payload` VARCHAR(200) COMMENT 'Cuerpo de la respuesta',
  `vcApiReq_Ip_Address` VARCHAR(100) COMMENT 'IP del cliente',
  `vcApiReq_Usuario_Agent` VARCHAR(100) COMMENT 'User-Agent',
  `dtAudit_FechaCreacion` DATETIME DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT `fk_RequestLog_ApiUsuario`
    FOREIGN KEY (`inIdApiUsuario`) REFERENCES `TAB_interOper_ApiUsuario` (`inIdApiUsuario`)
    ON UPDATE RESTRICT ON DELETE SET NULL,
  INDEX `idx_RequestLog_ApiUsuario` (`inIdApiUsuario`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 5) ErrorLog (FK -> RequestLog)
CREATE TABLE IF NOT EXISTS `TAB_interOper_Api_ErrorLog` (
  `inIdError` INT PRIMARY KEY AUTO_INCREMENT,
  `inIdRequest` INT,
  `vcApiError_Resp_status` VARCHAR(100) COMMENT 'Código HTTP',
  `vcApiError_message` VARCHAR(200) COMMENT 'Mensaje general del error',
  `vcApiError_data` VARCHAR(100) COMMENT 'Respuesta de Error',
  `dtAudit_FechaCreacion` DATETIME DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT `fk_ErrorLog_RequestLog`
    FOREIGN KEY (`inIdRequest`) REFERENCES `TAB_interOper_Api_RequestLog` (`inIdRequest`)
    ON UPDATE RESTRICT ON DELETE SET NULL,
  INDEX `idx_ErrorLog_Request` (`inIdRequest`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 6) Fic individual (sin FKs declaradas aquí)
CREATE TABLE IF NOT EXISTS `TAB_interoper_fic_individual` (
  `inIdFic_Individual` INT PRIMARY KEY AUTO_INCREMENT,
  `inIdEmpresa` INT,
  `inregistroId_cdc` INT,
  `vcCodigo_cdc` VARCHAR(100),
  `vcCodigo_External` VARCHAR(20),
  `chAnio_not` CHAR(2),
  `chSemana_not` CHAR(2),
  `vccod_estab_salud_est` VARCHAR(10),
  `vccod_diag` VARCHAR(10),
  `vcTipoDoc_CDC` VARCHAR(100),
  `vcNro_doc_pac` VARCHAR(15),
  `vcClave` VARCHAR(80),
  `biEliminado` TINYINT(1),
  `dtAudit_FechaCreacion` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `dtAudit_FechaModificacion` DATETIME,
  `chAudit_TipoOperacion` CHAR(1) DEFAULT 'I',
  `inAudit_UsuarioId` INT,
  `vcAudit_NombreSistema` VARCHAR(100),
  `vcAudit_NombreModulo` VARCHAR(100),
  `vcAudit_NombreProcedimiento` VARCHAR(200)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 7) Empresa-diagno (normalizado a utf8mb4)
CREATE TABLE IF NOT EXISTS `TAB_interOper_Empresa_diagno` (
  `inIdEmpresaDiag` INT NOT NULL AUTO_INCREMENT,
  `inIdEmpresa` INT DEFAULT NULL,
  `inIdDiag` INT DEFAULT NULL,
  `chcie_10` CHAR(10) DEFAULT NULL,
  `bieliminado` TINYINT(1) DEFAULT NULL,
  `dtAudit_FechaCreacion` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `dtAudit_FechaModificacion` DATETIME DEFAULT NULL,
  `chAudit_TipoOperacion` CHAR(1) DEFAULT 'I',
  `inAudit_IdUsuario` INT DEFAULT NULL,
  `vcAudit_NombreSistema` VARCHAR(100) DEFAULT NULL,
  `vcAudit_NombreModulo` VARCHAR(100) DEFAULT NULL,
  `vcAudit_NombreProcedimiento` VARCHAR(200) DEFAULT NULL,
  PRIMARY KEY (`inIdEmpresaDiag`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

/* ============================================================
   8) MAE_interOper_Enfermedades  (MAESTRO)
   ============================================================ */
CREATE TABLE IF NOT EXISTS `MAE_interOper_Enfermedades` (
  `inIdEnfermedad` INT PRIMARY KEY AUTO_INCREMENT,
  `vcEnfermedad_Descripcion` VARCHAR(50),
  `biEliminado` TINYINT(1) DEFAULT 0,
  `dtAudit_FechaCreacion` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `dtAudit_FechaModificacion` DATETIME DEFAULT NULL,
  `chAudit_TipoOperacion` CHAR(1) DEFAULT 'I',
  `inAudit_IdUsuario` INT DEFAULT NULL,
  `vcAudit_NombreSistema` VARCHAR(100) DEFAULT NULL,
  `vcAudit_NombreModulo` VARCHAR(100) DEFAULT NULL,
  `vcAudit_NombreProcedimiento` VARCHAR(200) DEFAULT NULL,
  INDEX `idx_enf_estado` (`biEliminado`),
  INDEX `idx_enf_desc` (`vcEnfermedad_Descripcion`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

/* ============================================================
   9) MAE_interOper_TipoMetodoExamenes  (MAESTRO)
   ============================================================ */
CREATE TABLE IF NOT EXISTS `MAE_interOper_TipoMetodoExamenes` (
  `inIdTipoMetodo` INT PRIMARY KEY AUTO_INCREMENT,
  `vcTipoMetodo_Descripcion` VARCHAR(100),
  `biEliminado` TINYINT(1) DEFAULT 0,
  `dtAudit_FechaCreacion` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `dtAudit_FechaModificacion` DATETIME DEFAULT NULL,
  `chAudit_TipoOperacion` CHAR(1) DEFAULT 'I',
  `inAudit_IdUsuario` INT DEFAULT NULL,
  `vcAudit_NombreSistema` VARCHAR(100) DEFAULT NULL,
  `vcAudit_NombreModulo` VARCHAR(100) DEFAULT NULL,
  `vcAudit_NombreProcedimiento` VARCHAR(200) DEFAULT NULL,
  INDEX `idx_tm_desc` (`vcTipoMetodo_Descripcion`),
  INDEX `idx_tm_estado` (`biEliminado`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

/* ============================================================
   10) MAE_interOper_Examenes  (MAESTRO; FK -> TipoMétodo)
   ============================================================ */
CREATE TABLE IF NOT EXISTS `MAE_interOper_Examenes` (
  `inIdExamen` INT PRIMARY KEY AUTO_INCREMENT,
  `vcExamen_Codigo` VARCHAR(50),
  `vcExamen_Descripcion` VARCHAR(200),
  `inIdTipoMetodo` INT NOT NULL,
  `biEliminado` TINYINT(1) DEFAULT 0,
  `dtAudit_FechaCreacion` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `dtAudit_FechaModificacion` DATETIME DEFAULT NULL,
  `chAudit_TipoOperacion` CHAR(1) DEFAULT 'I',
  `inAudit_IdUsuario` INT DEFAULT NULL,
  `vcAudit_NombreSistema` VARCHAR(100) DEFAULT NULL,
  `vcAudit_NombreModulo` VARCHAR(100) DEFAULT NULL,
  `vcAudit_NombreProcedimiento` VARCHAR(200) DEFAULT NULL,
  INDEX `idx_ex_cod` (`vcExamen_Codigo`),
  INDEX `idx_ex_tipo` (`inIdTipoMetodo`),
  INDEX `idx_ex_estado` (`biEliminado`),
  CONSTRAINT `fk_ex_tipo`
    FOREIGN KEY (`inIdTipoMetodo`) REFERENCES `MAE_interOper_TipoMetodoExamenes`(`inIdTipoMetodo`)
    ON UPDATE RESTRICT ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

/* ============================================================
   11) TAB_interOper_Condicion  (MAESTRO)
   ============================================================ */
CREATE TABLE IF NOT EXISTS `TAB_interOper_Condicion` (
  `inIdCondicion` INT PRIMARY KEY AUTO_INCREMENT,
  `vcCondicion_Descripcion` VARCHAR(200),
  `vcCondicion_AbrevSql` VARCHAR(2),
  `biAplicaCondicion` TINYINT(1) DEFAULT 1,
  `biEliminado` TINYINT(1) DEFAULT 0,
  `dtAudit_FechaCreacion` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `dtAudit_FechaModificacion` DATETIME DEFAULT NULL,
  `chAudit_TipoOperacion` CHAR(1) DEFAULT 'I',
  `inAudit_IdUsuario` INT DEFAULT NULL,
  `vcAudit_NombreSistema` VARCHAR(100) DEFAULT NULL,
  `vcAudit_NombreModulo` VARCHAR(100) DEFAULT NULL,
  `vcAudit_NombreProcedimiento` VARCHAR(200) DEFAULT NULL,
  INDEX `idx_cond_abrev` (`vcCondicion_AbrevSql`),
  INDEX `idx_cond_estado` (`biEliminado`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

/* ============================================================
   12) TAB_interOper_EnfermedadMetodo (JOIN; FK -> Enfermedad, TipoMétodo)
   ============================================================ */
CREATE TABLE IF NOT EXISTS `TAB_interOper_EnfermedadMetodo` (
  `inIdEnfermedadMetodo` INT PRIMARY KEY AUTO_INCREMENT,
  `inIdTipoMetodo` INT NOT NULL,
  `inIdEnfermedad` INT NOT NULL,
  `chClasificacion` CHAR(1) DEFAULT NULL,
  `biEliminado` TINYINT(1) DEFAULT 0,
  `dtAudit_FechaCreacion` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `dtAudit_FechaModificacion` DATETIME DEFAULT NULL,
  `chAudit_TipoOperacion` CHAR(1) DEFAULT 'I',
  `inAudit_IdUsuario` INT DEFAULT NULL,
  `vcAudit_NombreSistema` VARCHAR(100) DEFAULT NULL,
  `vcAudit_NombreModulo` VARCHAR(100) DEFAULT NULL,
  `vcAudit_NombreProcedimiento` VARCHAR(200) DEFAULT NULL,
  INDEX `idx_em_enf` (`inIdEnfermedad`),
  INDEX `idx_em_tipo` (`inIdTipoMetodo`),
  INDEX `idx_em_estado` (`biEliminado`),
  CONSTRAINT `fk_em_enf`
    FOREIGN KEY (`inIdEnfermedad`) REFERENCES `MAE_interOper_Enfermedades`(`inIdEnfermedad`)
    ON UPDATE RESTRICT ON DELETE RESTRICT,
  CONSTRAINT `fk_em_tipo`
    FOREIGN KEY (`inIdTipoMetodo`) REFERENCES `MAE_interOper_TipoMetodoExamenes`(`inIdTipoMetodo`)
    ON UPDATE RESTRICT ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

/* ============================================================
   13) TAB_interOper_EnfermedadExamenes (JOIN; FK -> Enfermedad, Examen)
   ============================================================ */
CREATE TABLE IF NOT EXISTS `TAB_interOper_EnfermedadExamenes` (
  `inIdEnfermedadExamen` INT PRIMARY KEY AUTO_INCREMENT,
  `inIdEnfermedad` INT NOT NULL,
  `inIdExamen` INT NOT NULL,
  `biEliminado` TINYINT(1) DEFAULT 0,
  `dtAudit_FechaCreacion` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `dtAudit_FechaModificacion` DATETIME DEFAULT NULL,
  `chAudit_TipoOperacion` CHAR(1) DEFAULT 'I',
  `inAudit_IdUsuario` INT DEFAULT NULL,
  `vcAudit_NombreSistema` VARCHAR(100) DEFAULT NULL,
  `vcAudit_NombreModulo` VARCHAR(100) DEFAULT NULL,
  `vcAudit_NombreProcedimiento` VARCHAR(200) DEFAULT NULL,
  INDEX `idx_ee_enf` (`inIdEnfermedad`),
  INDEX `idx_ee_ex` (`inIdExamen`),
  INDEX `idx_ee_estado` (`biEliminado`),
  CONSTRAINT `fk_ee_enf`
    FOREIGN KEY (`inIdEnfermedad`) REFERENCES `MAE_interOper_Enfermedades`(`inIdEnfermedad`)
    ON UPDATE RESTRICT ON DELETE RESTRICT,
  CONSTRAINT `fk_ee_ex`
    FOREIGN KEY (`inIdExamen`) REFERENCES `MAE_interOper_Examenes`(`inIdExamen`)
    ON UPDATE RESTRICT ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

/* ============================================================
   14) TAB_interOper_EnfermedadMetodo_Condicion (JOIN; FK -> EnfermedadMetodo, Condicion)
   ============================================================ */
CREATE TABLE IF NOT EXISTS `TAB_interOper_EnfermedadMetodo_Condicion` (
  `inIdReglaCondicion` INT PRIMARY KEY AUTO_INCREMENT,
  `inIdEnfermedadMetodo` INT NOT NULL,
  `inIdCondicion` INT NOT NULL,
  `biEliminado` TINYINT(1) DEFAULT 0,
  `dtAudit_FechaCreacion` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `dtAudit_FechaModificacion` DATETIME DEFAULT NULL,
  `chAudit_TipoOperacion` CHAR(1) DEFAULT 'I',
  `inAudit_IdUsuario` INT DEFAULT NULL,
  `vcAudit_NombreSistema` VARCHAR(100) DEFAULT NULL,
  `vcAudit_NombreModulo` VARCHAR(100) DEFAULT NULL,
  `vcAudit_NombreProcedimiento` VARCHAR(200) DEFAULT NULL,
  INDEX `idx_emc_em` (`inIdEnfermedadMetodo`),
  INDEX `idx_emc_cond` (`inIdCondicion`),
  INDEX `idx_emc_estado` (`biEliminado`),
  CONSTRAINT `fk_emc_em`
    FOREIGN KEY (`inIdEnfermedadMetodo`) REFERENCES `TAB_interOper_EnfermedadMetodo`(`inIdEnfermedadMetodo`)
    ON UPDATE RESTRICT ON DELETE RESTRICT,
  CONSTRAINT `fk_emc_cond`
    FOREIGN KEY (`inIdCondicion`) REFERENCES `TAB_interOper_Condicion`(`inIdCondicion`)
    ON UPDATE RESTRICT ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

