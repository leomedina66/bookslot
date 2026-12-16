package io.github.leomedina66.bookslot.domain;

public class Professional {
    private final String name;
    private final String phone;
    private final String email;
    private final int id;

    public Professional(String name, String phone, String email, int id) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Professional name cannot be null or blank");
        }
        if (phone == null || !phone.matches("^[0-9]{10,11}$")) {
            throw new IllegalArgumentException("Phone number must have 10 or 11 digits");
        }
        if (email != null && !isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email address");
        }
        if (id <= 0) {
            throw new IllegalArgumentException("Invalid professional ID");
        }
        this.name = name.strip();
        this.phone = phone;
        this.email = email == null ? null : email.strip();
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public int getId() {
        return id;
    }

    private static boolean isValidEmail(String email) {
        int at = email.indexOf('@');
        int dot = email.lastIndexOf('.');

        return at > 0
                && at == email.lastIndexOf('@')
                && dot > at + 1
                && dot < email.length() - 1;
    }

}