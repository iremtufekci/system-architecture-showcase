package com.bookverse.single_file_monolith.entities;

// Bu sınıf, mikroservis ile iletişimde Veri Transfer Nesnesi (DTO) olarak kullanılır.
// JPA @Entity veya @Table notasyonları İÇERMEZ.
public class User {
    private int id;
    private String username;
    private String email;

    // 1. KRİTİK: JSON dönüşümü (De-serialization) için boş (no-argument) yapıcı metod gereklidir.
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