package com.google.android.play.core.splitinstall.internal;

import androidx.annotation.GuardedBy;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("this")
    public final HashSet f46314a = new HashSet();

    public final synchronized void a(Object obj) {
        Iterator it = this.f46314a.iterator();
        while (it.hasNext()) {
            ((vj1.a) it.next()).a(obj);
        }
    }
}
