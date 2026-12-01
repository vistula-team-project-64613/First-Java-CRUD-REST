package com.example.crudwithvaadin;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/customers")
public class CustomerRestController {
    private final CustomerRepository repository;

    public CustomerRestController(CustomerRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Customer> list(@RequestParam(required = false) String name) {
        if (name == null || name.isBlank()) {
            return repository.findAll();
        }
        String term = name.trim();
        return repository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(term, term);
    }

    @GetMapping("/{id}")
    public Customer get(@PathVariable Long id) {
        return findCustomer(id);
    }

    @PostMapping
    public ResponseEntity<Customer> create(@RequestBody CustomerInput input) {
        validate(input);
        Customer saved = repository.save(new Customer(input.firstName().trim(), input.lastName().trim()));
        return ResponseEntity.created(URI.create("/api/customers/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    @Transactional
    public Customer update(@PathVariable Long id, @RequestBody CustomerInput input) {
        validate(input);
        Customer customer = findCustomer(id);
        customer.setFirstName(input.firstName().trim());
        customer.setLastName(input.lastName().trim());
        return repository.save(customer);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Transactional
    public void delete(@PathVariable Long id) {
        repository.delete(findCustomer(id));
    }

    private Customer findCustomer(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
    }

    private void validate(CustomerInput input) {
        if (input.firstName() == null || input.firstName().isBlank()
                || input.lastName() == null || input.lastName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "First and last names are required");
        }
        if (input.firstName().trim().length() > 255 || input.lastName().trim().length() > 255) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Names must be 255 characters or fewer");
        }
    }

    public record CustomerInput(String firstName, String lastName) {}
}
