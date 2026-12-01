package ax1;

import kotlin.PublishedApi;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@PublishedApi
public abstract class g implements Runnable {

    @JvmField
    public long a;

    @JvmField
    @NotNull
    public h b;

    public g(long j, @NotNull h hVar) {
        this.a = j;
        this.b = hVar;
    }

    public g() {
        this(0L, j.g);
    }
}
