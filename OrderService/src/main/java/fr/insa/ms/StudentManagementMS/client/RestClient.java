package fr.insa.ms.StudentManagementMS.client;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import fr.insa.ms.StudentManagementMS.model.FoodItem;

@Component
public class RestClient {

    private final org.springframework.web.client.RestClient client;
    private final DiscoveryClient discoveryClient;

    @Autowired
    public RestClient(DiscoveryClient discoveryClient) {
        this(discoveryClient, org.springframework.web.client.RestClient.builder());
    }

    RestClient(DiscoveryClient discoveryClient, org.springframework.web.client.RestClient.Builder builder) {
        this.discoveryClient = discoveryClient;
        this.client = builder.build();
    }

    private String serviceUrl(String serviceName) {
        List<ServiceInstance> instances = discoveryClient.getInstances(serviceName);
        if (instances.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, serviceName + " is unavailable");
        }
        return instances.get(0).getUri().toString();
    }

    public boolean customerExists(int customerId) {
        Map<?, ?>[] customers = client.get().uri(serviceUrl("CustomerService") + "/api/customers")
            .retrieve().body(Map[].class);
        if (customers == null) {
            throw new IllegalStateException("Customer service returned no customers");
        }
        return Arrays.stream(customers)
            .anyMatch(customer -> customer.get("id") instanceof Number id && id.longValue() == customerId);
    }

    public List<FoodItem> getStock() {
        FoodItem[] stock = client.get().uri(serviceUrl("StockService") + "/api/stock")
            .retrieve().body(FoodItem[].class);
        if (stock == null) {
            throw new IllegalStateException("Stock service returned no stock");
        }
        return Arrays.asList(stock);
    }
}
