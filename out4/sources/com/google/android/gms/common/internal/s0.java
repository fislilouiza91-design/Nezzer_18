package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s0 implements Handler.Callback {
    public final /* synthetic */ t0 a;

    public /* synthetic */ s0(t0 t0Var) {
        this.a = t0Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            synchronized (this.a.d) {
                try {
                    p0 p0Var = (p0) message.obj;
                    r0 r0Var = (r0) this.a.d.get(p0Var);
                    if (r0Var != null && r0Var.a.isEmpty()) {
                        if (r0Var.c) {
                            r0Var.g.f.removeMessages(1, r0Var.e);
                            t0 t0Var = r0Var.g;
                            t0Var.g.c(t0Var.e, r0Var);
                            r0Var.c = false;
                            r0Var.b = 2;
                        }
                        this.a.d.remove(p0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        synchronized (this.a.d) {
            try {
                p0 p0Var2 = (p0) message.obj;
                r0 r0Var2 = (r0) this.a.d.get(p0Var2);
                if (r0Var2 != null && r0Var2.b == 3) {
                    String.valueOf(p0Var2);
                    new Exception();
                    ComponentName componentName = r0Var2.f;
                    if (componentName == null) {
                        componentName = p0Var2.c;
                    }
                    if (componentName == null) {
                        String str = p0Var2.b;
                        g.i(str);
                        componentName = new ComponentName(str, "unknown");
                    }
                    r0Var2.onServiceDisconnected(componentName);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }
}
