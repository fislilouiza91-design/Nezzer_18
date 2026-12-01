package androidx.p004work.multiprocess;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"LambdaLast"})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface RemoteDispatcher<T> {
    void execute(@NonNull T t7, @NonNull IWorkManagerImplCallback iWorkManagerImplCallback) throws Throwable;
}
