package kotlinx.coroutines.selects;

import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nRunnable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Runnable.kt\nkotlinx/coroutines/RunnableKt$Runnable$1\n+ 2 OnTimeout.kt\nkotlinx/coroutines/selects/OnTimeout\n*L\n1#1,18:1\n57#2,2:19\n*E\n"})
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f60168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f60169b;

    public a(i iVar, b bVar) {
        this.f60168a = iVar;
        this.f60169b = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f60168a.d(this.f60169b, kotlin.l.f58020a);
    }
}
