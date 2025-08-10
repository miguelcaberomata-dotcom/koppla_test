package com.example.koppla.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

@Entity
@Table(name = "koppla_test")
public class Item {
    @Id
    @Column(length = 64)
    private String id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String description;

    public Item() {}

    public Item(String id, String name, String description) {
        this.name = name;
        this.description = description;
        this.id = generateHash(name + description);
    }

    private String generateHash(String hash){
        try{
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashed = digest.digest(hash.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();

            for(byte b : hashed){
                String hex = Integer.toHexString(0xff & b);
                if(hex.length() == 1) hexString.append('0');

                hexString.append(hex);
            }

            return hexString.toString();
        } catch(Exception e){
            throw new RuntimeException("Error generating hash", e);
        }
    }

    // getters and setters
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
}
