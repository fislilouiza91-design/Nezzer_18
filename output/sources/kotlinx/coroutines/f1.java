package kotlinx.coroutines;

import com.taobao.tao.util.OssImageUrlStrategy;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f1 extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final kv1.l<Throwable, kotlin.l> f59920a;

    /* JADX WARN: Multi-variable type inference failed */
    public f1(@NotNull kv1.l<? super Throwable, kotlin.l> lVar) {
        this.f59920a = lVar;
    }

    @Override // kotlinx.coroutines.h
    public final void e(@Nullable Throwable th2) {
        this.f59920a.invoke(th2);
    }

    @Override // kv1.l
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        e((Throwable) obj);
        return kotlin.l.f58020a;
    }

    @NotNull
    public final String toString() {
        return "InvokeOnCancel[" + this.f59920a.getClass().getSimpleName() + OssImageUrlStrategy.FIRST_LEVEL_CONCAT + g0.a(this) + ']';
    }
}
