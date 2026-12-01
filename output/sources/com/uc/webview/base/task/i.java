package com.uc.webview.base.task;

import android.os.SystemClock;
import android.taobao.windvane.extra.uc.v;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f49252a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f49253b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f49254c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f49255d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f49256e = new AtomicBoolean(false);

    public static void a(String str, Runnable runnable, u1 u1Var, long j12) {
        e eVar = new e(str, runnable);
        if (u1Var != null) {
            eVar.f49253b = u1Var;
        }
        if (j12 > 0) {
            eVar.f49255d = true;
            eVar.a(j12);
        } else {
            eVar.f49255d = true;
            eVar.a(0L);
        }
    }

    public abstract void b();

    public abstract String c();

    public int d() {
        return -1;
    }

    public final i a(long j12) {
        if (this.f49255d) {
            this.f49254c = l.a(this, j12);
            return this;
        }
        try {
            call();
            th = null;
        } catch (Throwable th2) {
            th = th2;
        }
        h hVar = this.f49252a;
        if (hVar.f49251f == null && th != null) {
            hVar.f49251f = new UCKnownException(th);
        }
        UCKnownException uCKnownException = this.f49252a.f49251f;
        if (uCKnownException == null) {
            return this;
        }
        throw uCKnownException;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final h call() {
        TraceEvent traceEventScoped;
        this.f49252a.f49247b = System.currentTimeMillis();
        this.f49252a.f49248c = SystemClock.currentThreadTimeMillis();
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
            } catch (Throwable th2) {
                if (traceEventScoped != null) {
                    try {
                        traceEventScoped.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (UCKnownException e12) {
            this.f49252a.f49251f = e12;
        } catch (Throwable th4) {
            this.f49252a.f49251f = new UCKnownException(th4);
        }
        h hVar = this.f49252a;
        boolean z12 = hVar.f49251f == null;
        hVar.f49249d = System.currentTimeMillis();
        this.f49252a.f49250e = SystemClock.currentThreadTimeMillis();
        this.f49256e.set(true);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z12 ? "onSuccess" : "onFailed");
        sb2.append(" wait:");
        h hVar2 = this.f49252a;
        sb2.append(hVar2.f49247b - hVar2.f49246a);
        sb2.append(", run:");
        h hVar3 = this.f49252a;
        sb2.append(hVar3.f49249d - hVar3.f49247b);
        sb2.append(MMYYInputEditText.Separator);
        h hVar4 = this.f49252a;
        String strA = com.facebook.m.a(hVar4.f49250e, hVar4.f49248c, sb2);
        if (!z12) {
            if (ErrorCode.isUnknownError(this.f49252a.f49251f.errCode())) {
                Log.w(c(), strA, this.f49252a.f49251f);
            } else {
                String strC = c();
                StringBuilder sbB = v.b(strA, ", error:");
                sbB.append(this.f49252a.f49251f.errMsg());
                Log.w(strC, sbB.toString());
            }
        } else {
            Log.i(c(), strA);
        }
        g gVar = this.f49253b;
        if (gVar != null) {
            if (z12) {
                gVar.a();
            } else {
                gVar.a(this.f49252a.f49251f);
            }
        }
        return this.f49252a;
    }
}
