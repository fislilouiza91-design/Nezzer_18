package com.etao.feimagesearch.ui.tab.weex;

import android.content.Context;
import com.taobao.weex.WXSDKInstance;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends WXSDKInstance {
    public a(Context context, BaseScanWeexView baseScanWeexView) {
        super(context);
        new WeakReference(baseScanWeexView);
    }
}
