package androidx.p004work.impl.constraints;

import androidx.annotation.MainThread;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface ConstraintListener<T> {
    @MainThread
    void onConstraintChanged(@Nullable T t7);
}
