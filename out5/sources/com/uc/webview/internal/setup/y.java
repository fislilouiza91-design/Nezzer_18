package com.uc.webview.internal.setup;

import android.webkit.ValueCallback;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class y {
    public final ArrayList a = new ArrayList();

    public static void a(y yVar, int i) {
        synchronized (yVar.a) {
            try {
                if (yVar.a.isEmpty()) {
                    return;
                }
                Integer numValueOf = Integer.valueOf(i);
                Iterator it = yVar.a.iterator();
                while (it.hasNext()) {
                    ((ValueCallback) it.next()).onReceiveValue(numValueOf);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
