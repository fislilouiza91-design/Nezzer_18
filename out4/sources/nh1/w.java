package nh1;

import com.google.android.datatransport.runtime.dagger.Component;
import java.io.Closeable;
import java.io.IOException;
import javax.inject.Singleton;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Singleton
@Component(modules = {oh1.e.class, th1.f.class, n.class, rh1.g.class, rh1.e.class, vh1.b.class})
public abstract class w implements Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ((th1.d) ((k) this).e.get()).close();
    }
}
