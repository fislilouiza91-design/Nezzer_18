package com.taobao.securityjni.tools;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Deprecated
public class DataContext {
    public int category;
    public byte[] extData;
    public int index;
    public int type;

    public DataContext() {
        this.index = -1;
        this.extData = null;
        this.category = -1;
        this.type = -1;
    }

    public DataContext(int i12, byte[] bArr) {
        this.index = i12;
        this.extData = bArr;
    }

    public DataContext(int i12, byte[] bArr, int i13, int i14) {
        this.index = i12;
        this.extData = bArr;
        this.category = i13;
        this.type = i14;
    }
}
