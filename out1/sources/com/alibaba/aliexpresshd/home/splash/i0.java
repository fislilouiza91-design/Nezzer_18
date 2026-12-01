package com.alibaba.aliexpresshd.home.splash;

import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f8392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SplashScreen.Screen f8393b;

    public i0(a0 a0Var, SplashScreen.Screen screen) {
        this.f8392a = a0Var;
        this.f8393b = screen;
    }

    public final void a(int i10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1188901338")) {
            iSurgeon.surgeon$dispatch("-1188901338", new Object[]{this, Integer.valueOf(i10), Boolean.valueOf(z10)});
            return;
        }
        a0 a0Var = this.f8392a;
        if (z10) {
            a0Var.b0();
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("splash_screen_type", "animationList");
        a0Var.S(SplashScreen.track.AUTO_SKIP, this.f8393b, map);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1629783672")) {
            iSurgeon.surgeon$dispatch("-1629783672", new Object[]{this});
        } else {
            a0.z(this.f8392a);
        }
    }
}
