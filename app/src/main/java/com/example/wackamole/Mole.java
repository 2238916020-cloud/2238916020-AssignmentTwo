package com.example.wackamole;

import android.widget.ImageView;

/**
 * Mole - represents a single mole hole in the 3x3 game grid.
 *
 * UML (Appendix D):
 *   Mole
 *   - index : int
 *   - imageView : ImageView
 *   - isVisible : boolean
 *   + Mole(index:int, imageView: ImageView)
 *   + getIndex() : int
 *   + getImageView() : ImageView
 *   + isVisible() : boolean
 *   + setVisible(visible:boolean)
 */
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

    /** @return the grid index of this mole */
    public int getIndex() {
        return index;
    }

    /** @return the ImageView associated with this mole */
    public ImageView getImageView() {
        return imageView;
    }

    /** @return true if the mole is currently visible */
    public boolean isVisible() {
        return isVisible;
    }

    /**
     * Updates mole visibility state. The ImageView image is changed by GameLogic
     * which owns the drawable resources; this class tracks the logical state.
     */
    public void setVisible(boolean visible) {
        this.isVisible = visible;
    }
}
