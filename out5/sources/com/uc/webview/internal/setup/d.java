package com.uc.webview.internal.setup;

import com.uc.webview.base.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ h c;

    public d(h hVar, int i, boolean z) {
        this.c = hVar;
        this.a = i;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.c;
        int i = this.a;
        boolean z = this.b;
        synchronized (hVar.c) {
            try {
                if (hVar.g == null) {
                    return;
                }
                int i2 = hVar.c.get();
                StringBuilder sb = new StringBuilder("onInitNative");
                sb.append(z ? "F" : "S");
                sb.append(": ");
                String string = sb.toString();
                Log.d("NCD", string + i + ", now:" + i2);
                boolean z2 = (i2 & i) != 0;
                if (z) {
                    if (!z2) {
                        Log.d("NCD", string + "invalid");
                        return;
                    }
                    hVar.c.set(i ^ i2);
                    if (hVar.c.get() == 0 && !hVar.f) {
                        f fVar = hVar.g;
                        fVar.getClass();
                        Log.d("NCD", "CFlag: fin");
                        com.uc.webview.base.io.h.b(fVar.d, "NCD-f");
                    }
                } else {
                    if (z2) {
                        Log.d("NCD", string + "repeat");
                        return;
                    }
                    hVar.c.set(i | i2);
                    if (hVar.c.get() != 0) {
                        f fVar2 = hVar.g;
                        fVar2.getClass();
                        Log.d("NCD", "CFlag: sta");
                        com.uc.webview.base.io.h.a(fVar2.d, "NCD-s");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
