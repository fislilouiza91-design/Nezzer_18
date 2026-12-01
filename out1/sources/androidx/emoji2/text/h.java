package androidx.emoji2.text;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h extends EmojiCompat.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EmojiCompat.g f2335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f2336b;

    public h(EmojiCompat.g gVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f2335a = gVar;
        this.f2336b = threadPoolExecutor;
    }

    @Override // androidx.emoji2.text.EmojiCompat.g
    public final void a(@Nullable Throwable th2) {
        ThreadPoolExecutor threadPoolExecutor = this.f2336b;
        try {
            this.f2335a.a(th2);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // androidx.emoji2.text.EmojiCompat.g
    public final void b(@NonNull n nVar) {
        ThreadPoolExecutor threadPoolExecutor = this.f2336b;
        try {
            this.f2335a.b(nVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
