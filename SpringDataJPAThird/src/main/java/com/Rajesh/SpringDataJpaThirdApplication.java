package com.Rajesh;


import com.Rajesh.Service.VaccineService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SpringDataJpaThirdApplication {

	public static void main(String[] args) {

		ConfigurableApplicationContext container = SpringApplication.
				run(SpringDataJpaThirdApplication.class, args);


		VaccineService vaccineService = container.getBean(VaccineService.class);


//		vaccineService.
//				fetchDetailsBySorting(true,"vaccineName","vaccineCompany").
//				forEach(vaccine->System.out.println(vaccine.getVaccineName()+" "+vaccine.getVaccineCompany()+" "+vaccine.getVaccineCompany()));


//		vaccineService.fetchDetailsByPagination(1,2,true,"vaccineName","vaccineCompany").
//				                                    forEach(vaccine -> System.out.println
//															(vaccine.getVaccineName()+" "+vaccine.getVaccineCompany()));

		vaccineService.fetchDetailsByPagination(2);

	}

}

