package com.alibaba.android.umbrella.link;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f9232a = {"umb1", "umb2", "umb3", "umb4", "umb5", "umb6", "umb7", "umb8", "umb9", "umb10", "umb11", "umb12", "umb13", "umb14", "umb15", "umb16", "umb17", "umb18", "umb19", "umb20"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f9233b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f9234c = {"value"};

    public static void a(@NonNull HashMap map, @Nullable String str, @Nullable Object obj) {
        if (m.a(str)) {
            return;
        }
        if (obj == null || "null".equals(obj)) {
            map.put(str, CodeInputView.EMPTY_TEXT);
        } else {
            map.put(str, ci.d.b(obj));
        }
    }
}
