package com.taobao.message.sync.statis.pojo;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ReachClientItem implements Serializable {
    public String id;
    public String type;

    public ReachClientItem() {
    }

    public ReachClientItem(String str, String str2) {
        this.id = str;
        this.type = str2;
    }
}
