package com.taobao.android.behavix;

import android.view.View;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface AliBehaviXInterface {
    void commitAppIn(String str, Object obj);

    void commitAppOut(String str, Object obj);

    void commitCustom(String str, String str2, String str3, String... strArr);

    void commitEnter(String str, String str2, Object obj, String... strArr);

    void commitLeave(String str, String str2, Object obj, String... strArr);

    void commitLeave(String str, String str2, String str3, Object obj, String... strArr);

    void commitNewTap(String str, String str2, String str3, String... strArr);

    void commitRequest(String str, String str2, String str3, String... strArr);

    @Deprecated
    void commitTap(String str, String str2, String str3, String str4, String... strArr);

    void trackAppear(String str, String str2, String str3, View view, String... strArr);

    void trackDisAppear(String str, String str2, String str3, View view, String... strArr);

    void trackScrollEnd(String str, String str2, int i12, int i13, String... strArr);

    void trackScrollStart(String str, String str2, int i12, int i13, String... strArr);

    void updateScene(String str, Object obj, Map<String, String> map);
}
