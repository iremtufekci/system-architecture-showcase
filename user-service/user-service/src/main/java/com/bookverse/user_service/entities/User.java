package com.bookverse.user_service.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Table; // Gerekli import

@Entity // Bu sınıfın veritabanında bir tabloyu temsil ettiğini belirtir.
@Table(name = "users") // KRİTİK DÜZELTME: Tablo adını 'user' yerine 'users' olarak ayarlıyoruz.
public class User {
    
    @Id // Birincil anahtar (Primary Key)
    @GeneratedValue // Otomatik değer üretimi
    private int id;
    
    private String username;
    private String email;

    // 1. KRİTİK: JPA için boş (no-argument) yapıcı metod zorunludur.
    public User() { 
    }

    // 2. Argümanlı yapıcı metod (isteğe bağlı)
    public User(int id, String username, String email) {
        this.id = id;
        this.username = username;
        this.email = email;
    }

    // 3. Getter ve Setter Metotları (Erişimciler)

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}