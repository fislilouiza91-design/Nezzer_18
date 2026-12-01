package com.google.android.play.core.splitinstall.internal;

import androidx.annotation.GuardedBy;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class y0 {

    @GuardedBy("this")
    public final HashSet a = new HashSet();

    public final synchronized void a(Object obj) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((vj1.a) it.next()).a(obj);
        }
    }
}
