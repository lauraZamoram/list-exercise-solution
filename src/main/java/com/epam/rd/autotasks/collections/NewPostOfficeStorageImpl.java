package com.epam.rd.autotasks.collections;

import java.math.BigDecimal;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class NewPostOfficeStorageImpl implements NewPostOfficeStorage {
    private List<Box> parcels;

    /**
     * Creates internal storage for becoming parcels
     */
    public NewPostOfficeStorageImpl() {
        parcels = new LinkedList<>();
    }

    /**
     * Creates own storage and appends all parcels into own storage.
     * It must add either all the parcels or nothing, if an exception occurs.
     *
     * @param boxes a collection of parcels.
     * @throws NullPointerException if the parameter is {@code null}
     *                              or contains {@code null} values.
     */
    public NewPostOfficeStorageImpl(Collection<Box> boxes) {
        // place your code here
        if (boxes == null) {
            throw new NullPointerException();
        }

        for (Box box : boxes) {
            if (box == null) {
                throw new NullPointerException();
            }
        }

        parcels = new LinkedList<>();
        parcels.addAll(boxes);
    }

    /**
     * /**
     * Appends the specified parcel to the end of this storage.
     *
     * @param box a parcel to add.
     * @return {@code true} if this storage is changed.
     * @throws NullPointerException if the parameter is {@code null}.*
     *                              boolean acceptBox(Box box);
     */
    @Override
    public boolean acceptBox(Box box) {
        // place your code here
        if (box == null) {
            throw new NullPointerException();
        }
        return parcels.add(box);
    }

    /**
     * Appends to this storage all parcels that are contained
     * in the specified collection.
     * It must add either all the parcels or nothing, if an exception occurs.
     *
     * @param boxes a collection that contains parcels to add.
     * @return {@code true} if this storage is changed.
     * @throws NullPointerException if the parameter is {@code null} or contains
     *                              {@code null} values.
     */
    @Override
    public boolean acceptAllBoxes(Collection<Box> boxes) {
        // place your code here
        if (boxes == null) {
            throw new NullPointerException();
        }

        for (Box box : boxes) {
            if (box == null) {
                throw new NullPointerException();
            }
        }

        return parcels.addAll(boxes);
    }

    /**
     * Removes from this storage all of its parcels that
     * are contained in the specified collection.
     *
     * @param boxes a collection that contains parcels to
     *              remove from this storage
     * @return new instance of {@code NewPostOfficeStorage} that contains all
     *         removed parcels from this storage.
     * @throws NullPointerException if the parameter is {@code null}
     *                              or contains {@code null} values.
     */
    @Override
    public boolean carryOutBoxes(Collection<Box> boxes) {
        // place your code here
        if (boxes == null) {
            throw new NullPointerException();
        }

        for (Box box : boxes) {
            if (box == null) {
                throw new NullPointerException();
            }
        }

        List<Box> removedBoxes = new LinkedList<>();
        Iterator<Box> parcIterator = boxes.iterator();
        while (parcIterator.hasNext()) {
            Box current = parcIterator.next();
            if (parcels.equals(current)) {
                removedBoxes.add(current);
            }
        }
        return parcels.removeAll(removedBoxes);
    }

    /**
     * Removes from this storage all of its parcels that
     * are satisfied the specified predicate
     *
     * @param predicate represents a predicate (boolean-valued function)
     *                  of one argument.
     * @return a List that contains all removed parcels from this storage.
     * @throws NullPointerException if the parameter is {@code null}.
     */
    @Override
    public List<Box> carryOutBoxes(Predicate<Box> predicate) {
        // place your code here
        if (predicate == null) {
            throw new NullPointerException();
        }
        List<Box> removedBoxes = new LinkedList<>();
        Iterator<Box> parcIterator = parcels.iterator();
        while (parcIterator.hasNext()) {
            Box current = parcIterator.next();
            if (predicate.test(current)) {
                removedBoxes.add(current);
            }
        }
        parcels.removeAll(removedBoxes);
        return removedBoxes;
    }

    /**
     * Selects all parcels whose weight is less than the parameter value.
     *
     * @param weight the weight of a box
     * @return a List that contains all founded parcels.
     * @throws IllegalArgumentException if the parameter is less than or equal to
     *                                  zero.
     * @see NewPostOfficeStorage#searchBoxes(Predicate)
     */
    @Override
    public List<Box> getAllWeightLessThan(double weight) {
        // place your code here
        if (weight <= 0) {
            throw new IllegalArgumentException();
        }
        Predicate<Box> predicate = new Predicate<Box>() {
            @Override
            public boolean test(Box box) {
                return box.getWeight() < weight;
            }
        };
        return searchBoxes(predicate);
    }

    /**
     * Selects all parcels whose cost is greater than the parameter value.
     *
     * @param cost the cost of a box
     * @return a List that contains all founded parcels.
     * @throws NullPointerException     if the parameter is {@code null}.
     * @throws IllegalArgumentException if the parameter is less than zero.
     * @see NewPostOfficeStorage#searchBoxes(Predicate)
     */
    @Override
    public List<Box> getAllCostGreaterThan(BigDecimal cost) {
        // place your code here
        if (cost == null) {
            throw new NullPointerException();
        }
        if (cost.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException();
        }
        Predicate<Box> predicate = new Predicate<Box>() {
            @Override
            public boolean test(Box box) {
                return box.getCost().compareTo(cost) > 0;
            }
        };
        return searchBoxes(predicate);
    }

    /**
     * Selects all parcels whose volume is greater than or equal to the parameter
     * value.
     *
     * @param volume the volume of a box
     * @return a List that contains all founded parcels.
     * @throws IllegalArgumentException if the parameter is less than zero.
     * @see NewPostOfficeStorage#searchBoxes(Predicate)
     */
    @Override
    public List<Box> getAllVolumeGreaterOrEqual(double volume) {
        // place your code here
        if (volume < 0) {
            throw new IllegalArgumentException();
        }
        Predicate<Box> predicate = new Predicate<Box>() {
            @Override
            public boolean test(Box box) {
                return box.getVolume() >= volume;
            }
        };
        return searchBoxes(predicate);
    }

    /**
     * Searches parcels using a predicate. This method does not change the original
     * storage.
     *
     * @param predicate represents a predicate (boolean-valued function) of one
     *                  argument.
     * @return a List of selected boxes.
     * @throws NullPointerException if the parameter is {@code null}.
     */
    // List<Box> searchBoxes(Predicate<Box> predicate);

    @Override
    public List<Box> searchBoxes(Predicate<Box> predicate) {
        // place your code here
        if (predicate == null) {
            throw new NullPointerException();
        }
        List<Box> result = new LinkedList<>();
        ListIterator<Box> iterator = parcels.listIterator();
        while (iterator.hasNext()) {
            Box current = iterator.next();
            if (predicate.test(current)) {
                result.add(current);
            }
        }

        return result;
    }

    /**
     * Updates the {@code office} field in each box of this storage.
     *
     * @param predicate       represents a predicate (boolean-valued function) of
     *                        one argument.
     * @param newOfficeNumber the office number to set.
     * @throws NullPointerException     if {@code boxes} the predicate is null.
     * @throws IllegalArgumentException if {@code newOfficeNumber} is negative or
     *                                  equals to zero.
     */
    @Override
    public void updateOfficeNumber(Predicate<Box> predicate, int newOfficeNumber) {
        // place your code here
        if (predicate == null) {
            throw new NullPointerException();
        }
        if (newOfficeNumber <= 0) {
            throw new IllegalArgumentException();
        }
        ListIterator<Box> iterator = parcels.listIterator();
        while (iterator.hasNext()) {
            Box current = iterator.next();
            if (predicate.test(current)) {
                current.setOfficeNumber(newOfficeNumber);
            }
        }
    }
}
