package com.google.android.play.core.splitinstall.internal;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v implements w, vh1.a {
    @Override // com.google.android.play.core.splitinstall.internal.w
    public Object[] a(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        return (Object[]) i0.g(obj, "makePathElements", List.class, arrayList, null, List.class, arrayList2);
    }

    @Override // vh1.a
    public long c() {
        return SystemClock.elapsedRealtime();
    }
}
