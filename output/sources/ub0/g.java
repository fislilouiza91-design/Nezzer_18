package ub0;

import android.app.Application;
import android.graphics.Typeface;
import com.ahe.android.hybridengine.widget.x;
import com.alibaba.aliexpress.aeui.iconfont.AEFontType;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements x {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Application f70521a;

    public g(Application application) {
        this.f70521a = application;
    }

    @Override // com.ahe.android.hybridengine.widget.x
    public final Typeface a(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-233586737")) {
            return (Typeface) iSurgeon.surgeon$dispatch("-233586737", new Object[]{this, Integer.valueOf(i12)});
        }
        Application application = this.f70521a;
        if (i12 == 3 || i12 == 1) {
            v7.a.f71345c.getClass();
            return v7.a.C1013a.d(application, 1, AEFontType.FONT_FAMILY_BOLD);
        }
        v7.a.f71345c.getClass();
        return v7.a.C1013a.c(application);
    }
}
