package com.etao.feimagesearch.ui.tab.weex.banner;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.etao.feimagesearch.ui.tab.ScanTabLayout;
import com.etao.feimagesearch.ui.tab.weex.BaseScanWeexView;
import com.taobao.weex.WXSDKEngine;
import com.taobao.weex.WXSDKInstance;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ScanAdvWeexView extends BaseScanWeexView {
    public static boolean a;

    public interface a {
    }

    public interface b {
    }

    public ScanAdvWeexView(@NonNull Context context) {
        super(context);
    }

    @Override // com.etao.feimagesearch.ui.tab.weex.BaseScanWeexView
    public void afterViewCreated(WXSDKInstance wXSDKInstance, View view) {
        if (view != null) {
            view.setVisibility(4);
        }
    }

    @Override // com.etao.feimagesearch.ui.tab.weex.BaseScanWeexView
    public void beforeInstanceLoad(Context context) {
        if (a) {
            return;
        }
        try {
            WXSDKEngine.registerModule("PhotoSearchContainerTabPlugin", com.etao.feimagesearch.ui.tab.weex.banner.a.class);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        a = true;
    }

    public void didAppear() {
        View view = this.mInnerView;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // com.etao.feimagesearch.ui.tab.weex.BaseScanWeexView
    public String getPageName() {
        return "ImageSearch_Adv";
    }

    public a getQueryInfo() {
        return null;
    }

    public void notifyTabChange(ScanTabLayout.c cVar) {
        if (this.mInstance != null) {
            HashMap map = new HashMap();
            map.put("tab", transformTabName(cVar.a));
            this.mInstance.fireGlobalEventCallback("PhotoSearchContainerTabPlugin.setCurTab", map);
        }
    }

    public void setQuery(a aVar) {
    }

    public void setWeexAction(b bVar) {
    }

    public String transformTabName(int i) {
        if (i == 0) {
            return "ar";
        }
        if (i != 1) {
            return i != 2 ? "unknown" : "garbage";
        }
        return "pai";
    }

    public ScanAdvWeexView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ScanAdvWeexView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
