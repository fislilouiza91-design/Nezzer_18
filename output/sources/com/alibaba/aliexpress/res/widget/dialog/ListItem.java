package com.alibaba.aliexpress.res.widget.dialog;

import androidx.annotation.Nullable;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ListItem implements Serializable {

    @Nullable
    public String content;

    @Nullable
    public String icon;

    @Nullable
    public String title;

    public ListItem(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.title = str;
        this.content = str2;
        this.icon = str3;
    }

    public ListItem() {
    }
}
