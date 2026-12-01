package com.uc.webview.internal.stats;

import android.text.TextUtils;
import com.uc.webview.base.timing.StartupTimingKeys;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i {
    public final f a;
    public final com.uc.webview.base.timing.c b;

    public i(f fVar) {
        this.a = fVar == null ? new f(null) : fVar;
        this.b = (com.uc.webview.base.timing.c) com.uc.webview.base.timing.d.a(StartupTimingKeys.START);
    }

    public final void a(int i) {
        f fVar = this.a;
        String str = (String) com.uc.webview.base.timing.d.a(i);
        fVar.getClass();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        fVar.b.put(Integer.valueOf(i), str);
    }

    public final void b(int i, boolean z) {
        com.uc.webview.base.timing.c cVar = (com.uc.webview.base.timing.c) com.uc.webview.base.timing.d.a(i);
        if (cVar == null) {
            return;
        }
        f fVar = this.a;
        com.uc.webview.base.timing.b bVar = this.b.a;
        com.uc.webview.base.timing.b bVar2 = z ? cVar.b : cVar.a;
        long j = (bVar == null || bVar2 == null) ? 0L : bVar2.a - bVar.a;
        if (j <= 0) {
            fVar.getClass();
        } else {
            (z ? fVar.d : fVar.c).put(Integer.valueOf(i), Long.valueOf(j));
        }
    }

    public final void a(int i, boolean z) {
        if (((com.uc.webview.base.timing.c) com.uc.webview.base.timing.d.a(i)) == null) {
            return;
        }
        b(i, false);
        if (z) {
            b(i, true);
        }
    }
}
