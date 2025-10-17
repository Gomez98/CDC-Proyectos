/* ============================================================
   03-seed.sql  –  Data inicial para pruebas
   ============================================================ */
SET NAMES utf8mb4;
USE interoperabilidad;

START TRANSACTION;

/* 1) Paises */
INSERT INTO `MAE_interOper_Pais`
(`inIdPais_CDC`,`chIdPais_iso_3166_alfa2`,`chIdPais_iso_3166_alfa3`,`chIdPais_iso_3166_num`,
 `inIdPais_Descripcion`,`biEliminado`,`dtAudit_FechaModificacion`,`chAudit_TipoOperacion`,
 `inAudit_UsuarioId`,`vcAudit_NombreSistema`,`vcAudit_NombreModulo`,`vcAudit_NombreProcedimiento`)
VALUES
(604,'PE','PER','604','Perú',0,NOW(),'I',1,'seed','pais','seed'),
(152,'CL','CHL','152','Chile',0,NOW(),'I',1,'seed','pais','seed');

/* 2) Control de cambios de sincronización */
INSERT INTO `TAB_interoper_Sync_MaestroCambios` (`dt_FechaCambio`,`in_Version`)
VALUES (NOW(), 1);

/* 3) Tipos de documento */
INSERT INTO `MAE_interOper_tipo_documento`
(`inTipoDoc_CDC`,`vcTipoDoc_Minsa`,`vcTipoDoc_Descripcion`,`biEliminado`,
 `dtAudit_FechaModificacion`,`chAudit_TipoOperacion`,`inAudit_UsuarioId`,
 `vcAudit_NombreSistema`,`vcAudit_NombreModulo`,`vcAudit_NombreProcedimiento`)
VALUES
(1,'DNI','Documento Nacional de Identidad',0,NOW(),'I',1,'seed','tdoc','seed'),
(4,'CE','Carné de Extranjería',0,NOW(),'I',1,'seed','tdoc','seed'),
(7,'PAS','Pasaporte',0,NOW(),'I',1,'seed','tdoc','seed');

/* 4) Empresas integradas */
INSERT INTO `TAB_Interop_EmpresasIntegrada`
(`vcEntidad_RazonSocial`,`vcEntidad_RUC`,`biEliminado`,
 `dtAudit_FechaModificacion`,`chAudit_TipoOperacion`,`inAudit_IdUsuario`,
 `vcAudit_NombreSistema`,`vcAudit_NombreModulo`,`vcAudit_NombreProcedimiento`)
VALUES
('HOSPITAL NACIONAL EJEMPLO','20100000001',0,NOW(),'I',1,'seed','empresa','seed'),   -- id 1
('ESSALUD RED NORTE','20555555111',0,NOW(),'I',1,'seed','empresa','seed');             -- id 2

/* 5) API Usuarios (FK -> Empresa) */
INSERT INTO `TAB_interOper_ApiUsuario`
(`inIdEmpresa`,`vcClient_Nombre`,`vcClient_Usuario`,`vcClient_Contrasenia`,
 `inClient_Token_val_hours`,`inClient_Expiracion`,`biEliminado`,
 `dtAudit_FechaModificacion`,`chAudit_TipoOperacion`,`inAudit_UsuarioId`,
 `vcAudit_NombreSistema`,`vcAudit_NombreModulo`,`vcAudit_NombreProcedimiento`)
VALUES
(1,'HIS_HN_001','his-hn-app','his-hn-secret',24,DATE_ADD(NOW(), INTERVAL 90 DAY),0,NOW(),'I',1,'seed','apiuser','seed'), -- id 1
(2,'RED_NORTE_001','red-norte-app','red-norte-secret',24,DATE_ADD(NOW(), INTERVAL 90 DAY),0,NOW(),'I',1,'seed','apiuser','seed'); -- id 2

/* 6) RequestLog (FK -> ApiUsuario) */
INSERT INTO `TAB_interOper_Api_RequestLog`
(`inIdApiUsuario`,`vcApiReq_Endpoint`,`vcApiReq_Http_Method`,`vcApiReq_Payload`,
 `vcApiReq_Resp_Status`,`vcApiReq_Resp_Payload`,`vcApiReq_Ip_Address`,`vcApiReq_Usuario_Agent`)
VALUES
(1,'/api/v1/maestros/entidades','GET','{}','200','{"ok":true}','192.168.1.10','PostmanRuntime/seed'),       -- id 1
(1,'/api/v1/maestros/tipo-documento','POST','{"desc":"NUEVO"}','201','{}','192.168.1.10','Mozilla/5.0'),     -- id 2
(2,'/api/v1/maestros/procedencia','GET','{}','500','{"error":"timeout"}','10.0.0.50','Mozilla/5.0');         -- id 3

/* 7) ErrorLog (FK -> RequestLog) */
INSERT INTO `TAB_interOper_Api_ErrorLog`
(`inIdRequest`,`vcApiError_Resp_status`,`vcApiError_message`,`vcApiError_data`)
VALUES
(3,'500','NullPointer en X','stack corto'),
(2,'400','Validación fallida','campo requerido');

/* 8) FIC individual (sin FKs declaradas) */
INSERT INTO `TAB_interoper_fic_individual`
(`inIdEmpresa`,`inregistroId_cdc`,`vcCodigo_cdc`,`vcCodigo_External`,`chAnio_not`,`chSemana_not`,
 `vccod_estab_salud_est`,`vccod_diag`,`vcTipoDoc_CDC`,`vcNro_doc_pac`,`vcClave`,`biEliminado`,
 `dtAudit_FechaModificacion`,`chAudit_TipoOperacion`,`inAudit_UsuarioId`,
 `vcAudit_NombreSistema`,`vcAudit_NombreModulo`,`vcAudit_NombreProcedimiento`)
VALUES
(1,10001,'CDC-0001','EXT-001','25','30','100100','A00','DNI','12345678','ABCDEF',0,NOW(),'I',1,'seed','fic','seed'),
(2,10002,'CDC-0002','EXT-002','25','31','200200','B24','DNI','87654321','GHIJKL',0,NOW(),'I',1,'seed','fic','seed');

/* 9) Empresa – Diagnóstico (demo) */
INSERT INTO `TAB_interOper_Empresa_diagno`
(`inIdEmpresa`,`inIdDiag`,`chcie_10`,`bieliminado`,
 `dtAudit_FechaModificacion`,`chAudit_TipoOperacion`,`inAudit_IdUsuario`,
 `vcAudit_NombreSistema`,`vcAudit_NombreModulo`,`vcAudit_NombreProcedimiento`)
VALUES
(1,1001,'A00',0,NOW(),'I',1,'seed','emp-diag','seed'),
(1,1002,'B24',0,NOW(),'I',1,'seed','emp-diag','seed'),
(2,2001,'J00',0,NOW(),'I',1,'seed','emp-diag','seed');

/* 10) Maestro Enfermedades */
INSERT INTO `MAE_interOper_Enfermedades`
(`vcEnfermedad_Descripcion`,`biEliminado`,
 `dtAudit_FechaModificacion`,`chAudit_TipoOperacion`,`inAudit_IdUsuario`,
 `vcAudit_NombreSistema`,`vcAudit_NombreModulo`,`vcAudit_NombreProcedimiento`)
VALUES
('COVID-19',0,NOW(),'I',1,'seed','enf','seed'),     -- id 1
('Dengue',0,NOW(),'I',1,'seed','enf','seed'),       -- id 2
('Influenza',0,NOW(),'I',1,'seed','enf','seed');    -- id 3

/* 11) Maestro Tipo de Método de Examen */
INSERT INTO `MAE_interOper_TipoMetodoExamenes`
(`vcTipoMetodo_Descripcion`,`biEliminado`,
 `dtAudit_FechaModificacion`,`chAudit_TipoOperacion`,`inAudit_IdUsuario`,
 `vcAudit_NombreSistema`,`vcAudit_NombreModulo`,`vcAudit_NombreProcedimiento`)
VALUES
('PCR',0,NOW(),'I',1,'seed','tmet','seed'),         -- id 1
('Antígeno',0,NOW(),'I',1,'seed','tmet','seed'),    -- id 2
('Serología',0,NOW(),'I',1,'seed','tmet','seed');   -- id 3

/* 12) Maestro Exámenes (FK -> TipoMétodo) */
INSERT INTO `MAE_interOper_Examenes`
(`vcExamen_Codigo`,`vcExamen_Descripcion`,`inIdTipoMetodo`,`biEliminado`,
 `dtAudit_FechaModificacion`,`chAudit_TipoOperacion`,`inAudit_IdUsuario`,
 `vcAudit_NombreSistema`,`vcAudit_NombreModulo`,`vcAudit_NombreProcedimiento`)
VALUES
('PCR-SARS2','PCR SARS-CoV-2',1,0,NOW(),'I',1,'seed','examen','seed'),        -- id 1
('AG-SARS2','Antígeno SARS-CoV-2',2,0,NOW(),'I',1,'seed','examen','seed'),    -- id 2
('AB-IGG','Anticuerpos IgG',3,0,NOW(),'I',1,'seed','examen','seed'),          -- id 3
('PCR-DENGUE','PCR Dengue',1,0,NOW(),'I',1,'seed','examen','seed');           -- id 4

/* 13) Maestro Condición */
INSERT INTO `TAB_interOper_Condicion`
(`vcCondicion_Descripcion`,`vcCondicion_AbrevSql`,`biAplicaCondicion`,`biEliminado`,
 `dtAudit_FechaModificacion`,`chAudit_TipoOperacion`,`inAudit_IdUsuario`,
 `vcAudit_NombreSistema`,`vcAudit_NombreModulo`,`vcAudit_NombreProcedimiento`)
VALUES
('Mayor de edad','ME',1,0,NOW(),'I',1,'seed','cond','seed'),          -- id 1
('Embarazo','EM',1,0,NOW(),'I',1,'seed','cond','seed'),               -- id 2
('Sintomático respiratorio','SR',1,0,NOW(),'I',1,'seed','cond','seed');-- id 3

/* 14) JOIN Enfermedad-Método (FK -> Enfermedades, TipoMétodo) */
INSERT INTO `TAB_interOper_EnfermedadMetodo`
(`inIdTipoMetodo`,`inIdEnfermedad`,`chClasificacion`,`biEliminado`,
 `dtAudit_FechaModificacion`,`chAudit_TipoOperacion`,`inAudit_IdUsuario`,
 `vcAudit_NombreSistema`,`vcAudit_NombreModulo`,`vcAudit_NombreProcedimiento`)
VALUES
(1,1,'A',0,NOW(),'I',1,'seed','enf-met','seed'),  -- COVID + PCR       -> id 1
(2,1,'B',0,NOW(),'I',1,'seed','enf-met','seed'),  -- COVID + Antígeno  -> id 2
(1,2,'A',0,NOW(),'I',1,'seed','enf-met','seed'),  -- Dengue + PCR      -> id 3
(3,3,'A',0,NOW(),'I',1,'seed','enf-met','seed');  -- Influenza + Serol -> id 4

/* 15) JOIN Enfermedad-Exámenes (FK -> Enfermedades, Exámenes) */
INSERT INTO `TAB_interOper_EnfermedadExamenes`
(`inIdEnfermedad`,`inIdExamen`,`biEliminado`,
 `dtAudit_FechaModificacion`,`chAudit_TipoOperacion`,`inAudit_IdUsuario`,
 `vcAudit_NombreSistema`,`vcAudit_NombreModulo`,`vcAudit_NombreProcedimiento`)
VALUES
(1,1,0,NOW(),'I',1,'seed','enf-ex','seed'),
(1,2,0,NOW(),'I',1,'seed','enf-ex','seed'),
(1,3,0,NOW(),'I',1,'seed','enf-ex','seed'),
(2,4,0,NOW(),'I',1,'seed','enf-ex','seed');

/* 16) JOIN EnfermedadMetodo – Condición (FK -> EnfermedadMetodo, Condición) */
INSERT INTO `TAB_interOper_EnfermedadMetodo_Condicion`
(`inIdEnfermedadMetodo`,`inIdCondicion`,`biEliminado`,
 `dtAudit_FechaModificacion`,`chAudit_TipoOperacion`,`inAudit_IdUsuario`,
 `vcAudit_NombreSistema`,`vcAudit_NombreModulo`,`vcAudit_NombreProcedimiento`)
VALUES
(1,3,0,NOW(),'I',1,'seed','em-cond','seed'),  -- COVID+PCR requiere sintomático
(2,1,0,NOW(),'I',1,'seed','em-cond','seed'),  -- COVID+Ag solo mayores
(4,1,0,NOW(),'I',1,'seed','em-cond','seed');  -- Influenza+Serol mayores

COMMIT;

/* Tips de verificación rápida:
SELECT * FROM TAB_Interop_EmpresasIntegrada;
SELECT * FROM TAB_interOper_ApiUsuario;
SELECT * FROM TAB_interOper_Api_RequestLog;
SELECT * FROM TAB_interOper_Api_ErrorLog;
SELECT * FROM MAE_interOper_Examenes;
*/
