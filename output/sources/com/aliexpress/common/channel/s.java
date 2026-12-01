package com.aliexpress.common.channel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class s extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public abstract boolean b(String str);

    public final String c() {
        boolean zB = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "649625494")) {
            return (String) iSurgeon.surgeon$dispatch("649625494", new Object[]{this});
        }
        try {
            zB = b(c.b().a().getPackageName());
        } catch (Throwable unused) {
        }
        try {
            e(zB);
        } catch (Exception unused2) {
        }
        if (!zB) {
            return null;
        }
        String strD = d();
        if (strD == null || strD.length() == 0) {
            throw new ChannelIdNotValidException("Invalid channel id, you need to provide a unique channel id");
        }
        return strD;
    }

    public abstract String d();

    public abstract void e(boolean z12);
}
