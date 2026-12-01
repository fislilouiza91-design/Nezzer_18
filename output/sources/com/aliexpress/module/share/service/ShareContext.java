package com.aliexpress.module.share.service;

import aj1.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ShareContext implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean dismissWhenShareFinished = true;
    public int requestCode;

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public ShareContext m127clone() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "329581859")) {
            return (ShareContext) iSurgeon.surgeon$dispatch("329581859", new Object[]{this});
        }
        try {
            return (ShareContext) super.clone();
        } catch (Exception e12) {
            e12.printStackTrace();
            j.g("ShareContext_clone", null);
            return null;
        }
    }
}
