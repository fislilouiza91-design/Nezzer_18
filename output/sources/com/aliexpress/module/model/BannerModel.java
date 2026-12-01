package com.aliexpress.module.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.model.TypeData;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class BannerModel implements TypeData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int TYPE_PUSH = 1;
    public Object bannerData;
    public int bannerType;

    @Retention(RetentionPolicy.SOURCE)
    public @interface BannerType {
    }

    @Override // com.lazada.msg.ui.model.TypeData
    public int getDataType() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1752890108")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1752890108", new Object[]{this})).intValue();
        }
        Object obj = this.bannerData;
        if (obj instanceof TypeData) {
            return ((TypeData) obj).getDataType();
        }
        return 3;
    }
}
