package com.taobao.phenix.intf.event;

import com.taobao.phenix.intf.PhenixTicket;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ProgressPhenixEvent extends PhenixEvent {
    private final float mProgress;

    public ProgressPhenixEvent(PhenixTicket phenixTicket, float f12) {
        super(phenixTicket);
        this.mProgress = f12;
    }

    public float getProgress() {
        return this.mProgress;
    }
}
