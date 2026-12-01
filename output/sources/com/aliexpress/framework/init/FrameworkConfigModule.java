package com.aliexpress.framework.init;

import android.app.Application;
import com.alibaba.droid.ripper.a;
import com.alibaba.droid.ripper.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import dh0.s;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class FrameworkConfigModule extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.alibaba.droid.ripper.a
    public boolean onLoad(Application application, e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1089223722")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1089223722", new Object[]{this, application, eVar})).booleanValue();
        }
        if (eVar.f11483a) {
            s.f(application, tf0.e.class);
        }
        return true;
    }
}
