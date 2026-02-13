package lesson14;

import java.util.*;

public class CollectionUtilsImpl implements CollectionUtils {
    @Override
    public Collection<Integer> union(Collection<Integer> a, Collection<Integer> b) throws NullPointerException {
        if (a == null || b == null) {
            throw new NullPointerException();
        }

        Collection<Integer> number = new ArrayList<>();
        number.addAll(a);
        number.addAll(b);
        return number;
    }

    @Override
    public Collection<Integer> intersection(Collection<Integer> a, Collection<Integer> b) throws NullPointerException {
        if (a == null || b == null) {
            throw new NullPointerException();
        }

        List<Integer> result = new ArrayList<>();

        for (Integer number : a) {
            if (b.contains(number)) {
                result.add(number);
            }
        }

        for (Integer number : b) {
            if (a.contains(number)) {
                result.add(number);
            }
        }

        return result;
    }

    @Override
    public Set<Integer> unionWithoutDuplicate(Collection<Integer> a, Collection<Integer> b) throws NullPointerException {
        if (a == null || b == null) {
            throw new NullPointerException();
        }

        Set<Integer> result = new HashSet<>(a);
        result.addAll(b);
        return result;
    }

    @Override
    public Set<Integer> intersectionWithoutDuplicate(Collection<Integer> a, Collection<Integer> b) throws NullPointerException {
        if (a == null || b == null) {
            throw new NullPointerException();
        }

        Set<Integer> result = new HashSet<>(a);
        result.retainAll(b);
        return result;

    }

    @Override
    public Collection<Integer> difference(Collection<Integer> a, Collection<Integer> b) throws NullPointerException {
        if (a == null || b == null) {
            throw new NullPointerException();
        }

        Collection<Integer> result = new ArrayList<>();

        for (Integer number : a) {
            if (!b.contains(number)) {
                result.add(number);
            }
        }

        for (Integer number : b) {
            if (!a.contains(number)) {
                result.add(number);
            }
        }

        return result;
    }
}

