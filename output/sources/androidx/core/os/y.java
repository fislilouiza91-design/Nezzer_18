package androidx.core.os;

import android.os.Parcel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Deprecated
public interface y<T> {
    T createFromParcel(Parcel parcel, ClassLoader classLoader);

    T[] newArray(int i12);
}
