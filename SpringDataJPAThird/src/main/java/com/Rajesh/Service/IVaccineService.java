package com.Rajesh.Service;

import com.Rajesh.Entity.Vaccine;

import java.util.List;


public interface IVaccineService
{

    public Iterable<Vaccine> fetchDetailsBySorting(Boolean status, String... properties);

    public List<Vaccine> fetchDetailsByPagination(int pgNo,int pgSize,Boolean status, String... properties);

    public void fetchDetailsByPagination(int pgSize);


}
