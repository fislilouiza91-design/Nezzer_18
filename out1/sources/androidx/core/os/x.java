package androidx.core.os;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class x<T> implements Parcelable.ClassLoaderCreator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y<T> f1862a;

    public x(y<T> yVar) {
        this.f1862a = yVar;
    }

    @Override // android.os.Parcelable.Creator
    public final T createFromParcel(Parcel parcel) {
        return this.f1862a.createFromParcel(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public final T[] newArray(int i10) {
        return this.f1862a.newArray(i10);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final T createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return this.f1862a.createFromParcel(parcel, classLoader);
    }
}
