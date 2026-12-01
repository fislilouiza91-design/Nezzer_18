package com.etao.feimagesearch.ui.tab.weex;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.weex.IWXRenderListener;
import com.taobao.weex.WXSDKInstance;
import com.taobao.weex.common.WXRenderStrategy;
import xf1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class BaseScanWeexView extends FrameLayout {
    protected View mInnerView;
    protected com.etao.feimagesearch.ui.tab.weex.a mInstance;

    public class a implements IWXRenderListener {
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f42240a;

        public b(String str) {
            this.f42240a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                BaseScanWeexView.access$000();
                BaseScanWeexView baseScanWeexView = BaseScanWeexView.this;
                baseScanWeexView.mInstance.renderByUrl(baseScanWeexView.getPageName(), this.f42240a, null, null, BaseScanWeexView.this.getWidth(), BaseScanWeexView.this.getHeight(), WXRenderStrategy.APPEND_ASYNC);
            } catch (Throwable unused) {
                e.b(BaseScanWeexView.access$000(), "loadUrl error.");
            }
        }
    }

    public BaseScanWeexView(@NonNull Context context) {
        this(context, null);
    }

    public static /* synthetic */ String access$000() {
        return "com.etao.feimagesearch.ui.tab.weex.BaseScanWeexView";
    }

    public abstract void afterViewCreated(WXSDKInstance wXSDKInstance, View view);

    public abstract void beforeInstanceLoad(Context context);

    public void destroy() {
        com.etao.feimagesearch.ui.tab.weex.a aVar = this.mInstance;
        if (aVar != null) {
            aVar.destroy();
            this.mInstance = null;
        }
        removeAllViews();
    }

    public abstract String getPageName();

    public void init(Context context) {
        try {
            beforeInstanceLoad(context);
        } catch (Throwable unused) {
            e.b("com.etao.feimagesearch.ui.tab.weex.BaseScanWeexView", "beforeInstanceLoad error");
        }
        try {
            if (this.mInstance == null) {
                com.etao.feimagesearch.ui.tab.weex.a aVar = new com.etao.feimagesearch.ui.tab.weex.a(context, this);
                this.mInstance = aVar;
                aVar.registerRenderListener(new a());
            }
        } catch (Throwable unused2) {
            e.b("com.etao.feimagesearch.ui.tab.weex.BaseScanWeexView", "BaseScanWeexView init error");
        }
    }

    public void loadUrl(String str) {
        post(new b(str));
    }

    public void pause() {
        com.etao.feimagesearch.ui.tab.weex.a aVar = this.mInstance;
        if (aVar != null) {
            aVar.onActivityPause();
        }
    }

    public void resume() {
        com.etao.feimagesearch.ui.tab.weex.a aVar = this.mInstance;
        if (aVar != null) {
            aVar.onActivityResume();
        }
    }

    public void start() {
        com.etao.feimagesearch.ui.tab.weex.a aVar = this.mInstance;
        if (aVar != null) {
            aVar.onActivityStart();
        }
    }

    public void stop() {
        com.etao.feimagesearch.ui.tab.weex.a aVar = this.mInstance;
        if (aVar != null) {
            aVar.onActivityStop();
        }
    }

    public BaseScanWeexView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public BaseScanWeexView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        init(context);
    }
}
