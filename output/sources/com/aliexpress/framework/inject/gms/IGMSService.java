package com.aliexpress.framework.inject.gms;

import android.app.Application;
import android.content.Context;
import com.alibaba.droid.ripper.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import sg0.a;
import sg0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class IGMSService extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public abstract String getAdid(Context context);

    public abstract void getAdid(Context context, a aVar);

    @Override // com.alibaba.droid.ripper.c
    public void init(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "852581117")) {
            iSurgeon.surgeon$dispatch("852581117", new Object[]{this, application});
        }
    }

    public abstract void isLimitAdTrackingEnabled(Context context, b bVar);

    public abstract boolean isLimitAdTrackingEnabled(Context context);
}
