package com.Rajesh.Repo;


import com.Rajesh.Entity.Vaccine;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface IVaccineRepo extends PagingAndSortingRepository<Vaccine , Integer> {
}

