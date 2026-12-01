package retrofit2;

import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface b<T> extends Cloneable {
    void cancel();

    /* JADX INFO: renamed from: clone */
    b<T> mo231clone();

    z<T> execute() throws IOException;

    okhttp3.y h();

    boolean isCanceled();

    void s(d<T> dVar);
}
