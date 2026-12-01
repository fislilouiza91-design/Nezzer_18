package androidx.p001activity.result;

import android.annotation.SuppressLint;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import e1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class d<I> {
    @NonNull
    public abstract a<I, ?> a();

    public abstract void b(@SuppressLint({"UnknownNullness"}) Object obj);

    @MainThread
    public abstract void c();
}
