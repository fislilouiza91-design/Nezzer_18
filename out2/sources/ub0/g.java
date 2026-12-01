package ub0;

import android.app.Application;
import android.graphics.Typeface;
import com.ahe.android.hybridengine.widget.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements x {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ Application a;

    public g(Application application) {
        this.a = application;
    }

    public final Typeface a(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-233586737")) {
            return (Typeface) iSurgeon.surgeon$dispatch("-233586737", new Object[]{this, Integer.valueOf(i)});
        }
        Application application = this.a;
        if (i == 3 || i == 1) {
            v7.a.c.getClass();
            return v7.a.a.d(application, 1, "bold");
        }
        v7.a.c.getClass();
        return v7.a.a.c(application);
    }
}
