package ru.aston.hometask;

import java.util.Objects;

public final class ImmutablePerson {

    private final String name;
    private final MutableAddress address;

    public ImmutablePerson(final String name, final MutableAddress address) {
        this.name = Objects.requireNonNull(name, "name must not be null");
        Objects.requireNonNull(address, "address must not be null");
        this.address = new MutableAddress(address);   // защитная копия на входе
    }

    public String getName() {
        return name;
    }

    public MutableAddress getAddress() {
        return new MutableAddress(address);           // защитная копия на выходе
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (!(o instanceof ImmutablePerson that)) return false;
        return name.equals(that.name) && address.equals(that.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, address);
    }

    @Override
    public String toString() {
        return "ImmutablePerson{name='" + name + "', address=" + address + "}";
    }
}