package cz.ivosahlik.service;

import cz.ivosahlik.client.MovieClient;
import cz.ivosahlik.dto.CustomerDto;
import cz.ivosahlik.dto.GenreUpdateRequest;
import cz.ivosahlik.exceptions.CustomerNotFoundException;
import cz.ivosahlik.mapper.EntityDtoMapper;
import cz.ivosahlik.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class CustomerService {

    private final MovieClient movieClient;
    private final CustomerRepository repository;

    public CustomerDto getCustomer(Integer id) {
        var customer = repository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
        var movies = movieClient.getMovies(customer.getFavoriteGenre());
        return EntityDtoMapper.toDto(customer, movies);
    }

    public void updateCustomerGenre(Integer id, GenreUpdateRequest request) {
        var customer = repository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
        customer.setFavoriteGenre(request.favoriteGenre());
        repository.save(customer);
    }

}
