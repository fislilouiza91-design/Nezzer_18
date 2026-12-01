package com.lazada.msg.ui.component.messageflow.message.system;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ActivePart implements Serializable {
    public int color;
    public int index;
    public int length;
    public String sys_action;
    public String text;
    public String url;
    public String utKey;

    public ActivePart() {
        this.color = -45056;
    }

    public ActivePart(int i12, int i13, String str, String str2, int i14) {
        this.index = i12;
        this.length = i13;
        this.text = str;
        this.url = str2;
        this.color = i14;
    }

    public ActivePart(int i12, int i13, String str, String str2, int i14, String str3) {
        this.index = i12;
        this.length = i13;
        this.text = str;
        this.url = str2;
        this.color = i14;
        this.sys_action = str3;
    }
}
