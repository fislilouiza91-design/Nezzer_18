package com.taobao.message.opensdk.component.panel.model;

import androidx.annotation.NonNull;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Expression implements Serializable {
    public int localResInt;
    public String meaning;
    public String preview;

    @NonNull
    public String source;
    public int tab;

    @NonNull
    public String value;

    public Expression() {
        this.tab = 0;
    }

    public Expression(int i12, int i13, @NonNull String str, String str2) {
        this.tab = i12;
        this.localResInt = i13;
        this.value = str;
        this.meaning = str2;
    }

    public Expression(int i12, String str, String str2, @NonNull String str3, String str4) {
        this.tab = i12;
        this.source = str;
        this.preview = str2;
        this.value = str3;
        this.meaning = str4;
    }
}
