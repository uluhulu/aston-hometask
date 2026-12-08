package ru.aston.hometask;

import java.util.Objects;

public class MutableAddress {

    private String city;

    public MutableAddress(final String city) {
        this.city = city;
    }

    // конструктор копирования
    public MutableAddress(final MutableAddress other) {
        Objects.requireNonNull(other, "other must not be null");
        this.city = other.city;
    }

    public String getCity() {
        return city;
    }

    public void setCity(final String city) {
        this.city = city;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (!(o instanceof MutableAddress that)) return false;
        return Objects.equals(city, that.city);
    }

    @Override
    public int hashCode() {
        return Objects.hash(city);
    }

    @Override
    public String toString() {
        return "MutableAddress{city='" + city + "'}";
    }
}