package com.aliexpress.service.utils;

import android.text.TextUtils;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f39286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f39287b;

    static {
        ArrayList arrayList = new ArrayList();
        f39286a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        f39287b = arrayList2;
        androidx.core.app.q.e("1", "yes", "y", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, arrayList);
        androidx.core.app.q.e("0", "no", "n", "false", arrayList2);
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return f39287b.contains(str.toLowerCase().trim());
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return f39286a.contains(str.toLowerCase().trim());
    }
}
