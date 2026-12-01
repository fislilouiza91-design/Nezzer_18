package nh1;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o implements com.google.android.datatransport.runtime.dagger.internal.b<Executor> {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o f63046a = new o();
    }

    @Override // ev1.a
    public final Object get() {
        return new q(Executors.newSingleThreadExecutor());
    }
}
