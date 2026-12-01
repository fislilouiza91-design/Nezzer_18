package com.aliexpress.android.plugin;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.webview.WVWebView;
import android.taobao.windvane.webview.i;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.l;
import cu.b;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SOGH5WVPlugin extends WVApiPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "SOGH5WVPlugin";
    private b mAction;
    private final WeakReference<WVWebView> mWebView;

    public SOGH5WVPlugin(WVWebView wVWebView, b bVar) {
        this.mWebView = new WeakReference<>(wVWebView);
    }

    private void setShowLayerClosing() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2024772704")) {
            iSurgeon.surgeon$dispatch("2024772704", new Object[]{this});
        } else {
            b.k().getClass();
        }
    }

    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1859336381")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1859336381", new Object[]{this, str, str2, wVCallBackContext})).booleanValue();
        }
        try {
            View view = (WVWebView) this.mWebView.get();
            if (view == null) {
                return false;
            }
            if ("close".equals(str)) {
                view.destroy();
                ((ViewGroup) view.getParent().getParent()).removeView(view);
                this.mAction.getClass();
                wVCallBackContext.success();
                return true;
            }
            if ("navToUrl".equals(str)) {
                String string = ((JSONObject) new JSONTokener(str2).nextValue()).getString(DialogData.ActionBtn.ACTION_URL);
                if (yt.b.d() != null) {
                    Nav.d(yt.b.d()).z(string);
                } else {
                    Nav.d(((WVApiPlugin) this).mContext).z(string);
                }
                wVCallBackContext.success();
                return true;
            }
            if ("setHardwareAccelerationEnable".equals(str)) {
                boolean zOptBoolean = ((JSONObject) new JSONTokener(str2).nextValue()).optBoolean("enable", false);
                i.a();
                setHardwareAccleration(zOptBoolean);
                wVCallBackContext.success();
                l.a(TAG, "jsSetHardwareAccelerationEnable?enable=" + zOptBoolean + ", isWindvaneEnable=true", new Object[0]);
                return true;
            }
            if (!"increaseReadTimes".equals(str) && !"setModalThreshold".equals(str)) {
                if ("display".equals(str)) {
                    WeakReference<WVWebView> weakReference = this.mWebView;
                    if (weakReference != null && weakReference.get() != null) {
                        ((View) this.mWebView.get().getParent()).setVisibility(0);
                        this.mAction.getClass();
                        return true;
                    }
                } else if (!"info".equals(str) && !"selectAndOperate".equals(str) && !"setAlphaMode".equals(str) && !"isSoundOff".equals(str) && !"updateMetaConfig".equals(str) && !"operateTrackingView".equals(str) && !"fireEvent".equals(str) && !"getTriggerEventInfo".equals(str) && !"getPopLayerVersion".equals(str) && !"enableRealTimeTouchMode".equals(str)) {
                    wVCallBackContext.error();
                    setShowLayerClosing();
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            l.d(TAG, th, new Object[0]);
            wVCallBackContext.error();
            setShowLayerClosing();
            return false;
        }
    }

    public void setHardwareAccleration(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-916025152")) {
            iSurgeon.surgeon$dispatch("-916025152", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        View view = this.mWebView.get();
        if (view == null || z) {
            return;
        }
        view.setLayerType(1, null);
    }
}
