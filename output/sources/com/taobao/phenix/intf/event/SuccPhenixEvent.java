package com.taobao.phenix.intf.event;

import android.graphics.drawable.BitmapDrawable;
import com.taobao.phenix.intf.PhenixTicket;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SuccPhenixEvent extends PhenixEvent {
    BitmapDrawable drawable;
    private boolean fromDisk;

    @Deprecated
    boolean fromMCache;
    private boolean fromSecondary;
    boolean immediate;
    private boolean intermediate;

    public SuccPhenixEvent(PhenixTicket phenixTicket) {
        super(phenixTicket);
    }

    public void fromDisk(boolean z12) {
        this.fromDisk = z12;
    }

    public void fromSecondary(boolean z12) {
        this.fromSecondary = z12;
    }

    public BitmapDrawable getDrawable() {
        return this.drawable;
    }

    public boolean isFromDisk() {
        return this.fromDisk;
    }

    @Deprecated
    public boolean isFromMCache() {
        return this.fromMCache;
    }

    public boolean isFromSecondary() {
        return this.fromSecondary;
    }

    public boolean isImmediate() {
        return this.immediate;
    }

    public boolean isIntermediate() {
        return this.intermediate;
    }

    public void setDrawable(BitmapDrawable bitmapDrawable) {
        this.drawable = bitmapDrawable;
    }

    @Deprecated
    public void setFromMCache(boolean z12) {
        this.fromMCache = z12;
    }

    public void setImmediate(boolean z12) {
        this.immediate = z12;
    }

    public void setIntermediate(boolean z12) {
        this.intermediate = z12;
    }
}
