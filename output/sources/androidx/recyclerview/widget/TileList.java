package androidx.recyclerview.widget;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
class TileList<T> {
    Tile<T> mLastAccessedTile;
    final int mTileSize;
    private final SparseArray<Tile<T>> mTiles = new SparseArray<>(10);

    public static class Tile<T> {
        public int mItemCount;
        public final T[] mItems;
        Tile<T> mNext;
        public int mStartPosition;

        public Tile(@NonNull Class<T> cls, int i12) {
            this.mItems = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i12));
        }

        public boolean containsPosition(int i12) {
            int i13 = this.mStartPosition;
            return i13 <= i12 && i12 < i13 + this.mItemCount;
        }

        public T getByPosition(int i12) {
            return this.mItems[i12 - this.mStartPosition];
        }
    }

    public TileList(int i12) {
        this.mTileSize = i12;
    }

    public Tile<T> addOrReplace(Tile<T> tile) {
        int iIndexOfKey = this.mTiles.indexOfKey(tile.mStartPosition);
        if (iIndexOfKey < 0) {
            this.mTiles.put(tile.mStartPosition, tile);
            return null;
        }
        Tile<T> tileValueAt = this.mTiles.valueAt(iIndexOfKey);
        this.mTiles.setValueAt(iIndexOfKey, tile);
        if (this.mLastAccessedTile == tileValueAt) {
            this.mLastAccessedTile = tile;
        }
        return tileValueAt;
    }

    public void clear() {
        this.mTiles.clear();
    }

    public Tile<T> getAtIndex(int i12) {
        if (i12 < 0 || i12 >= this.mTiles.size()) {
            return null;
        }
        return this.mTiles.valueAt(i12);
    }

    public T getItemAt(int i12) {
        Tile<T> tile = this.mLastAccessedTile;
        if (tile == null || !tile.containsPosition(i12)) {
            int iIndexOfKey = this.mTiles.indexOfKey(i12 - (i12 % this.mTileSize));
            if (iIndexOfKey < 0) {
                return null;
            }
            this.mLastAccessedTile = this.mTiles.valueAt(iIndexOfKey);
        }
        return this.mLastAccessedTile.getByPosition(i12);
    }

    public Tile<T> removeAtPos(int i12) {
        Tile<T> tile = this.mTiles.get(i12);
        if (this.mLastAccessedTile == tile) {
            this.mLastAccessedTile = null;
        }
        this.mTiles.delete(i12);
        return tile;
    }

    public int size() {
        return this.mTiles.size();
    }
}
