package androidx.p004work.multiprocess;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.p004work.impl.utils.futures.SettableFuture;
import h1.a;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class RemoteClientUtils {
    public static final a<byte[], Void> sVoidMapper = new a<byte[], Void>() { // from class: androidx.work.multiprocess.RemoteClientUtils.1
        @Override // h1.a
        public Void apply(byte[] bArr) {
            return null;
        }
    };

    private RemoteClientUtils() {
    }

    @NonNull
    public static <I, O> yj1.a<O> map(@NonNull final yj1.a<I> aVar, @NonNull final a<I, O> aVar2, @NonNull Executor executor) {
        final SettableFuture settableFutureCreate = SettableFuture.create();
        aVar.addListener(new Runnable() { // from class: androidx.work.multiprocess.RemoteClientUtils.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    settableFutureCreate.set(aVar2.apply(aVar.get()));
                } catch (Throwable th2) {
                    th = th2;
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        th = cause;
                    }
                    settableFutureCreate.setException(th);
                }
            }
        }, executor);
        return settableFutureCreate;
    }
}
