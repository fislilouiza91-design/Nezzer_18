package com.taobao.phenix.entity;

import com.taobao.rxm.common.Releasable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PrefetchImage implements Releasable {
    public boolean fromDisk;
    public long length;
    public String url;

    @Override // com.taobao.rxm.common.Releasable
    public void release() {
    }
}
