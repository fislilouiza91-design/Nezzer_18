package com.ta.audid.device;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class UtdidObj {
    private boolean isValid = false;
    private long timestamp;
    private int version;

    public long getTimestamp() {
        return this.timestamp;
    }

    public int getVersion() {
        return this.version;
    }

    public boolean isValid() {
        return this.isValid;
    }

    public void setTimestamp(long j12) {
        this.timestamp = j12;
    }

    public void setValid(boolean z12) {
        this.isValid = z12;
    }

    public void setVersion(int i12) {
        this.version = i12;
    }
}
