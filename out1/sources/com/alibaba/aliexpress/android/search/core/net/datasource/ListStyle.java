package com.alibaba.aliexpress.android.search.core.net.datasource;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.global.verifysdk.VerifyEntryActivity;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public enum ListStyle implements Serializable {
    LIST(VerifyEntryActivity.SCENE_LIST),
    WATERFALL("gallery");

    private String value;

    ListStyle(String str) {
        this.value = str;
    }

    @NonNull
    public static ListStyle fromInt(int i10) {
        return i10 == 0 ? LIST : WATERFALL;
    }

    @NonNull
    public static ListStyle fromString(@Nullable String str) {
        if (str == null || str.isEmpty()) {
            return WATERFALL;
        }
        return "gallery".equals(str) ? WATERFALL : LIST;
    }

    @NonNull
    public static ListStyle stringToStyle(@Nullable String str) {
        if (str == null || str.isEmpty()) {
            return WATERFALL;
        }
        return "gallery".equals(str) ? WATERFALL : LIST;
    }

    @Nullable
    public static ListStyle stringToStyleOrNull(@Nullable String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return "gallery".equals(str) ? WATERFALL : LIST;
    }

    public static int toNum(@Nullable ListStyle listStyle) {
        return listStyle == LIST ? 0 : 1;
    }

    public String getValue() {
        return this.value;
    }
}
