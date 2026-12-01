package com.ta.audid.store;

import com.ta.audid.utils.UtdidLogger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class UtdidContent {
    private String content = null;

    public UtdidContent() {
    }

    public String getContent() {
        return this.content;
    }

    public String getDecodedContent() {
        return UtdidContentUtil.getDecodedContent(this.content);
    }

    public void setContent(String str) {
        if (str != null) {
            try {
                this.content = UtdidContentUtil.getEncodedContent(str);
            } catch (Exception e12) {
                UtdidLogger.e("", e12, new Object[0]);
            }
        }
    }

    public UtdidContent(String str) {
        setContent(str);
    }
}
