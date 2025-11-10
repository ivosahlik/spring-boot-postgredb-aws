package cz.ivosahlik.mapper;

import cz.ivosahlik.dto.CustomerDto;
import cz.ivosahlik.dto.MovieDto;
import cz.ivosahlik.entity.Customer;

import java.util.List;

public class EntityDtoMapper {

    public static CustomerDto toDto(Customer customer, List<MovieDto> movies){
        return new CustomerDto(
                customer.getId(),
                customer.getName(),
                customer.getFavoriteGenre(),
                movies
        );
    }

}
