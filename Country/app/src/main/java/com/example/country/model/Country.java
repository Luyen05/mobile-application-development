package com.example.country.model;

import android.os.Parcel;
import android.os.Parcelable;

public class Country implements Parcelable {

    private int flagResId;
    private String name;
    private long population;

    public Country(int flagResId, String name, long population) {
        this.flagResId = flagResId;
        this.name = name;
        this.population = population;
    }

    protected Country(Parcel in) {
        flagResId = in.readInt();
        name = in.readString();
        population = in.readLong();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(flagResId);
        dest.writeString(name);
        dest.writeLong(population);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Country> CREATOR = new Creator<Country>() {
        @Override
        public Country createFromParcel(Parcel in) {
            return new Country(in);
        }

        @Override
        public Country[] newArray(int size) {
            return new Country[size];
        }
    };

    // getter / setter

    public int getFlagResId() {
        return flagResId;
    }

    public String getName() {
        return name;
    }

    public long getPopulation() {
        return population;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPopulation(int population) {
        this.population = population;
    }
}
