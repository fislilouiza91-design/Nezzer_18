package com.etao.feimagesearch.ui.tab.weex.festival;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.etao.feimagesearch.ui.tab.weex.BaseScanWeexView;
import com.taobao.weex.WXSDKEngine;
import com.taobao.weex.WXSDKInstance;
import gg1.a;
import xf1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ScanFestivalWeexView extends BaseScanWeexView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f42243a;

    public ScanFestivalWeexView(@NonNull Context context) {
        super(context);
    }

    @Override // com.etao.feimagesearch.ui.tab.weex.BaseScanWeexView
    public void afterViewCreated(WXSDKInstance wXSDKInstance, View view) {
    }

    @Override // com.etao.feimagesearch.ui.tab.weex.BaseScanWeexView
    public void beforeInstanceLoad(Context context) {
        if (f42243a) {
            return;
        }
        try {
            WXSDKEngine.registerModule("ImageSearchFestivalPlugin", a.class);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        f42243a = true;
    }

    @Override // com.etao.feimagesearch.ui.tab.weex.BaseScanWeexView
    public String getPageName() {
        return "ImageSearch_festival";
    }

    public void removeMe() {
        try {
            pause();
            stop();
            destroy();
        } catch (Throwable unused) {
            e.b("com.etao.feimagesearch.ui.tab.weex.festival.ScanFestivalWeexView", "remove festival weex view.");
        }
        try {
            if (getParent() instanceof ViewGroup) {
                ((ViewGroup) getParent()).removeView(this);
            }
        } catch (Throwable unused2) {
            e.b("com.etao.feimagesearch.ui.tab.weex.festival.ScanFestivalWeexView", "removeMe error");
        }
    }

    public ScanFestivalWeexView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ScanFestivalWeexView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
    }
}
