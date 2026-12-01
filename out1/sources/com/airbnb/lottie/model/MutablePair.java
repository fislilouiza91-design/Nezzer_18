package com.airbnb.lottie.model;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.Pair;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class MutablePair<T> {

    @Nullable
    T first;

    @Nullable
    T second;

    private static boolean objectsEqual(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return objectsEqual(pair.f1868a, this.first) && objectsEqual(pair.f1869b, this.second);
    }

    public int hashCode() {
        T t7 = this.first;
        int iHashCode = t7 == null ? 0 : t7.hashCode();
        T t10 = this.second;
        return iHashCode ^ (t10 != null ? t10.hashCode() : 0);
    }

    public void set(T t7, T t10) {
        this.first = t7;
        this.second = t10;
    }

    public String toString() {
        return "Pair{" + String.valueOf(this.first) + " " + String.valueOf(this.second) + "}";
    }
}
