package com.example.registrodesuperheroes;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

public class Superhero implements Parcelable {
    private String name;
    private String alterEgo;
    private String bio;
    private float power;
    private byte[] image; // Campo para la imagen

    // Constructor principal con imagen
    public Superhero(String name, String alterEgo, String bio, float power, byte[] image) {
        this.name = name;
        this.alterEgo = alterEgo;
        this.bio = bio;
        this.power = power;
        this.image = image;
    }

    // Constructor secundario sin imagen (para compatibilidad)
    public Superhero(String name, String alterEgo, String bio, float power) {
        this(name, alterEgo, bio, power, null);
    }

    // Constructor que lee desde un Parcel
    protected Superhero(Parcel in) {
        name = in.readString();
        alterEgo = in.readString();
        bio = in.readString();
        power = in.readFloat();
        image = in.createByteArray(); // Leer el array de bytes de la imagen
    }

    public static final Creator<Superhero> CREATOR = new Creator<Superhero>() {
        @Override
        public Superhero createFromParcel(Parcel in) {
            return new Superhero(in);
        }

        @Override
        public Superhero[] newArray(int size) {
            return new Superhero[size];
        }
    };

    // Getters
    public String getName() { return name; }
    public String getAlterEgo() { return alterEgo; }
    public String getBio() { return bio; }
    public float getPower() { return power; }
    public byte[] getImage() { return image; } // Getter para la imagen

    @Override
    public int describeContents() {
        return 0;
    }

    // Método para escribir en un Parcel
    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(name);
        dest.writeString(alterEgo);
        dest.writeString(bio);
        dest.writeFloat(power);
        dest.writeByteArray(image); // Escribir el array de bytes de la imagen
    }
}
