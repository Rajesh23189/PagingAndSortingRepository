package com.Rajesh.Service;

import com.Rajesh.Entity.Vaccine;
import com.Rajesh.Repo.IVaccineRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class VaccineService implements IVaccineService{
    private IVaccineRepo repo;

    @Autowired
    public void setRepo(IVaccineRepo repo)
    {
        this.repo = repo;
    }

    @Override
    public Iterable<Vaccine> fetchDetailsBySorting(Boolean status, String... properties)
    {
    Sort sort = Sort.by( status? Sort.Direction.ASC: Sort.Direction.DESC,properties);
    return repo.findAll(sort);
    }



    @Override
    public List<Vaccine> fetchDetailsByPagination(int pgNo, int pgSize, Boolean status, String... properties)
    {
    Sort sort = Sort.by( status? Sort.Direction.ASC: Sort.Direction.DESC,properties);

    PageRequest pageRequest = PageRequest.of(pgNo,pgSize,sort);
    Page<Vaccine> vaccinePage = repo.findAll(pageRequest);
    return  vaccinePage.getContent();
   }

   @Override
   public void fetchDetailsByPagination(int pgSize)
   {
       long count = 7l;

       long pagecont =  count/pgSize;
       pagecont =  count%pgSize==0?pagecont:++pagecont;

       for(int i=0;i<pagecont;i++)
       {
           PageRequest pageRequest = PageRequest.of(i,pgSize);
           Page<Vaccine> page = repo.findAll(pageRequest);
           page.getContent().
                   forEach(vaccine -> System.out.println(vaccine.getVaccineCompany()+" "+vaccine.getVaccineCompany()));
           System.out.println("-----------------------");
       }

   }


    @Override
    public String toString() {
        return "VaccineService{" +
                "repo=" + repo +
                '}';
    }
}
