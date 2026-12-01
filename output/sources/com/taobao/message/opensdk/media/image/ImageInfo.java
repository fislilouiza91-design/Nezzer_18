package com.taobao.message.opensdk.media.image;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ImageInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int origHeight;
    public String origPath;
    public int origWidth;
    public String other;

    public void copy(ImageInfo imageInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1855794618")) {
            iSurgeon.surgeon$dispatch("1855794618", new Object[]{this, imageInfo});
            return;
        }
        this.origPath = imageInfo.origPath;
        this.origWidth = imageInfo.origWidth;
        this.origHeight = imageInfo.origHeight;
        this.other = imageInfo.other;
    }
}
