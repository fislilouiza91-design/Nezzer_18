package com.lazada.msg.ui.component.messageflow.message.express;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ExpressionContent implements Serializable {
    public String content;
    public String imgUrl;

    public ExpressionContent(String str, String str2) {
        this.content = str;
        this.imgUrl = str2;
    }

    public ExpressionContent(String str) {
        this.content = str;
    }
}
