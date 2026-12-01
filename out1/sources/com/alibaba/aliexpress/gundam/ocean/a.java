package com.alibaba.aliexpress.gundam.ocean;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile a f7780b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HandlerC0068a f7781a;

    /* JADX INFO: renamed from: com.alibaba.aliexpress.gundam.ocean.a$a, reason: collision with other inner class name */
    public static class HandlerC0068a extends Handler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.os.Handler
        public final void dispatchMessage(Message message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-181961002")) {
                iSurgeon.surgeon$dispatch("-181961002", new Object[]{this, message});
                return;
            }
            try {
                super.dispatchMessage(message);
            } catch (Throwable th2) {
                l.d("GdmHandlerManager", th2, new Object[0]);
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1232134460")) {
                iSurgeon.surgeon$dispatch("-1232134460", new Object[]{this, message});
            } else {
                super.handleMessage(message);
            }
        }
    }

    public a() {
        new Handler(Looper.getMainLooper());
        this.f7781a = new HandlerC0068a(a0.b("gdm-worker-thread").getLooper());
    }

    public static a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1790234417")) {
            return (a) iSurgeon.surgeon$dispatch("-1790234417", new Object[0]);
        }
        if (f7780b == null) {
            synchronized (a.class) {
                try {
                    if (f7780b == null) {
                        f7780b = new a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f7780b;
    }

    public final void b(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1308448492")) {
            iSurgeon.surgeon$dispatch("-1308448492", new Object[]{this, runnable});
        } else {
            this.f7781a.post(runnable);
        }
    }
}
