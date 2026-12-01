package yd0;

import android.graphics.drawable.AnimationDrawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f74162a;

    public c(e eVar) {
        this.f74162a = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1455568737")) {
            iSurgeon.surgeon$dispatch("-1455568737", new Object[]{this});
            return;
        }
        AnimationDrawable animationDrawable = (AnimationDrawable) this.f74162a.f74165c.getDrawable();
        animationDrawable.stop();
        animationDrawable.start();
    }
}
