package com.aliexpress.module.message.service;

import android.app.Application;
import b61.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.inject.message.IMessageDIService;
import com.aliexpress.service.task.task.async.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class MessageDIServiceImpl extends IMessageDIService {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.framework.inject.message.IMessageDIService
    public void getUnreadMsgCount(b bVar, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "207240693")) {
            iSurgeon.surgeon$dispatch("207240693", new Object[]{this, bVar, aVar});
        }
    }

    @Override // com.alibaba.droid.ripper.c
    public void init(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "420004999")) {
            iSurgeon.surgeon$dispatch("420004999", new Object[]{this, application});
        }
    }
}
