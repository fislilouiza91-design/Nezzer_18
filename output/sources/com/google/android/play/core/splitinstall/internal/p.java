package com.google.android.play.core.splitinstall.internal;

import android.app.Application;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p implements s {
    public static int b(float f12) {
        Application applicationA = am1.d.f654b.a();
        if (applicationA == null) {
            return 0;
        }
        return (int) (f12 * applicationA.getResources().getDisplayMetrics().density);
    }

    @Override // com.google.android.play.core.splitinstall.internal.s
    public Object[] a(Object obj, ArrayList arrayList, File file, ArrayList arrayList2) {
        return (Object[]) i0.g(obj, "makeDexElements", ArrayList.class, arrayList, file, ArrayList.class, arrayList2);
    }
}
