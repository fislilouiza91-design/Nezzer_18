package t1;

import android.os.Handler;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final o1.e.a f15938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Handler f15939b;

    public c(@NonNull o1.e.a aVar, @NonNull Handler handler) {
        this.f15938a = aVar;
        this.f15939b = handler;
    }

    public final void a(@NonNull k.a aVar) {
        int i10 = aVar.f15961b;
        o1.e.a aVar2 = this.f15938a;
        Handler handler = this.f15939b;
        if (i10 == 0) {
            handler.post(new a(aVar2, aVar.f15960a));
        } else {
            handler.post(new b(aVar2, i10));
        }
    }
}
