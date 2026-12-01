package androidx.core.os;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class x<T> implements Parcelable.ClassLoaderCreator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y<T> f2390a;

    public x(y<T> yVar) {
        this.f2390a = yVar;
    }

    @Override // android.os.Parcelable.Creator
    public final T createFromParcel(Parcel parcel) {
        return this.f2390a.createFromParcel(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public final T[] newArray(int i12) {
        return this.f2390a.newArray(i12);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final T createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return this.f2390a.createFromParcel(parcel, classLoader);
    }
}
