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

    public ActivePart(int i, int i2, String str, String str2, int i3) {
        this.index = i;
        this.length = i2;
        this.text = str;
        this.url = str2;
        this.color = i3;
    }

    public ActivePart(int i, int i2, String str, String str2, int i3, String str3) {
        this.index = i;
        this.length = i2;
        this.text = str;
        this.url = str2;
        this.color = i3;
        this.sys_action = str3;
    }
}
