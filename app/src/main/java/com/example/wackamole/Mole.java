package com.example.wackamole;

import android.widget.ImageView;

/** Represents a single mole hole in the 3x3 grid. */
public class Mole {

    private final int index;
    private final ImageView imageView;
    private boolean isVisible;

    /**
     * Creates a mole bound to a specific grid cell.
     *
     * @param index     the position of this mole in the grid (0-8)
     * @param imageView the ImageView representing this hole
     */
    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        this.isVisible = false;
    }

    public int getIndex() {
        return index;
    }

    public ImageView getImageView() {
        return imageView;
    }

    public boolean isVisible() {
        return isVisible;
    }

    public void setVisible(boolean visible) {
        this.isVisible = visible;
    }
}
