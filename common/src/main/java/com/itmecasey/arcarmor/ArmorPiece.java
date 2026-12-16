package com.itmecasey.arcarmor;

/** The four pieces and each one's share of its tier's absorption, in percent. */
public enum ArmorPiece {
    HELMET(15), CHESTPLATE(40), LEGGINGS(30), BOOTS(15);

    public final int share;

    ArmorPiece(int share) {
        this.share = share;
    }
}
