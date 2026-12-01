package kotlinx.coroutines;

import com.taobao.tao.util.OssImageUrlStrategy;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f1 extends h {

    @NotNull
    public final kv1.l<Throwable, kotlin.l> a;

    /* JADX WARN: Multi-variable type inference failed */
    public f1(@NotNull kv1.l<? super Throwable, kotlin.l> lVar) {
        this.a = lVar;
    }

    @Override // kotlinx.coroutines.h
    public final void e(@Nullable Throwable th) {
        this.a.invoke(th);
    }

    @Override // kv1.l
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        e((Throwable) obj);
        return kotlin.l.a;
    }

    @NotNull
    public final String toString() {
        return "InvokeOnCancel[" + this.a.getClass().getSimpleName() + OssImageUrlStrategy.FIRST_LEVEL_CONCAT + g0.a(this) + ']';
    }
}
