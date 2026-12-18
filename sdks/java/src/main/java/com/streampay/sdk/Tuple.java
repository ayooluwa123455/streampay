package com.streampay.sdk;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Immutable fixed-arity tuple value; Soroban encodes a tuple as a vec. */
public record Tuple(List<Object> values) {
    public Tuple {
        Objects.requireNonNull(values, "values");
        values = Collections.unmodifiableList(new ArrayList<>(values));
    }

    public static Tuple of(Object... values) {
        return new Tuple(Arrays.asList(values));
    }

    public Object get(int index) {
        return values.get(index);
    }

    public int size() {
        return values.size();
    }
}
