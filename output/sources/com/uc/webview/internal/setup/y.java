package com.uc.webview.internal.setup;

import android.webkit.ValueCallback;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f49812a = new ArrayList();

    public static void a(y yVar, int i12) {
        synchronized (yVar.f49812a) {
            try {
                if (yVar.f49812a.isEmpty()) {
                    return;
                }
                Integer numValueOf = Integer.valueOf(i12);
                Iterator it = yVar.f49812a.iterator();
                while (it.hasNext()) {
                    ((ValueCallback) it.next()).onReceiveValue(numValueOf);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
