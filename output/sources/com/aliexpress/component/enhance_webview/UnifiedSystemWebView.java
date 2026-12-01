package com.aliexpress.component.enhance_webview;

import android.content.Context;
import android.taobao.windvane.webview.h;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import mc0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class UnifiedSystemWebView extends WebView implements h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f26197a;

    public UnifiedSystemWebView(Context context) {
        super(context);
        this.f26197a = 0L;
    }

    @Override // android.taobao.windvane.webview.h
    public Context _getContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-156311772")) {
            return (Context) iSurgeon.surgeon$dispatch("-156311772", new Object[]{this});
        }
        return null;
    }

    @Override // android.taobao.windvane.webview.h
    public boolean _post(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-154535513")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-154535513", new Object[]{this, runnable})).booleanValue();
        }
        return false;
    }

    @Override // android.taobao.windvane.webview.h
    public void addJsObject(String str, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-290020959")) {
            iSurgeon.surgeon$dispatch("-290020959", new Object[]{this, str, obj});
        }
    }

    @Override // android.taobao.windvane.webview.h
    public boolean back() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1221635395")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1221635395", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // android.taobao.windvane.webview.h
    public void clearCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1190569329")) {
            iSurgeon.surgeon$dispatch("1190569329", new Object[]{this});
        } else {
            super.clearCache(true);
        }
    }

    public void detectPerformanceAndWhiteScreen(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1057948643")) {
            iSurgeon.surgeon$dispatch("1057948643", new Object[]{this, str});
        } else {
            b.a(this, this.f26197a, str);
        }
    }

    @Override // android.taobao.windvane.webview.h
    public void evaluateJavascript(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1818495254")) {
            iSurgeon.surgeon$dispatch("-1818495254", new Object[]{this, str});
        }
    }

    @Override // android.taobao.windvane.webview.h
    public void fireEvent(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "824472212")) {
            iSurgeon.surgeon$dispatch("824472212", new Object[]{this, str, str2});
        }
    }

    @Override // android.taobao.windvane.webview.h
    public String getDataOnActive() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-511864863")) {
            return (String) iSurgeon.surgeon$dispatch("-511864863", new Object[]{this});
        }
        return null;
    }

    @Override // android.taobao.windvane.webview.h
    public Object getJsObject(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-212124990")) {
            return iSurgeon.surgeon$dispatch("-212124990", new Object[]{this, str});
        }
        return null;
    }

    @Override // android.taobao.windvane.webview.h
    public String getUserAgentString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-335169649") ? (String) iSurgeon.surgeon$dispatch("-335169649", new Object[]{this}) : getSettings().getUserAgentString();
    }

    @Override // android.taobao.windvane.webview.h
    public View getView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1003969739") ? (View) iSurgeon.surgeon$dispatch("1003969739", new Object[]{this}) : this;
    }

    @Override // android.taobao.windvane.webview.h
    public void hideLoadingView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1741196539")) {
            iSurgeon.surgeon$dispatch("-1741196539", new Object[]{this});
        }
    }

    @Override // android.webkit.WebView, android.taobao.windvane.webview.h
    public void loadUrl(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1804033925")) {
            iSurgeon.surgeon$dispatch("1804033925", new Object[]{this, str});
            return;
        }
        if (this.f26197a == 0) {
            this.f26197a = System.currentTimeMillis();
        }
        super.loadUrl(str);
    }

    public void refresh() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1069284617")) {
            iSurgeon.surgeon$dispatch("1069284617", new Object[]{this});
        }
    }

    @Override // android.taobao.windvane.webview.h
    public void setDataOnActive(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1709939485")) {
            iSurgeon.surgeon$dispatch("1709939485", new Object[]{this, str});
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void setOverScrollMode(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-769478523")) {
            iSurgeon.surgeon$dispatch("-769478523", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        try {
            super.setOverScrollMode(i12);
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    @Override // android.taobao.windvane.webview.h
    public void setUserAgentString(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1518511161")) {
            iSurgeon.surgeon$dispatch("-1518511161", new Object[]{this, str});
        }
    }

    @Override // android.taobao.windvane.webview.h
    public void showLoadingView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1132180096")) {
            iSurgeon.surgeon$dispatch("-1132180096", new Object[]{this});
        }
    }

    public UnifiedSystemWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26197a = 0L;
    }

    public UnifiedSystemWebView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f26197a = 0L;
    }
}
