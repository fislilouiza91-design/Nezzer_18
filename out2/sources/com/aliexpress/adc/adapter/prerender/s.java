package com.aliexpress.adc.adapter.prerender;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.x;
import com.facebook.internal.u0;
import java.util.Map;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final s a = new s();

    public static void a(Uri uri, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1247628189")) {
            iSurgeon.surgeon$dispatch("-1247628189", new Object[]{uri, str});
            return;
        }
        kotlin.jvm.internal.i.f(uri, "$originUri");
        pp.d.a.f();
        dr.g gVarB = dr.a.a.b(uri, null);
        f fVar = f.a;
        boolean zC = fVar.c(gVarB.a());
        com.aliexpress.adc.utils.d.p("processPreRenderForHomeScene = " + zC + " , url = " + str);
        if (zC) {
            fVar.f(gVarB.f());
        } else {
            q.a.b(gVarB.a(), str);
        }
    }

    public static void b(Uri uri, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-800278472")) {
            iSurgeon.surgeon$dispatch("-800278472", new Object[]{str, uri});
            return;
        }
        kotlin.jvm.internal.i.f(uri, "$originUri");
        pp.d.a.f();
        f fVar = f.a;
        if (fVar.a(str)) {
            return;
        }
        String string = dr.a.a.b(uri, null).e().toString();
        kotlin.jvm.internal.i.e(string, "transformedUri.toString()");
        fVar.f(string);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00bf  */
    public final void c(@Nullable final String str, @Nullable String str2, @Nullable Map<String, String> map) {
        boolean zBooleanValue = true;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "246853101")) {
            iSurgeon.surgeon$dispatch("246853101", new Object[]{this, str, str2, map});
            return;
        }
        if (kotlin.jvm.internal.i.a(str2, "homeNewUser")) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-72151977")) {
                iSurgeon2.surgeon$dispatch("-72151977", new Object[]{this, str});
                return;
            }
            if (str == null || str.length() == 0) {
                com.aliexpress.adc.utils.d.p("RenderOptimizeManager: processPreRenderForHomeScene,  url is null");
                return;
            }
            if (!com.aliexpress.adc.config.d.d.c("enable_prerender_home_scene", true)) {
                com.aliexpress.adc.utils.d.p("RenderOptimizeManager: processPreRenderForHomeScene,  switch is off");
                return;
            }
            try {
                final Uri uriB = x.b(str);
                TaskUtil.f(new Runnable() { // from class: com.aliexpress.adc.adapter.prerender.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case 0:
                                s.a((Uri) uriB, (String) str);
                                return;
                            default:
                                u0.b bVar = (u0.b) uriB;
                                kotlin.jvm.internal.i.f(bVar, "$node");
                                u0 u0Var = (u0) str;
                                kotlin.jvm.internal.i.f(u0Var, "this$0");
                                try {
                                    bVar.a.run();
                                    return;
                                } finally {
                                    u0Var.a(bVar);
                                }
                        }
                    }
                }, "preRender");
                Result.constructor-impl(kotlin.l.a);
                return;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return;
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "654366333")) {
            zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("654366333", new Object[]{this, str})).booleanValue();
        } else if (str == null || str.length() == 0) {
            zBooleanValue = false;
        } else {
            Uri uriB2 = x.b(str);
            if (!com.aliexpress.adc.config.d.d.c("enable_prerender_for_biz", true) || !com.aliexpress.adc.utils.j.a.j(uriB2) || pp.k.a.a(uriB2)) {
                zBooleanValue = false;
            }
        }
        if (zBooleanValue) {
            com.aliexpress.adc.utils.d.p("RenderOptimizeManager: startPreRender,  sceneType = " + str2 + ", url = " + str);
            if (str == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            try {
                TaskUtil.f(new a40.d(x.b(str), str), "preRender");
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }
    }
}
