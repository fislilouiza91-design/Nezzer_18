package com.uc.webview.internal.stats;

import android.text.TextUtils;
import com.uc.webview.base.timing.StartupTimingKeys;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f49842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.uc.webview.base.timing.c f49843b;

    public i(f fVar) {
        this.f49842a = fVar == null ? new f(null) : fVar;
        this.f49843b = (com.uc.webview.base.timing.c) com.uc.webview.base.timing.d.a(StartupTimingKeys.START);
    }

    public final void a(int i12) {
        f fVar = this.f49842a;
        String str = (String) com.uc.webview.base.timing.d.a(i12);
        fVar.getClass();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        fVar.f49833b.put(Integer.valueOf(i12), str);
    }

    public final void b(int i12, boolean z12) {
        com.uc.webview.base.timing.c cVar = (com.uc.webview.base.timing.c) com.uc.webview.base.timing.d.a(i12);
        if (cVar == null) {
            return;
        }
        f fVar = this.f49842a;
        com.uc.webview.base.timing.b bVar = this.f49843b.f49271a;
        com.uc.webview.base.timing.b bVar2 = z12 ? cVar.f49272b : cVar.f49271a;
        long j12 = (bVar == null || bVar2 == null) ? 0L : bVar2.f49270a - bVar.f49270a;
        if (j12 <= 0) {
            fVar.getClass();
        } else {
            (z12 ? fVar.f49835d : fVar.f49834c).put(Integer.valueOf(i12), Long.valueOf(j12));
        }
    }

    public final void a(int i12, boolean z12) {
        if (((com.uc.webview.base.timing.c) com.uc.webview.base.timing.d.a(i12)) == null) {
            return;
        }
        b(i12, false);
        if (z12) {
            b(i12, true);
        }
    }
}
