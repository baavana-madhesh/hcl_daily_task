package com.example.assignment10.builder;

public final class UserProfile {
    private final String name;
    private final String email;
    private final String phone;
    private final String city;
    private UserProfile(Builder builder) {
        this.name = builder.name; this.email = builder.email; this.phone = builder.phone; this.city = builder.city;
    }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getCity() { return city; }
    public static Builder builder(String name, String email) { return new Builder(name, email); }
    public static final class Builder {
        private final String name; private final String email; private String phone; private String city;
        private Builder(String name, String email) {
            if (name == null || name.isBlank()) throw new IllegalArgumentException("Name is required");
            if (email == null || email.isBlank()) throw new IllegalArgumentException("Email is required");
            this.name = name; this.email = email;
        }
        public Builder phone(String phone) { this.phone = phone; return this; }
        public Builder city(String city) { this.city = city; return this; }
        public UserProfile build() { return new UserProfile(this); }
    }
}
