package com.aliexpress.android.globalhouyi.trigger;

import android.os.Looper;
import android.os.SystemClock;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.aliexpress.android.globalhouyi.layermanager.PopRequest;
import com.aliexpress.android.globalhouyi.norm.IUserCheckRequestListener;
import com.aliexpress.android.globalhouyi.track.module.OnePopModule;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.event.AHEAeMtopRequestEventHandler;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d implements IUserCheckRequestListener, b61.f {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d(Object obj, Object obj2, Object obj3) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IUserCheckRequestListener
    public void onFinished(boolean z, String str, final OnePopModule.OnePopLoseReasonCode onePopLoseReasonCode, final String str2, String str3, final Map map) {
        final String str4;
        final boolean z2;
        final k kVar = (k) this.b;
        final h hVar = (h) this.a;
        hVar.getClass();
        try {
            t30.f.f("startPopCheckRequest.FaceAdapter.sendUserCheckRequest.onFinished.shouldPop=%s uuid=%s", Boolean.valueOf(z), k.E(kVar));
            if (z) {
                str4 = str3;
            } else {
                kVar.i().B = onePopLoseReasonCode;
                kVar.i().C = str2;
                str4 = str3;
                kVar.i().D = str4;
            }
            if ((!z || kVar.l() == ((PopRequest.Status) this.c)) && kVar.f().equals(InternalTriggerController.f())) {
                z2 = z;
            } else {
                t30.f.f("startPopCheckRequest.FaceAdapter.sendUserCheckRequest.onFinished.keyCode check failed!!shouldPop=%s uuid=%s", Boolean.valueOf(z), k.E(kVar));
                kVar.i().B = OnePopModule.OnePopLoseReasonCode.MtopPreCheckFail;
                kVar.i().C = "switchPage";
                kVar.i().D = null;
                z2 = false;
            }
            Runnable runnable = new Runnable() { // from class: com.aliexpress.android.globalhouyi.trigger.g
                @Override // java.lang.Runnable
                public final void run() {
                    k kVar2 = kVar;
                    Map<String, Object> map2 = map;
                    OnePopModule.OnePopLoseReasonCode onePopLoseReasonCode2 = onePopLoseReasonCode;
                    String str5 = str2;
                    String str6 = str4;
                    h hVar2 = hVar;
                    hVar2.getClass();
                    try {
                        t30.f.f("startPopCheckRequest.FaceAdapter.sendUserCheckRequest.handler.UiThread.", new Object[0]);
                        kVar2.i().getClass();
                        kVar2.i().p = (SystemClock.elapsedRealtime() - kVar2.i().K) + InitSecurityBridge.BLANK_STRING;
                        kVar2.s(map2);
                        if (z2) {
                            kVar2.i().f = "true";
                            hVar2.j(kVar2);
                            return;
                        }
                        kVar2.i().f = "false";
                        kVar2.i().B = onePopLoseReasonCode2;
                        kVar2.i().C = str5;
                        kVar2.i().D = str6;
                        if (onePopLoseReasonCode2 == OnePopModule.OnePopLoseReasonCode.MtopPreCheckNoPop) {
                            l30.c.d(kVar2);
                        }
                        if (onePopLoseReasonCode2 == OnePopModule.OnePopLoseReasonCode.MtopPreCheckFail) {
                            l30.c.d(kVar2);
                            l30.c.e(kVar2);
                        }
                        hVar2.z(kVar2);
                    } catch (Throwable th) {
                        t30.f.h("startPopCheckRequest.onFinished.postMainThread.run.error", th);
                    }
                }
            };
            if (Looper.getMainLooper() != Looper.myLooper()) {
                hVar.e.post(runnable);
            } else {
                runnable.run();
            }
        } catch (Throwable th) {
            t30.f.h("startPopCheckRequest.onFinished.error", th);
        }
    }

    public void onTaskDone(b61.d dVar) {
        AHEAeMtopRequestEventHandler.lambda$requestMtop$1((String) this.a, (AHERuntimeContext) this.b, (String) this.c, (hc.d) dVar);
    }
}
