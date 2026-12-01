package android.taobao.windvane.jsbridge;

import android.content.Context;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.taobao.windvane.webview.WVWebView;
import android.taobao.windvane.webview.h;
import c1.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class WVApiPlugin {
    public static final int REQUEST_MULTI_PICK_PHOTO = 4003;
    public static final int REQUEST_PICK_PHONE = 4003;
    public static final int REQUEST_PICK_PHOTO = 4002;
    public static final int REQUEST_TAKE_PHOTO = 4001;
    protected boolean isAlive = true;
    protected Context mContext;
    protected h mWebView;
    protected Object paramObj;

    public abstract boolean execute(String str, String str2, WVCallBackContext wVCallBackContext);

    public boolean executeSafe(String str, String str2, WVCallBackContext wVCallBackContext) {
        try {
            return execute(str, str2, wVCallBackContext);
        } catch (Exception e12) {
            e12.getMessage();
            n.g();
            return false;
        }
    }

    public Context getContext() {
        Context context = this.mContext;
        return context instanceof MutableContextWrapper ? ((MutableContextWrapper) context).getBaseContext() : context;
    }

    public void initialize(Context context, h hVar) {
        this.mContext = context;
        this.mWebView = hVar;
    }

    public void onActivityResult(int i12, int i13, Intent intent) {
    }

    public void onDestroy() {
        this.isAlive = false;
    }

    public void onPause() {
        this.isAlive = false;
    }

    public void onResume() {
        this.isAlive = true;
    }

    public void onScrollChanged(int i12, int i13, int i14, int i15) {
    }

    @Deprecated
    public void initialize(Context context, WVWebView wVWebView) {
        initialize(context, wVWebView, null);
    }

    @Deprecated
    public void initialize(Context context, h hVar, Object obj) {
        initialize(context, hVar);
    }

    public void initialize(Context context, h hVar, Object obj, String str) {
        this.paramObj = obj;
        initialize(context, hVar, obj);
    }
}
