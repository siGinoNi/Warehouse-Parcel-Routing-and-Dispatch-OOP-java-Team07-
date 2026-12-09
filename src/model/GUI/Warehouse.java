package model.GUI;

import java.util.ArrayList;
import model.Parcel;

public class Warehouse {
    private final Parcel[][][] storage = new Parcel[3][2][4];
    private final ArrayList<Parcel> parcels = new ArrayList<>();

    public boolean registerParcel(Parcel parcel, int zone, int bay, int slot) {
        if (parcel == null) {
            throw new IllegalArgumentException("Parcel cannot be null.");
        }

        if (zone < 0 || zone >= 3 ||
            bay < 0 || bay >= 2 ||
            slot < 0 || slot >= 4) {
            throw new IllegalArgumentException("Invalid storage location.");
        }

        if (findParcel(parcel.getId()) != null) {
            throw new IllegalArgumentException("Parcel ID already exists.");
        }

        if (storage[zone][bay][slot] != null) {
            return false;
        }

        storage[zone][bay][slot] = parcel;
        parcels.add(parcel);
        return true;
    }

    public Parcel findParcel(int id) {
        for (int zone = 0; zone < storage.length; zone++) {
            for (int bay = 0; bay < storage[zone].length; bay++) {
                for (int slot = 0; slot < storage[zone][bay].length; slot++) {
                    Parcel parcel = storage[zone][bay][slot];

                    if (parcel != null && parcel.getId() == id) {
                        return parcel;
                    }
                }
            }
        }

        return null;
    }

    public ArrayList<Parcel> getParcels() {
        return new ArrayList<>(parcels);
    }
}
