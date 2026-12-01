package android.taobao.windvane.webview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.taobao.windvane.view.AbstractNaviBar;
import android.taobao.windvane.view.WebNaviBar;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Deprecated
public class WVViewController extends LinearLayout {
    protected boolean isInited;
    protected Context mContext;
    protected WVWebView mWebView;

    @SuppressLint({"NewApi"})
    public WVViewController(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.isInited = false;
        this.mContext = context;
    }

    public final void a(ParamsParcelable paramsParcelable) {
        setOrientation(1);
        if (paramsParcelable == null) {
            paramsParcelable = new ParamsParcelable();
        }
        RelativeLayout relativeLayout = new RelativeLayout(this.mContext);
        WVWebView wVWebView = new WVWebView(this.mContext);
        this.mWebView = wVWebView;
        relativeLayout.addView(wVWebView, new RelativeLayout.LayoutParams(-1, -1));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        relativeLayout.setLayoutParams(layoutParams);
        addView(relativeLayout);
        initWithParams(paramsParcelable);
        this.isInited = true;
    }

    public void destroy() {
        if (this.isInited) {
            removeAllViews();
            this.mWebView.destroy();
            this.mWebView = null;
        }
        this.mContext = null;
    }

    public WVWebView getWebview() {
        if (!this.isInited) {
            a(null);
        }
        return this.mWebView;
    }

    public void init(ParamsParcelable paramsParcelable) {
        if (this.isInited) {
            return;
        }
        a(paramsParcelable);
    }

    public void initWithParams(ParamsParcelable paramsParcelable) {
        if (paramsParcelable.isNavBarEnabled()) {
            WebNaviBar webNaviBar = new WebNaviBar(this.mContext, this.mWebView);
            addView(webNaviBar);
            j wvUIModel = this.mWebView.getWvUIModel();
            AbstractNaviBar abstractNaviBar = wvUIModel.f590c;
            if (abstractNaviBar != null) {
                abstractNaviBar.setVisibility(8);
                wvUIModel.f590c = null;
            }
            wvUIModel.f590c = webNaviBar;
        }
        if (paramsParcelable.isShowLoading()) {
            this.mWebView.getWvUIModel().f594g = true;
        }
        if (paramsParcelable.isJsbridgeEnabled()) {
            return;
        }
        WVJsBridge.getInstance().setEnabled(false);
    }

    public void loadUrl(String str) {
        if (!this.isInited) {
            a(null);
        }
        this.mWebView.loadUrl(str);
    }

    public void setErrorView(View view) {
        if (!this.isInited) {
            a(null);
        }
        this.mWebView.getWvUIModel().c(view);
    }

    public void setLoadingView(View view) {
        if (!this.isInited) {
            a(null);
        }
        this.mWebView.getWvUIModel().d(view);
    }

    public void setNaviBar(AbstractNaviBar abstractNaviBar) {
        if (!this.isInited) {
            a(null);
        }
        addView(abstractNaviBar);
        j wvUIModel = this.mWebView.getWvUIModel();
        AbstractNaviBar abstractNaviBar2 = wvUIModel.f590c;
        if (abstractNaviBar2 != null) {
            abstractNaviBar2.setVisibility(8);
            wvUIModel.f590c = null;
        }
        if (abstractNaviBar != null) {
            wvUIModel.f590c = abstractNaviBar;
        }
    }

    public WVViewController(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isInited = false;
        this.mContext = context;
    }

    public void loadUrl(String str, byte[] bArr) {
        if (!this.isInited) {
            a(null);
        }
        if (bArr != null && bArr.length != 0) {
            this.mWebView.postUrl(str, bArr);
        } else {
            this.mWebView.loadUrl(str);
        }
    }

    public WVViewController(Context context) {
        super(context);
        this.isInited = false;
        this.mContext = context;
    }
}
