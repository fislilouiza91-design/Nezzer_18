package com.aliexpress.module.ugc.adapter;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.inject.ugc.IUgcUrlMatcher;
import com.aliexpress.service.utils.x;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class UgcUrlMatcher extends IUgcUrlMatcher {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String PREFIX_UGC = "ugccmd";

    @Override // com.alibaba.droid.ripper.c
    public void init(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-963466224")) {
            iSurgeon.surgeon$dispatch("-963466224", new Object[]{this, application});
        }
    }

    @Override // com.aliexpress.framework.inject.ugc.IUgcUrlMatcher
    public boolean isMatchUgcCommand(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1337496452")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1337496452", new Object[]{this, str})).booleanValue();
        }
        if (x.f(str)) {
            return str.startsWith(PREFIX_UGC) || str.startsWith("aliexpress://ugccmd/");
        }
        return false;
    }
}
