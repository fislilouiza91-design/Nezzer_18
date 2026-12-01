package com.ahe.android.preview;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.b1;
import com.ahe.android.hybridengine.expression.parser.AHEAbsFastReturnAEHybridDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import o4.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements b1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile c f6199a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile b1 f6200b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f6201c = false;

    public static b1 e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-52726887")) {
            return (b1) iSurgeon.surgeon$dispatch("-52726887", new Object[0]);
        }
        if (!f6201c && AHEngine.y() && f6200b == null) {
            synchronized (c.class) {
                try {
                    if (f6200b == null) {
                        try {
                            f6200b = (b1) Class.forName("com.taobao.android.dinamicx.devtools.modules.AHEDevToolsExprRecorder").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
                        } catch (Exception unused) {
                        } finally {
                            f6201c = true;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f6200b == null ? f() : f6200b;
    }

    public static b1 f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-878034713")) {
            return (b1) iSurgeon.surgeon$dispatch("-878034713", new Object[0]);
        }
        if (f6199a == null) {
            synchronized (c.class) {
                try {
                    if (f6199a == null) {
                        f6199a = new c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f6199a;
    }

    @Override // com.ahe.android.hybridengine.b1
    public final void a(o4.g gVar, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "237643410")) {
            iSurgeon.surgeon$dispatch("237643410", new Object[]{this, gVar, null, aHERuntimeContext});
        }
    }

    @Override // com.ahe.android.hybridengine.b1
    public final void b(o4.g gVar, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1643024999")) {
            iSurgeon.surgeon$dispatch("-1643024999", new Object[]{this, gVar, null, aHERuntimeContext});
        }
    }

    @Override // com.ahe.android.hybridengine.b1
    public final void c(n nVar, Object obj, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1240078350")) {
            iSurgeon.surgeon$dispatch("-1240078350", new Object[]{this, nVar, obj, aHERuntimeContext});
        }
    }

    @Override // com.ahe.android.hybridengine.b1
    public final void d(n nVar, AHEAbsFastReturnAEHybridDataParser aHEAbsFastReturnAEHybridDataParser, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1188156647")) {
            iSurgeon.surgeon$dispatch("-1188156647", new Object[]{this, nVar, aHEAbsFastReturnAEHybridDataParser, objArr, aHERuntimeContext});
        }
    }
}
