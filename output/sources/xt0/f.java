package xt0;

import android.app.Activity;
import android.taobao.windvane.webview.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.navigation.dispatchers.AEGotoWeex;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class f implements bg0.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f73412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f73413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f73414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AEGotoWeex f73415d;

    public f(Activity activity, h hVar, AEGotoWeex aEGotoWeex, String str) {
        this.f73415d = aEGotoWeex;
        this.f73412a = hVar;
        this.f73413b = activity;
        this.f73414c = str;
    }

    @Override // bg0.c
    public final void onLoginCancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1870040352")) {
            iSurgeon.surgeon$dispatch("-1870040352", new Object[]{this});
        }
    }

    @Override // bg0.c
    public final void onLoginSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-462656243")) {
            iSurgeon.surgeon$dispatch("-462656243", new Object[]{this});
        } else {
            int i12 = AEGotoWeex.f33093a;
            this.f73415d.a(this.f73412a, this.f73413b, this.f73414c);
        }
    }
}
