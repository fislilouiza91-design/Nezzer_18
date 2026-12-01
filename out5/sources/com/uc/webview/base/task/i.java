package com.uc.webview.base.task;

import android.os.SystemClock;
import android.taobao.windvane.extra.uc.v;
import com.taobao.message.msgboxtree.engine.FullExecuteInfo;
import com.uc.webview.base.ErrorCode;
import com.uc.webview.base.Log;
import com.uc.webview.base.UCKnownException;
import com.uc.webview.base.timing.TraceEvent;
import com.uc.webview.internal.setup.component.u1;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class i implements Callable {
    public final h a = new h();
    public g b = null;
    public f c = null;
    public boolean d = true;
    public final AtomicBoolean e = new AtomicBoolean(false);

    public static void a(String str, Runnable runnable, u1 u1Var, long j) {
        e eVar = new e(str, runnable);
        if (u1Var != null) {
            eVar.b = u1Var;
        }
        if (j > 0) {
            eVar.d = true;
            eVar.a(j);
        } else {
            eVar.d = true;
            eVar.a(0L);
        }
    }

    public abstract void b();

    public abstract String c();

    public int d() {
        return -1;
    }

    public final i a(long j) {
        if (this.d) {
            this.c = l.a(this, j);
            return this;
        }
        try {
            call();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        h hVar = this.a;
        if (hVar.f == null && th != null) {
            hVar.f = new UCKnownException(th);
        }
        UCKnownException uCKnownException = this.a.f;
        if (uCKnownException == null) {
            return this;
        }
        throw uCKnownException;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final h call() {
        TraceEvent traceEventScoped;
        this.a.b = System.currentTimeMillis();
        this.a.c = SystemClock.currentThreadTimeMillis();
        Log.i(c(), FullExecuteInfo.OperationRecorder.OP_ON_START);
        try {
            if (d() != -1) {
                traceEventScoped = TraceEvent.scoped(d());
            } else {
                traceEventScoped = TraceEvent.scoped(c());
            }
            try {
                b();
                if (traceEventScoped != null) {
                    traceEventScoped.close();
                }
            } catch (Throwable th) {
                if (traceEventScoped != null) {
                    try {
                        traceEventScoped.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (UCKnownException e) {
            this.a.f = e;
        } catch (Throwable th3) {
            this.a.f = new UCKnownException(th3);
        }
        h hVar = this.a;
        boolean z = hVar.f == null;
        hVar.d = System.currentTimeMillis();
        this.a.e = SystemClock.currentThreadTimeMillis();
        this.e.set(true);
        StringBuilder sb = new StringBuilder();
        sb.append(z ? "onSuccess" : "onFailed");
        sb.append(" wait:");
        h hVar2 = this.a;
        sb.append(hVar2.b - hVar2.a);
        sb.append(", run:");
        h hVar3 = this.a;
        sb.append(hVar3.d - hVar3.b);
        sb.append("/");
        h hVar4 = this.a;
        String strA = com.facebook.m.a(hVar4.e, hVar4.c, sb);
        if (!z) {
            if (ErrorCode.isUnknownError(this.a.f.errCode())) {
                Log.w(c(), strA, this.a.f);
            } else {
                String strC = c();
                StringBuilder sbB = v.b(strA, ", error:");
                sbB.append(this.a.f.errMsg());
                Log.w(strC, sbB.toString());
            }
        } else {
            Log.i(c(), strA);
        }
        g gVar = this.b;
        if (gVar != null) {
            if (z) {
                gVar.a();
            } else {
                gVar.a(this.a.f);
            }
        }
        return this.a;
    }
}
