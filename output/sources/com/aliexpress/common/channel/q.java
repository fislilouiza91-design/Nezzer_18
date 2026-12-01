package com.aliexpress.common.channel;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.tcrash.config.Constants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final String b() {
        Bundle bundle;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-377508004")) {
            return (String) iSurgeon.surgeon$dispatch("-377508004", new Object[]{this});
        }
        Context contextA = c.b().a();
        String string = null;
        try {
            ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                string = bundle.getString(Constants.CHANNEL);
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        d.e("MultiChannelApk", android.taobao.windvane.embed.a.c("channel: ", string), new Object[0]);
        return string;
    }
}
