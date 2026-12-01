package com.alibaba.felin.optional.pulltorefresh;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PullToRefreshWebView extends PullToRefreshBase<WebView> {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final a f13029v = new a();

    public static class a implements PullToRefreshBase.g<WebView> {
    }

    public class b extends WebChromeClient {
        public b() {
        }

        @Override // android.webkit.WebChromeClient
        public final void onProgressChanged(WebView webView, int i12) {
            if (i12 == 100) {
                PullToRefreshWebView.this.onRefreshComplete();
            }
        }
    }

    @TargetApi(9)
    public final class c extends WebView {
        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // android.view.View
        public final boolean overScrollBy(int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, boolean z12) {
            boolean zOverScrollBy = super.overScrollBy(i12, i13, i14, i15, i16, i17, i18, i19, z12);
            PullToRefreshWebView pullToRefreshWebView = PullToRefreshWebView.this;
            com.alibaba.felin.optional.pulltorefresh.c.a(pullToRefreshWebView, i12, i14, i13, i15, (int) Math.max(0.0d, Math.floor(((WebView) pullToRefreshWebView.mRefreshableView).getScale() * ((WebView) pullToRefreshWebView.mRefreshableView).getContentHeight()) - ((double) ((getHeight() - getPaddingBottom()) - getPaddingTop()))), 2, 1.5f, z12);
            return zOverScrollBy;
        }
    }

    public PullToRefreshWebView(Context context) {
        super(context);
        b bVar = new b();
        setOnRefreshListener(f13029v);
        ((WebView) this.mRefreshableView).setWebChromeClient(bVar);
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public final PullToRefreshBase.Orientation getPullToRefreshScrollDirection() {
        return PullToRefreshBase.Orientation.VERTICAL;
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public boolean isReadyForPullEnd() {
        return ((double) ((WebView) this.mRefreshableView).getScrollY()) >= Math.floor((double) (((WebView) this.mRefreshableView).getScale() * ((float) ((WebView) this.mRefreshableView).getContentHeight()))) - ((double) ((WebView) this.mRefreshableView).getHeight());
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public boolean isReadyForPullStart() {
        return ((WebView) this.mRefreshableView).getScrollY() == 0;
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public void onPtrRestoreInstanceState(Bundle bundle) {
        super.onPtrRestoreInstanceState(bundle);
        ((WebView) this.mRefreshableView).restoreState(bundle);
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public void onPtrSaveInstanceState(Bundle bundle) {
        super.onPtrSaveInstanceState(bundle);
        ((WebView) this.mRefreshableView).saveState(bundle);
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public WebView createRefreshableView(Context context, AttributeSet attributeSet) {
        c cVar = new c(context, attributeSet);
        cVar.setId(2131368545);
        return cVar;
    }

    public PullToRefreshWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b bVar = new b();
        setOnRefreshListener(f13029v);
        ((WebView) this.mRefreshableView).setWebChromeClient(bVar);
    }

    public PullToRefreshWebView(Context context, PullToRefreshBase.Mode mode) {
        super(context, mode);
        b bVar = new b();
        setOnRefreshListener(f13029v);
        ((WebView) this.mRefreshableView).setWebChromeClient(bVar);
    }

    public PullToRefreshWebView(Context context, PullToRefreshBase.Mode mode, PullToRefreshBase.AnimationStyle animationStyle) {
        super(context, mode, animationStyle);
        b bVar = new b();
        setOnRefreshListener(f13029v);
        ((WebView) this.mRefreshableView).setWebChromeClient(bVar);
    }
}
