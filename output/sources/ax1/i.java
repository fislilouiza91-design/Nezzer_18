package ax1;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.taobao.tao.util.OssImageUrlStrategy;
import kotlin.jvm.JvmField;
import kotlinx.coroutines.g0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    @NotNull
    public final Runnable f5314c;

    public i(@NotNull Runnable runnable, long j12, @NotNull h hVar) {
        super(j12, hVar);
        this.f5314c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f5314c.run();
        } finally {
            this.f5312b.getClass();
        }
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Task[");
        Runnable runnable = this.f5314c;
        sb2.append(runnable.getClass().getSimpleName());
        sb2.append(OssImageUrlStrategy.FIRST_LEVEL_CONCAT);
        sb2.append(g0.a(runnable));
        sb2.append(AVFSCacheConstants.COMMA_SEP);
        sb2.append(this.f5311a);
        sb2.append(AVFSCacheConstants.COMMA_SEP);
        sb2.append(this.f5312b);
        sb2.append(']');
        return sb2.toString();
    }
}
