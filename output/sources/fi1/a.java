package fi1;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.g;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public final class a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadFactory f52857b = Executors.defaultThreadFactory();

    @KeepForSdk
    public a(@NonNull String str) {
        g.j(str, "Name must not be null");
        this.f52856a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    @NonNull
    public final Thread newThread(@NonNull Runnable runnable) {
        Thread threadNewThread = this.f52857b.newThread(new b(runnable));
        threadNewThread.setName(this.f52856a);
        return threadNewThread;
    }
}
