package com.aliexpress.module.share.service.pojo.message;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class BizContent implements MediaContent {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String bizType;
    public MediaContent mediaContent;
    public String spreadType;

    @Override // com.aliexpress.module.share.service.pojo.message.MediaContent
    public boolean isParamsValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "253292474")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("253292474", new Object[]{this})).booleanValue();
        }
        return (TextUtils.isEmpty(this.bizType) || TextUtils.isEmpty(this.spreadType)) ? false : true;
    }

    @Override // com.aliexpress.module.share.service.pojo.message.MediaContent
    public BizContent copy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "904512553")) {
            return (BizContent) iSurgeon.surgeon$dispatch("904512553", new Object[]{this});
        }
        BizContent bizContent = new BizContent();
        bizContent.bizType = this.bizType;
        bizContent.spreadType = this.spreadType;
        bizContent.mediaContent = this.mediaContent;
        return bizContent;
    }
}
