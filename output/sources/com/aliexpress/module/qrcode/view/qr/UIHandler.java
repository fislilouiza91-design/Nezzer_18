package com.aliexpress.module.qrcode.view.qr;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;
import com.google.zxing.g;
import px0.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class UIHandler extends Handler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AEBasicActivity f34976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f34977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public State f34978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HandlerThread f34979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f34980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f34981f;

    public enum State {
        PREVIEW,
        SUCCESS,
        DONE
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UIHandler(com.aliexpress.module.qrcode.view.c cVar, c cVar2) {
        this.f34976a = (AEBasicActivity) cVar;
        HandlerThread handlerThread = new HandlerThread("QRDecodeThread");
        this.f34979d = handlerThread;
        handlerThread.start();
        a aVar = new a(cVar, handlerThread.getLooper());
        this.f34980e = aVar;
        this.f34981f = aVar;
        this.f34978c = State.SUCCESS;
        this.f34977b = cVar2;
        cVar2.l();
        b();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1900787260")) {
            iSurgeon.surgeon$dispatch("-1900787260", new Object[]{this});
            return;
        }
        this.f34978c = State.DONE;
        this.f34977b.m();
        this.f34979d.quit();
        removeMessages(203);
        removeMessages(204);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1313544127")) {
            iSurgeon.surgeon$dispatch("1313544127", new Object[]{this});
            return;
        }
        if (this.f34976a == null || this.f34978c != State.SUCCESS) {
            return;
        }
        this.f34978c = State.PREVIEW;
        this.f34977b.f66035g = true;
        a aVar = this.f34980e;
        this.f34981f = aVar;
        this.f34977b.h(aVar);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.module.qrcode.view.c] */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "707522783")) {
            iSurgeon.surgeon$dispatch("707522783", new Object[]{this, message});
        }
        switch (message.what) {
            case 202:
                b();
                break;
            case 203:
                this.f34978c = State.SUCCESS;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (!InstrumentAPI.support(iSurgeon2, "1694751597")) {
                    this.f34976a.processDecodeSucceed((g) message.obj);
                } else {
                    iSurgeon2.surgeon$dispatch("1694751597", new Object[]{this, message});
                }
                break;
            case 204:
                this.f34978c = State.PREVIEW;
                this.f34977b.h(this.f34981f);
                break;
        }
    }
}
