package nh1;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o implements com.google.android.datatransport.runtime.dagger.internal.b<Executor> {

    public static final class a {
        public static final o a = new o();
    }

    public final Object get() {
        return new q(Executors.newSingleThreadExecutor());
    }
}
