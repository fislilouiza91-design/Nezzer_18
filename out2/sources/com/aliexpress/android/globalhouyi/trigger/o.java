package com.aliexpress.android.globalhouyi.trigger;

import android.content.Intent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.globalhouyi.Domain;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(final String str, final int i, final List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1676499297")) {
            iSurgeon.surgeon$dispatch("1676499297", new Object[]{2, Integer.valueOf(i), str, list});
            return;
        }
        try {
            t30.k.p(new Runnable() { // from class: com.aliexpress.android.globalhouyi.trigger.l
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v3 */
                /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Serializable] */
                /* JADX WARN: Type inference failed for: r1v8 */
                /* JADX WARN: Type inference failed for: r2v0, types: [android.content.Intent] */
                @Override // java.lang.Runnable
                public final void run() {
                    int i2 = i;
                    String str2 = str;
                    try {
                        ?? intent = new Intent("com.alibaba.poplayer.PopLayer.action.out.CONFIG_UPDATED");
                        intent.putExtra("domain", Domain.toString(2));
                        intent.putExtra("sourceType", i2);
                        intent.putExtra("configVersion", str2);
                        List list2 = list;
                        intent.putExtra("configIndexIds", list2 != null ? list2.toArray() : 0);
                        l2.a.b(PopLayer.m().c()).d((Intent) intent);
                        t30.f.f("NativeEventDispatcher.NativeNotify.ConfigUpdated.", new Object[0]);
                    } catch (Throwable th) {
                        t30.f.h("NativeEventDispatcher.internalNotifyConfigUpdated.fail.", th);
                    }
                }
            });
        } catch (Throwable th) {
            t30.f.h("NativeEventDispatcher.internalNotifyConfigUpdated.AsyncTask.fail.", th);
        }
    }

    public static void b(PopLayerBaseView popLayerBaseView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-532632197")) {
            iSurgeon.surgeon$dispatch("-532632197", new Object[]{popLayerBaseView});
            return;
        }
        try {
            final String nativeNotifyInfo = popLayerBaseView.getNativeNotifyInfo();
            final boolean z = popLayerBaseView.getVisibility() == 0;
            final String str = InitSecurityBridge.BLANK_STRING;
            if (popLayerBaseView.getPopRequest() != null && (popLayerBaseView.getPopRequest() instanceof k)) {
                str = ((k) popLayerBaseView.getPopRequest()).w().json;
            }
            t30.k.p(new Runnable() { // from class: com.aliexpress.android.globalhouyi.trigger.n
                @Override // java.lang.Runnable
                public final void run() {
                    String str2 = nativeNotifyInfo;
                    boolean z2 = z;
                    String str3 = str;
                    try {
                        Intent intent = new Intent("com.alibaba.poplayer.PopLayer.action.out.CLOSE");
                        intent.putExtra("event", str2);
                        intent.putExtra("isVisible", z2);
                        intent.putExtra(ManifestProperty.FetchType.CONFIG, str3);
                        l2.a.b(PopLayer.m().c()).d(intent);
                        t30.f.f("NativeEventDispatcher.NativeNotify.dismiss.", new Object[0]);
                    } catch (Throwable th) {
                        t30.f.h("NativeEventDispatcher.InThread.internalNotifyDismissedIfPopLayerView.fail.", th);
                    }
                }
            });
        } catch (Throwable th) {
            t30.f.h("NativeEventDispatcher.internalNotifyDismissedIfPopLayerView.fail.", th);
        }
    }

    public static void c(PopLayerBaseView popLayerBaseView) {
        int i = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1261666893")) {
            iSurgeon.surgeon$dispatch("-1261666893", new Object[]{popLayerBaseView});
            return;
        }
        try {
            t30.k.p(new com.aliexpress.anc.core.container.e(popLayerBaseView, i));
        } catch (Throwable th) {
            t30.f.h("NativeEventDispatcher.internalNotifyDisplayedIfPopLayerView.AsyncTask.fail.", th);
        }
    }

    public static void d(PopLayerBaseView popLayerBaseView) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1304037331")) {
            iSurgeon.surgeon$dispatch("-1304037331", new Object[]{popLayerBaseView});
            return;
        }
        try {
            t30.k.p(new m(popLayerBaseView, i));
        } catch (Throwable th) {
            t30.f.h("NativeEventDispatcher.internalNotifyViewAddedIfPopLayerView.AsyncTask.fail.", th);
        }
    }

    public static void e(PopLayerBaseView popLayerBaseView) {
        String str;
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-811921587")) {
            iSurgeon.surgeon$dispatch("-811921587", new Object[]{popLayerBaseView});
            return;
        }
        try {
            String nativeNotifyInfo = popLayerBaseView.getNativeNotifyInfo();
            boolean z = popLayerBaseView.getVisibility() == 0;
            if (popLayerBaseView.getPopRequest() == null || !(popLayerBaseView.getPopRequest() instanceof k)) {
                str = InitSecurityBridge.BLANK_STRING;
                str2 = InitSecurityBridge.BLANK_STRING;
            } else {
                str = ((k) popLayerBaseView.getPopRequest()).w().json;
                str2 = ((k) popLayerBaseView.getPopRequest()).w().activityUuid;
            }
            t30.k.p(new aq0.h(nativeNotifyInfo, z, str, str2));
        } catch (Throwable th) {
            t30.f.h("NativeEventDispatcher.internalNotifyViewRemovedIfPopLayerView.fail.", th);
        }
    }
}
