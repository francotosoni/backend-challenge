package com.myhotel.template.services;

import com.myhotel.template.models.GuestEmailDomainResult;
import com.myhotel.template.projections.GuestEmailDomainGroupProjection;
import com.myhotel.template.repositories.GuestRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class GuestService {

    private final GuestRepository repository;

    public GuestService(GuestRepository repository){
        this.repository = repository;
    }

    public List<GuestEmailDomainResult> getGuestEmailDomain() {
        List<GuestEmailDomainGroupProjection> groupedDomains = repository.findGroupedGuestEmailDomain();

        return groupedDomains.stream()
                .map(groupedDomain -> new GuestEmailDomainResult(groupedDomain.getDomain(), groupedDomain.getCount()))
                .toList();

    }

}
