package fr.insa.ms.StudentManagementMS.client;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

import java.net.URI;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.server.ResponseStatusException;

class RestClientTests {

    @Test
    void usesDiscoveredInstancesForCustomerAndStock() {
        DiscoveryClient discovery = mock(DiscoveryClient.class);
        ServiceInstance customer = mock(ServiceInstance.class);
        ServiceInstance stock = mock(ServiceInstance.class);
        when(customer.getUri()).thenReturn(URI.create("http://customer-host:9001"));
        when(stock.getUri()).thenReturn(URI.create("http://stock-host:9002"));
        when(discovery.getInstances("CustomerService")).thenReturn(List.of(customer));
        when(discovery.getInstances("StockService")).thenReturn(List.of(stock));
        org.springframework.web.client.RestClient.Builder builder = org.springframework.web.client.RestClient.builder();
        MockRestServiceServer server = MockRestServiceServer.bindTo(builder).build();
        RestClient client = new RestClient(discovery, builder);
        server.expect(requestTo("http://customer-host:9001/api/customers"))
            .andRespond(withSuccess("[{\"id\":3}]", MediaType.APPLICATION_JSON));
        server.expect(requestTo("http://stock-host:9002/api/stock"))
            .andRespond(withSuccess("[{\"type\":\"HAM\",\"count\":4}]", MediaType.APPLICATION_JSON));

        assertTrue(client.customerExists(3));
        assertEquals(4, client.getStock().get(0).getCount());
        server.verify();
    }

    @Test
    void reportsUnavailableServiceWhenNoInstanceIsRegistered() {
        DiscoveryClient discovery = mock(DiscoveryClient.class);
        when(discovery.getInstances("StockService")).thenReturn(List.of());
        RestClient client = new RestClient(discovery);
        ResponseStatusException error = assertThrows(ResponseStatusException.class, client::getStock);
        assertEquals(HttpStatus.SERVICE_UNAVAILABLE, error.getStatusCode());
    }
}
