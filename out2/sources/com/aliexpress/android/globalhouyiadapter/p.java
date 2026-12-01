package com.aliexpress.android.globalhouyiadapter;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.norm.ILogAdapter;
import com.aliexpress.android.globalhouyi.utils.ConsoleLogger$Level;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p implements ILogAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(ConsoleLogger$Level consoleLogger$Level, String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "619428874")) {
            iSurgeon.surgeon$dispatch("619428874", new Object[]{consoleLogger$Level, str, objArr});
            return;
        }
        try {
            if (((Boolean) c40.k.a("com.aliexpress.android.globalhouyidebugtool.PopLayerDebugActivity", "isStartDebug", null, null)).booleanValue()) {
                c40.k.a("com.aliexpress.android.globalhouyidebugtool.PopLayerConsole", "print", new Class[]{String.class, ConsoleLogger$Level.class}, new Object[]{t30.f.j(str, objArr), consoleLogger$Level});
            }
        } catch (Throwable th) {
            c40.l.b("AELogAdapter_print", th);
            LogUtil.e("AELogAdapter", th, new Object[0]);
        }
    }

    @Override // com.aliexpress.android.globalhouyi.norm.ILogAdapter
    public final void Logd(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "881810238")) {
            iSurgeon.surgeon$dispatch("881810238", new Object[]{this, str, objArr});
        } else {
            a(ConsoleLogger$Level.D, str, objArr);
        }
    }

    @Override // com.aliexpress.android.globalhouyi.norm.ILogAdapter
    public final void Loge(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1053850049")) {
            iSurgeon.surgeon$dispatch("-1053850049", new Object[]{this, str, objArr});
        } else {
            a(ConsoleLogger$Level.E, str, objArr);
        }
    }

    @Override // com.aliexpress.android.globalhouyi.norm.ILogAdapter
    public final void Logi(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-206556605")) {
            iSurgeon.surgeon$dispatch("-206556605", new Object[]{this, str, objArr});
        } else {
            a(ConsoleLogger$Level.I, str, objArr);
        }
    }
}
