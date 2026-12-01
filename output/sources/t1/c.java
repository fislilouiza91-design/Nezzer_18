package t1;

import android.os.Handler;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final o1.e.a f68679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Handler f68680b;

    public c(@NonNull o1.e.a aVar, @NonNull Handler handler) {
        this.f68679a = aVar;
        this.f68680b = handler;
    }

    public final void a(@NonNull k.a aVar) {
        int i12 = aVar.f68702b;
        o1.e.a aVar2 = this.f68679a;
        Handler handler = this.f68680b;
        if (i12 == 0) {
            handler.post(new a(aVar2, aVar.f68701a));
        } else {
            handler.post(new b(aVar2, i12));
        }
    }
}
