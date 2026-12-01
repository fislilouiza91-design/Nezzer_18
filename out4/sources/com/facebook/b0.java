package com.facebook;

import android.os.Handler;
import com.facebook.internal.q0;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b0 {

    @Nullable
    public final Handler a;

    @NotNull
    public final GraphRequest b;
    public final long c;
    public long d;
    public long e;
    public long f;

    public b0(@Nullable Handler handler, @NotNull GraphRequest graphRequest) {
        kotlin.jvm.internal.i.f(graphRequest, ProtocolConst.KEY_REQUEST);
        this.a = handler;
        this.b = graphRequest;
        p pVar = p.a;
        q0.g();
        this.c = p.i.get();
    }

    public final void a() {
        long j = this.d;
        if (j > this.e) {
            GraphRequest.b bVar = this.b.g;
            long j2 = this.f;
            if (j2 <= 0 || !(bVar instanceof GraphRequest.e)) {
                return;
            }
            Handler handler = this.a;
            if ((handler == null ? null : Boolean.valueOf(handler.post(new com.aliexpress.android.moduleaidetail.ui.event.j(bVar, j, j2)))) == null) {
                ((GraphRequest.e) bVar).b();
            }
            this.e = this.d;
        }
    }
}
