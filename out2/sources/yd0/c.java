package yd0;

import android.graphics.drawable.AnimationDrawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ e a;

    public c(e eVar) {
        this.a = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1455568737")) {
            iSurgeon.surgeon$dispatch("-1455568737", new Object[]{this});
            return;
        }
        AnimationDrawable animationDrawable = (AnimationDrawable) this.a.c.getDrawable();
        animationDrawable.stop();
        animationDrawable.start();
    }
}
