package com.tranquilonjoe.day10;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ArgumentCaptorReferenceTest {

    static class Customer {

        private String name;

        Customer(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    interface CustomerRepository {

        void save(Customer customer);
    }

    @Test
    void argumentCaptorRetainsObjectReferences() {

        CustomerRepository repository =
                mock(CustomerRepository.class);

        Customer customer = new Customer("Alice");

        repository.save(customer);

        customer.setName("Bob");

        repository.save(customer);

        customer.setName("Charlie");

        ArgumentCaptor<Customer> captor =
                ArgumentCaptor.forClass(Customer.class);

        verify(repository, times(2))
                .save(captor.capture());

        List<Customer> customers = captor.getAllValues();

        assertEquals(2, customers.size());

        assertEquals("Charlie", customers.get(0).getName());
        assertEquals("Charlie", customers.get(1).getName());

        assertSame(customers.get(0), customers.get(1));

        assertSame(customer, customers.get(0));
    }

    @Test
    void doAnswerCapturesStateAtInvocationTime() {

        CustomerRepository repository =
                mock(CustomerRepository.class);

        List<String> capturedNames = new ArrayList<>();

        doAnswer(invocation -> {

            Customer customer = invocation.getArgument(0);

            capturedNames.add(customer.getName());

            return null;

        }).when(repository).save(any(Customer.class));

        Customer customer = new Customer("Alice");

        repository.save(customer);

        customer.setName("Bob");

        repository.save(customer);

        customer.setName("Charlie");

        assertEquals(
                List.of("Alice", "Bob"),
                capturedNames
        );

        assertEquals("Charlie", customer.getName());

        verify(repository, times(2))
                .save(any(Customer.class));
    }

    @Test
    void reassigningReferenceDoesNotModifyCapturedObjects() {

        CustomerRepository repository =
                mock(CustomerRepository.class);

        Customer customer = new Customer("Alice");

        repository.save(customer);

        customer = new Customer("Bob");

        repository.save(customer);

        customer = new Customer("Charlie");

        ArgumentCaptor<Customer> captor =
                ArgumentCaptor.forClass(Customer.class);

        verify(repository, times(2))
                .save(captor.capture());

        List<Customer> customers = captor.getAllValues();

        assertEquals("Alice", customers.get(0).getName());
        assertEquals("Bob", customers.get(1).getName());

        assertNotSame(customers.get(0), customers.get(1));

        assertNotSame(customer, customers.get(0));
        assertNotSame(customer, customers.get(1));

        assertEquals("Charlie", customer.getName());
    }
}