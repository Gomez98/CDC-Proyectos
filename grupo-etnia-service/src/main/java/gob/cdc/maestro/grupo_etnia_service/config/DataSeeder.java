package gob.cdc.maestro.grupo_etnia_service.config;

import gob.cdc.maestro.grupo_etnia_service.domain.EthnicityGroup;
import gob.cdc.maestro.grupo_etnia_service.repository.EthnicityGroupRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedEthnicity(EthnicityGroupRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                List<EthnicityGroup> ethnicities = List.of(
                        EthnicityGroup.builder().description("ACHUAR").build(),
                        EthnicityGroup.builder().description("AIMARA").build(),
                        EthnicityGroup.builder().description("AMAHUACA").build(),
                        EthnicityGroup.builder().description("ARABELA").build(),
                        EthnicityGroup.builder().description("ASHANINKA").build(),
                        EthnicityGroup.builder().description("ASHENINKA").build(),
                        EthnicityGroup.builder().description("AWAJUN").build(),
                        EthnicityGroup.builder().description("BORA").build(),
                        EthnicityGroup.builder().description("CASHINAHUA").build(),
                        EthnicityGroup.builder().description("CHAMICURO").build(),
                        EthnicityGroup.builder().description("CHAPRA").build(),
                        EthnicityGroup.builder().description("CHITONAHUA").build(),
                        EthnicityGroup.builder().description("ESE EJA").build(),
                        EthnicityGroup.builder().description("HARAKBUT").build(),
                        EthnicityGroup.builder().description("IKITU").build(),
                        EthnicityGroup.builder().description("IÑAPARI").build(),
                        EthnicityGroup.builder().description("ISKONAWA").build(),
                        EthnicityGroup.builder().description("JAQARU").build(),
                        EthnicityGroup.builder().description("JIBARO").build(),
                        EthnicityGroup.builder().description("KAKATAIBO").build(),
                        EthnicityGroup.builder().description("KAKINTE").build(),
                        EthnicityGroup.builder().description("KANDOZI").build(),
                        EthnicityGroup.builder().description("KAPANAWA").build(),
                        EthnicityGroup.builder().description("KICHWAS").build(),
                        EthnicityGroup.builder().description("KUKAMA KUKAMIRIA").build(),
                        EthnicityGroup.builder().description("MADIJA").build(),
                        EthnicityGroup.builder().description("MAIJUNA").build(),
                        EthnicityGroup.builder().description("MARINAHUA").build(),
                        EthnicityGroup.builder().description("MASHCO PIRO").build(),
                        EthnicityGroup.builder().description("MASTANAHUA").build(),
                        EthnicityGroup.builder().description("MATSES").build(),
                        EthnicityGroup.builder().description("MATSIGENKA").build(),
                        EthnicityGroup.builder().description("MUNICHE").build(),
                        EthnicityGroup.builder().description("MURUI-MUINANI").build(),
                        EthnicityGroup.builder().description("NAHUA").build(),
                        EthnicityGroup.builder().description("NANTI").build(),
                        EthnicityGroup.builder().description("NOMATSIGENGA").build(),
                        EthnicityGroup.builder().description("OCAINA").build(),
                        EthnicityGroup.builder().description("OMAGUA").build(),
                        EthnicityGroup.builder().description("QUECHUAS").build(),
                        EthnicityGroup.builder().description("RESIGARO").build(),
                        EthnicityGroup.builder().description("SECOYA").build(),
                        EthnicityGroup.builder().description("SHARANAHUA").build(),
                        EthnicityGroup.builder().description("SHAWI").build(),
                        EthnicityGroup.builder().description("SHIPIBO KONIBO").build(),
                        EthnicityGroup.builder().description("SHIWILU").build(),
                        EthnicityGroup.builder().description("TICUNA").build(),
                        EthnicityGroup.builder().description("URARINA").build(),
                        EthnicityGroup.builder().description("URO").build(),
                        EthnicityGroup.builder().description("VACACOCHA").build(),
                        EthnicityGroup.builder().description("WAMPIS").build(),
                        EthnicityGroup.builder().description("YAGUA").build(),
                        EthnicityGroup.builder().description("YAMINAHUA").build(),
                        EthnicityGroup.builder().description("YANESHA").build(),
                        EthnicityGroup.builder().description("YINE").build(),
                        EthnicityGroup.builder().description("OTROS GRUPOS ANDINOS ANTERIORES").build(),
                        EthnicityGroup.builder().description("OTROS GRUPOS AMAZONICOS ANTERIORES").build()
                );

                repo.saveAll(ethnicities);
            }
        };
    }
}