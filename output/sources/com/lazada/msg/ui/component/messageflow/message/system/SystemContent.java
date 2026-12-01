package com.lazada.msg.ui.component.messageflow.message.system;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SystemContent implements Serializable {
    private static final long serialVersionUID = -586921597585265473L;
    public String activeContent;
    public String content;
    public SystemContentTxtV2 systemContentTxtV2;

    public SystemContent() {
    }

    public SystemContent(String str, String str2) {
        this.content = str;
        this.activeContent = str2;
    }
}
