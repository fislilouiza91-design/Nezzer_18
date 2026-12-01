package com.aliexpress.component.searchframework.jarvis.service;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.searchframework.outservice.jarvis.IJarvisService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class JarvisServiceImp extends IJarvisService {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.alibaba.droid.ripper.c
    public void init(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "230296305")) {
            iSurgeon.surgeon$dispatch("230296305", new Object[]{this, application});
        }
    }

    @Override // com.aliexpress.component.searchframework.outservice.jarvis.IJarvisService
    public void triggerDetailFinish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1671939440")) {
            iSurgeon.surgeon$dispatch("1671939440", new Object[]{this});
        }
    }
}
