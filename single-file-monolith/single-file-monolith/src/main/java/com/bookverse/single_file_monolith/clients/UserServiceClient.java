// single-file-monolith/clients/UserServiceClient.java
package com.bookverse.single_file_monolith.clients;

import com.bookverse.single_file_monolith.entities.User; // Monolit içindeki User entity'si
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class UserServiceClient {
    
    private final RestTemplate restTemplate;
    // user-service'in çalıştığı port (Adım 2.3'teki port ayarınıza göre)
    private final String userServiceUrl = "http://localhost:8081/api/users"; 

    public UserServiceClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // Bu metot, monolit içindeki bir servis çağrıldığında ağ üzerinden User Servisine bağlanır.
    public User getUserById(int id) {
        // HTTP GET isteği atılır. 
        return restTemplate.getForObject(userServiceUrl + "/" + id, User.class);
    }
    
    // Basit bir User sınıfı (monolitin entities paketi için)
    public static class User {
        private int id;
        private String username;
        // Getter ve Setter metotları
        // ... (Bu kodları manuel olarak monolit entities paketinize eklemelisiniz)
    }
}