package com.taobao.metrickit.model;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final /* synthetic */ class c {
    public static IDomainStorage.Editor a(IDomainStorage.Editor editor, Map map) {
        throw new RuntimeException("not impl.");
    }

    public static IDomainStorage.Editor b(IDomainStorage.Editor editor, @NonNull String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            editor.putString(str, str2);
        }
        return editor;
    }
}
