package io.reactivex.internal.operators.completable;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.c;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oh1.h;
import oh1.i;
import oh1.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements uu1.b, com.google.android.datatransport.runtime.dagger.internal.b {
    public final Object a;
    public final Object b;

    public /* synthetic */ a(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    public Object get() {
        return new j((Context) ((c) this.a).a, (h) ((i) this.b).get());
    }

    @Override // uu1.b
    public void onComplete() {
        ((uu1.b) this.b).onComplete();
    }

    @Override // uu1.b
    public void onError(Throwable th) {
        ((uu1.b) this.b).onError(th);
    }

    @Override // uu1.b
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.replace((AtomicReference) this.a, bVar);
    }
}
