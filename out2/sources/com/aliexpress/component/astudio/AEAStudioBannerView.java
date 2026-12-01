package com.aliexpress.component.astudio;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.embed.BaseEmbedView;
import android.taobao.windvane.webview.h;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.a;
import c1.c;
import com.alibaba.aliexpress.android.search.widget.j;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.astudio.holder.BannerItemLivingHolder;
import com.aliexpress.component.astudio.holder.BannerItemPreLivingHolder;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.l;
import com.aliexpress.ugc.components.modules.player.video.VideoPlayerLayout;
import com.google.gson.reflect.TypeToken;
import com.uc.webview.export.extension.EmbedViewConfig;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002BCB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\"\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\"\u0010#J%\u0010&\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0019H\u0016¢\u0006\u0004\b)\u0010\u001cJ\u000f\u0010*\u001a\u00020\u0004H\u0016¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\u0004H\u0016¢\u0006\u0004\b+\u0010\u0003J\u000f\u0010,\u001a\u00020\u0004H\u0016¢\u0006\u0004\b,\u0010\u0003J\u000f\u0010-\u001a\u00020\u0004H\u0016¢\u0006\u0004\b-\u0010\u0003J\u000f\u0010.\u001a\u00020\u0004H\u0016¢\u0006\u0004\b.\u0010\u0003R\u001c\u00101\u001a\b\u0012\u0004\u0012\u0002000/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00103\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001a\u0010@\u001a\u00060?R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006D"}, d2 = {"Lcom/aliexpress/component/astudio/AEAStudioBannerView;", "Landroid/taobao/windvane/embed/BaseEmbedView;", "<init>", "()V", "Lkotlin/l;", "pauseAnimationOrVideo", "destroyAnimationOrVideo", "startAnimationOrVideo", InitSecurityBridge.BLANK_STRING, "getViewType", "()Ljava/lang/String;", "id", "type", "Landroid/taobao/windvane/webview/h;", "webView", "Lcom/uc/webview/export/extension/EmbedViewConfig;", "params", InitSecurityBridge.BLANK_STRING, "init", "(Ljava/lang/String;Ljava/lang/String;Landroid/taobao/windvane/webview/h;Lcom/uc/webview/export/extension/EmbedViewConfig;)Z", "Landroid/content/Context;", "context", "Landroid/view/View;", "generateView", "(Landroid/content/Context;)Landroid/view/View;", InitSecurityBridge.BLANK_STRING, "position", "reportTrace", "(I)V", "Landroid/widget/RelativeLayout;", "layout", "index", "count", "Landroid/widget/LinearLayout;", "addIndicator", "(Landroid/widget/RelativeLayout;IILandroid/content/Context;)Landroid/widget/LinearLayout;", "holder", "selectIndex", "setIndicatorColor", "(Landroid/view/View;ILandroid/content/Context;)V", "visible", "onVisibilityChanged", "onDetachedFromWebView", "onAttachedToWebView", "onDestroy", "onResume", "onPause", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/component/astudio/BannerItemBean;", AHEWrapperView.DATA, "Ljava/util/List;", "spm", "Ljava/lang/String;", "Lcom/aliexpress/component/astudio/CustomViewPager;", "vp", "Lcom/aliexpress/component/astudio/CustomViewPager;", "Landroid/os/Handler;", "mHandler", "Landroid/os/Handler;", "getMHandler", "()Landroid/os/Handler;", "setMHandler", "(Landroid/os/Handler;)V", "Lcom/aliexpress/component/astudio/AEAStudioBannerView$TimeCountRunnable;", "timeCountRunnable", "Lcom/aliexpress/component/astudio/AEAStudioBannerView$TimeCountRunnable;", "MyPageAdapter", "TimeCountRunnable", "component-a_studio_release"}, k = 1, mv = {1, 4, 2})
public final class AEAStudioBannerView extends BaseEmbedView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private List<BannerItemBean> data;
    private String spm;
    private CustomViewPager vp;

    @NotNull
    private Handler mHandler = new Handler(Looper.getMainLooper());
    private TimeCountRunnable timeCountRunnable = new TimeCountRunnable();

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0015R$\u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u001d8\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!¨\u0006$"}, d2 = {"Lcom/aliexpress/component/astudio/AEAStudioBannerView$MyPageAdapter;", "Landroidx/viewpager/widget/a;", "<init>", "(Lcom/aliexpress/component/astudio/AEAStudioBannerView;)V", InitSecurityBridge.BLANK_STRING, "getCount", "()I", "Landroid/view/View;", "view", InitSecurityBridge.BLANK_STRING, "object", InitSecurityBridge.BLANK_STRING, "isViewFromObject", "(Landroid/view/View;Ljava/lang/Object;)Z", "Landroid/view/ViewGroup;", "container", "position", "instantiateItem", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "Lkotlin/l;", "setPrimaryItem", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "destroyItem", "currentHolder", "Landroid/view/View;", "getCurrentHolder", "()Landroid/view/View;", "setCurrentHolder", "(Landroid/view/View;)V", "Ljava/util/LinkedList;", "cacheLivingViews", "Ljava/util/LinkedList;", "getCacheLivingViews", "()Ljava/util/LinkedList;", "cachePreLivingView", "getCachePreLivingView", "component-a_studio_release"}, k = 1, mv = {1, 4, 2})
    public final class MyPageAdapter extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        private final LinkedList<View> cacheLivingViews = new LinkedList<>();

        @NotNull
        private final LinkedList<View> cachePreLivingView = new LinkedList<>();

        @Nullable
        private View currentHolder;

        public MyPageAdapter() {
        }

        public void destroyItem(@NotNull ViewGroup container, int position, @NotNull Object object) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2034959606")) {
                iSurgeon.surgeon$dispatch("-2034959606", new Object[]{this, container, Integer.valueOf(position), object});
                return;
            }
            i.f(container, "container");
            i.f(object, "object");
            try {
                container.removeView((View) object);
                ((View) object).findViewById(2131368286).pause();
                if (t.m(((BannerItemBean) AEAStudioBannerView.access$getData$p(AEAStudioBannerView.this).get(position)).getStatus(), BannerItemBean.LIVE_STATUS_LIVING, false)) {
                    this.cacheLivingViews.add(object);
                } else {
                    this.cachePreLivingView.add(object);
                }
            } catch (Exception e) {
                l.d(Constant.TAG, e, new Object[0]);
            }
        }

        @NotNull
        public final LinkedList<View> getCacheLivingViews() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "42580196") ? (LinkedList) iSurgeon.surgeon$dispatch("42580196", new Object[]{this}) : this.cacheLivingViews;
        }

        @NotNull
        public final LinkedList<View> getCachePreLivingView() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "733546000") ? (LinkedList) iSurgeon.surgeon$dispatch("733546000", new Object[]{this}) : this.cachePreLivingView;
        }

        public int getCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1235678625") ? ((Integer) iSurgeon.surgeon$dispatch("1235678625", new Object[]{this})).intValue() : AEAStudioBannerView.access$getData$p(AEAStudioBannerView.this).size();
        }

        @Nullable
        public final View getCurrentHolder() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-892037958") ? (View) iSurgeon.surgeon$dispatch("-892037958", new Object[]{this}) : this.currentHolder;
        }

        @NotNull
        public Object instantiateItem(@NotNull ViewGroup container, int position) {
            View viewA;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-66596268")) {
                return iSurgeon.surgeon$dispatch("-66596268", new Object[]{this, container, Integer.valueOf(position)});
            }
            i.f(container, "container");
            BannerItemBean bannerItemBean = (BannerItemBean) AEAStudioBannerView.access$getData$p(AEAStudioBannerView.this).get(position);
            if (t.m(bannerItemBean.getStatus(), BannerItemBean.LIVE_STATUS_LIVING, false)) {
                if (this.cacheLivingViews.size() == 0) {
                    viewA = j.a(2131559570, container, (ViewGroup) null, "LayoutInflater.from(cont…nner_living, null, false)", false);
                    AEAStudioBannerView aEAStudioBannerView = AEAStudioBannerView.this;
                    int size = AEAStudioBannerView.access$getData$p(aEAStudioBannerView).size();
                    Context context = container.getContext();
                    i.e(context, "container.context");
                    aEAStudioBannerView.addIndicator((RelativeLayout) viewA, position, size, context);
                } else {
                    View viewRemoveFirst = this.cacheLivingViews.removeFirst();
                    i.e(viewRemoveFirst, "cacheLivingViews.removeFirst()");
                    viewA = viewRemoveFirst;
                }
                AEAStudioBannerView aEAStudioBannerView2 = AEAStudioBannerView.this;
                Context context2 = container.getContext();
                i.e(context2, "container.context");
                aEAStudioBannerView2.setIndicatorColor(viewA, position, context2);
                new BannerItemLivingHolder(bannerItemBean, viewA);
            } else {
                if (this.cachePreLivingView.size() == 0) {
                    viewA = j.a(2131559571, container, (ViewGroup) null, "LayoutInflater.from(cont…ner_prelive, null, false)", false);
                    AEAStudioBannerView aEAStudioBannerView3 = AEAStudioBannerView.this;
                    int size2 = AEAStudioBannerView.access$getData$p(aEAStudioBannerView3).size();
                    Context context3 = container.getContext();
                    i.e(context3, "container.context");
                    aEAStudioBannerView3.addIndicator((RelativeLayout) viewA, position, size2, context3);
                } else {
                    View viewRemoveFirst2 = this.cachePreLivingView.removeFirst();
                    i.e(viewRemoveFirst2, "cachePreLivingView.removeFirst()");
                    viewA = viewRemoveFirst2;
                }
                AEAStudioBannerView aEAStudioBannerView4 = AEAStudioBannerView.this;
                Context context4 = container.getContext();
                i.e(context4, "container.context");
                aEAStudioBannerView4.setIndicatorColor(viewA, position, context4);
                new BannerItemPreLivingHolder(bannerItemBean, viewA);
            }
            container.addView(viewA);
            return viewA;
        }

        public boolean isViewFromObject(@NotNull View view, @NotNull Object object) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-51643709")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-51643709", new Object[]{this, view, object})).booleanValue();
            }
            i.f(view, "view");
            i.f(object, "object");
            return view.equals(object);
        }

        public final void setCurrentHolder(@Nullable View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1576557874")) {
                iSurgeon.surgeon$dispatch("-1576557874", new Object[]{this, view});
            } else {
                this.currentHolder = view;
            }
        }

        public void setPrimaryItem(@NotNull ViewGroup container, int position, @NotNull Object object) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1100589524")) {
                iSurgeon.surgeon$dispatch("-1100589524", new Object[]{this, container, Integer.valueOf(position), object});
                return;
            }
            i.f(container, "container");
            i.f(object, "object");
            super.setPrimaryItem(container, position, object);
            this.currentHolder = (View) object;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/component/astudio/AEAStudioBannerView$TimeCountRunnable;", "Ljava/lang/Runnable;", "<init>", "(Lcom/aliexpress/component/astudio/AEAStudioBannerView;)V", "Lkotlin/l;", "run", "()V", "component-a_studio_release"}, k = 1, mv = {1, 4, 2})
    public final class TimeCountRunnable implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public TimeCountRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "276668707")) {
                iSurgeon.surgeon$dispatch("276668707", new Object[]{this});
            } else {
                AEAStudioBannerView.access$getVp$p(AEAStudioBannerView.this).setCurrentItem((AEAStudioBannerView.access$getVp$p(AEAStudioBannerView.this).getCurrentItem() + 1) % AEAStudioBannerView.access$getData$p(AEAStudioBannerView.this).size());
                AEAStudioBannerView.this.getMHandler().postDelayed(this, ConfigUtils.INSTANCE.bannerLooperTime());
            }
        }
    }

    public static final /* synthetic */ List access$getData$p(AEAStudioBannerView aEAStudioBannerView) {
        List<BannerItemBean> list = aEAStudioBannerView.data;
        if (list != null) {
            return list;
        }
        i.o(AHEWrapperView.DATA);
        throw null;
    }

    public static final /* synthetic */ CustomViewPager access$getVp$p(AEAStudioBannerView aEAStudioBannerView) {
        CustomViewPager customViewPager = aEAStudioBannerView.vp;
        if (customViewPager != null) {
            return customViewPager;
        }
        i.o("vp");
        throw null;
    }

    private final void destroyAnimationOrVideo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "317038085")) {
            iSurgeon.surgeon$dispatch("317038085", new Object[]{this});
            return;
        }
        pauseAnimationOrVideo();
        CustomViewPager customViewPager = this.vp;
        if (customViewPager == null) {
            i.o("vp");
            throw null;
        }
        a adapter = customViewPager.getAdapter();
        if (adapter == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.aliexpress.component.astudio.AEAStudioBannerView.MyPageAdapter");
        }
        View currentHolder = ((MyPageAdapter) adapter).getCurrentHolder();
        VideoPlayerLayout videoPlayerLayout = currentHolder != null ? (VideoPlayerLayout) currentHolder.findViewById(2131368286) : null;
        if (videoPlayerLayout != null) {
            videoPlayerLayout.destory();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pauseAnimationOrVideo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1074672119")) {
            iSurgeon.surgeon$dispatch("-1074672119", new Object[]{this});
            return;
        }
        try {
            this.mHandler.removeCallbacks(this.timeCountRunnable);
            CustomViewPager customViewPager = this.vp;
            kotlin.l lVar = null;
            if (customViewPager == null) {
                i.o("vp");
                throw null;
            }
            a adapter = customViewPager.getAdapter();
            if (adapter == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.aliexpress.component.astudio.AEAStudioBannerView.MyPageAdapter");
            }
            View currentHolder = ((MyPageAdapter) adapter).getCurrentHolder();
            VideoPlayerLayout videoPlayerLayout = currentHolder != null ? (VideoPlayerLayout) currentHolder.findViewById(2131368286) : null;
            if (videoPlayerLayout != null) {
                videoPlayerLayout.pause();
                lVar = kotlin.l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startAnimationOrVideo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "957669405")) {
            iSurgeon.surgeon$dispatch("957669405", new Object[]{this});
            return;
        }
        try {
            this.mHandler.removeCallbacks(this.timeCountRunnable);
            this.mHandler.postDelayed(this.timeCountRunnable, ConfigUtils.INSTANCE.bannerLooperTime());
            CustomViewPager customViewPager = this.vp;
            kotlin.l lVar = null;
            if (customViewPager == null) {
                i.o("vp");
                throw null;
            }
            a adapter = customViewPager.getAdapter();
            if (adapter == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.aliexpress.component.astudio.AEAStudioBannerView.MyPageAdapter");
            }
            View currentHolder = ((MyPageAdapter) adapter).getCurrentHolder();
            VideoPlayerLayout videoPlayerLayout = currentHolder != null ? (VideoPlayerLayout) currentHolder.findViewById(2131368286) : null;
            if (videoPlayerLayout != null) {
                videoPlayerLayout.resume();
                lVar = kotlin.l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @NotNull
    public final LinearLayout addIndicator(@NotNull RelativeLayout layout, int index, int count, @NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1157940680")) {
            return (LinearLayout) iSurgeon.surgeon$dispatch("1157940680", new Object[]{this, layout, Integer.valueOf(index), Integer.valueOf(count), context});
        }
        i.f(layout, "layout");
        i.f(context, "context");
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        for (int i = 0; i < count; i++) {
            View view = new View(context);
            linearLayout.addView(view);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.leftMargin = c.a(6.0f);
            layoutParams2.gravity = 17;
        }
        layout.addView(linearLayout);
        linearLayout.getLayoutParams().width = -2;
        linearLayout.getLayoutParams().height = -2;
        ViewGroup.LayoutParams layoutParams3 = linearLayout.getLayoutParams();
        if (layoutParams3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        }
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
        layoutParams4.addRule(12);
        layoutParams4.addRule(14);
        layoutParams4.bottomMargin = c.a(12.0f);
        return linearLayout;
    }

    @NotNull
    public View generateView(@NotNull final Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1359884979")) {
            return (View) iSurgeon.surgeon$dispatch("-1359884979", new Object[]{this, context});
        }
        i.f(context, "context");
        List<BannerItemBean> list = this.data;
        if (list == null) {
            i.o(AHEWrapperView.DATA);
            throw null;
        }
        if (list.size() <= 0) {
            return new View(context);
        }
        this.vp = new CustomViewPager(context);
        reportTrace(0);
        CustomViewPager customViewPager = this.vp;
        if (customViewPager == null) {
            i.o("vp");
            throw null;
        }
        customViewPager.setOnPageChangeListener(new ViewPager.h() { // from class: com.aliexpress.component.astudio.AEAStudioBannerView.generateView.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onPageScrollStateChanged(int state) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1451569285")) {
                    iSurgeon2.surgeon$dispatch("-1451569285", new Object[]{this, Integer.valueOf(state)});
                }
            }

            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-567671014")) {
                    iSurgeon2.surgeon$dispatch("-567671014", new Object[]{this, Integer.valueOf(position), Float.valueOf(positionOffset), Integer.valueOf(positionOffsetPixels)});
                }
            }

            public void onPageSelected(int position) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-166347642")) {
                    iSurgeon2.surgeon$dispatch("-166347642", new Object[]{this, Integer.valueOf(position)});
                } else {
                    AEAStudioBannerView.this.reportTrace(position);
                }
            }
        });
        CustomViewPager customViewPager2 = this.vp;
        if (customViewPager2 == null) {
            i.o("vp");
            throw null;
        }
        customViewPager2.setOnMockClickListener(new CustomViewPager.OnMockClickListener() { // from class: com.aliexpress.component.astudio.AEAStudioBannerView.generateView.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.aliexpress.component.astudio.CustomViewPager.OnMockClickListener
            public final void onClick() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1423282564")) {
                    iSurgeon2.surgeon$dispatch("-1423282564", new Object[]{this});
                } else {
                    Nav.d(context).z(((BannerItemBean) AEAStudioBannerView.access$getData$p(AEAStudioBannerView.this).get(AEAStudioBannerView.access$getVp$p(AEAStudioBannerView.this).getCurrentItem())).getTargetUrl());
                }
            }
        });
        CustomViewPager customViewPager3 = this.vp;
        if (customViewPager3 == null) {
            i.o("vp");
            throw null;
        }
        customViewPager3.setAdapter(new MyPageAdapter());
        this.mHandler.postDelayed(this.timeCountRunnable, ConfigUtils.INSTANCE.bannerLooperTime());
        View view = ((BaseEmbedView) this).webView;
        if (view instanceof View) {
            if (view == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.View");
            }
            final View view2 = view;
            view2.setTag(Integer.valueOf(view2.getVisibility()));
            view2.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.aliexpress.component.astudio.AEAStudioBannerView.generateView.3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-706953832")) {
                        iSurgeon2.surgeon$dispatch("-706953832", new Object[]{this});
                        return;
                    }
                    int visibility = view2.getVisibility();
                    Object tag = view2.getTag();
                    if (tag == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                    }
                    if (((Integer) tag).intValue() != visibility) {
                        View view3 = view2;
                        view3.setTag(Integer.valueOf(view3.getVisibility()));
                        if (view2.getVisibility() == 0) {
                            AEAStudioBannerView.this.startAnimationOrVideo();
                        } else {
                            AEAStudioBannerView.this.pauseAnimationOrVideo();
                        }
                    }
                }
            });
        }
        ViewPager viewPager = this.vp;
        if (viewPager != null) {
            return viewPager;
        }
        i.o("vp");
        throw null;
    }

    @NotNull
    public final Handler getMHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1712356646") ? (Handler) iSurgeon.surgeon$dispatch("1712356646", new Object[]{this}) : this.mHandler;
    }

    @NotNull
    public String getViewType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "509718370") ? (String) iSurgeon.surgeon$dispatch("509718370", new Object[]{this}) : "AEAStudioBannerView";
    }

    public boolean init(@NotNull String id, @NotNull String type, @NotNull h webView, @NotNull EmbedViewConfig params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1508892920")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1508892920", new Object[]{this, id, type, webView, params})).booleanValue();
        }
        i.f(id, "id");
        i.f(type, "type");
        i.f(webView, "webView");
        i.f(params, "params");
        boolean zInit = super.init(id, type, webView, params);
        try {
            Object object = JSON.parseObject(String.valueOf(params.mObjectParam.get(AHEWrapperView.DATA)), new TypeToken<List<? extends BannerItemBean>>() { // from class: com.aliexpress.component.astudio.AEAStudioBannerView.init.1
            }.getType(), new Feature[0]);
            i.e(object, "JSON.parseObject(\n      …>() {}.type\n            )");
            this.data = (List) object;
            try {
                Object obj = params.mObjectParam.get("spm");
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                Map map = (Map) JSON.parseObject((String) obj, Map.class);
                i.e(map, "spm");
                this.spm = ch0.a.a() + '.' + map.get("spmb") + '.' + map.get("spmc");
                Result.constructor-impl(kotlin.l.a);
                return zInit;
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return zInit;
            }
        } catch (Exception e) {
            l.d(Constant.TAG, e, new Object[0]);
            return zInit;
        }
    }

    public void onAttachedToWebView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-839813512")) {
            iSurgeon.surgeon$dispatch("-839813512", new Object[]{this});
        } else {
            super.onAttachedToWebView();
            startAnimationOrVideo();
        }
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1411320168")) {
            iSurgeon.surgeon$dispatch("-1411320168", new Object[]{this});
        } else {
            super.onDestroy();
            destroyAnimationOrVideo();
        }
    }

    public void onDetachedFromWebView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-351458827")) {
            iSurgeon.surgeon$dispatch("-351458827", new Object[]{this});
        } else {
            super.onDetachedFromWebView();
            pauseAnimationOrVideo();
        }
    }

    public void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1270649436")) {
            iSurgeon.surgeon$dispatch("1270649436", new Object[]{this});
        } else {
            super/*android.taobao.windvane.jsbridge.WVApiPlugin*/.onPause();
            pauseAnimationOrVideo();
        }
    }

    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1911753941")) {
            iSurgeon.surgeon$dispatch("-1911753941", new Object[]{this});
        } else {
            super/*android.taobao.windvane.jsbridge.WVApiPlugin*/.onResume();
            startAnimationOrVideo();
        }
    }

    public void onVisibilityChanged(int visible) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-515476749")) {
            iSurgeon.surgeon$dispatch("-515476749", new Object[]{this, Integer.valueOf(visible)});
            return;
        }
        super.onVisibilityChanged(visible);
        if (visible == 1) {
            startAnimationOrVideo();
        } else {
            pauseAnimationOrVideo();
        }
    }

    public final void reportTrace(int position) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-713031871")) {
            iSurgeon.surgeon$dispatch("-713031871", new Object[]{this, Integer.valueOf(position)});
            return;
        }
        try {
            HashMap map = new HashMap();
            StringBuilder sb = new StringBuilder();
            String str = this.spm;
            if (str == null) {
                i.o("spm");
                throw null;
            }
            sb.append(str);
            sb.append('.');
            sb.append(position);
            map.put("spm-cnt", sb.toString());
            List<BannerItemBean> list = this.data;
            if (list == null) {
                i.o(AHEWrapperView.DATA);
                throw null;
            }
            String liveId = list.get(position).getLiveId();
            if (liveId == null) {
                liveId = InitSecurityBridge.BLANK_STRING;
            }
            map.put("id", liveId);
            ke.i.f("Page_astudio", "AStudio_Banner_Item_Exposure_Event", map);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void setIndicatorColor(@NotNull View holder, int selectIndex, @NotNull Context context) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2019914918")) {
            iSurgeon.surgeon$dispatch("-2019914918", new Object[]{this, holder, Integer.valueOf(selectIndex), context});
            return;
        }
        i.f(holder, "holder");
        i.f(context, "context");
        MyRelativeLayout myRelativeLayout = (MyRelativeLayout) holder;
        int childCount = myRelativeLayout.getChildCount();
        LinearLayout linearLayout = null;
        for (int i = 0; i < childCount; i++) {
            if (myRelativeLayout.getChildAt(i) instanceof LinearLayout) {
                View childAt = myRelativeLayout.getChildAt(i);
                if (childAt == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout");
                }
                linearLayout = (LinearLayout) childAt;
            }
        }
        Integer numValueOf = linearLayout != null ? Integer.valueOf(linearLayout.getChildCount()) : null;
        i.c(numValueOf);
        int iIntValue = numValueOf.intValue();
        for (int i2 = 0; i2 < iIntValue; i2++) {
            View childAt2 = linearLayout != null ? linearLayout.getChildAt(i2) : null;
            if (selectIndex == i2) {
                if (childAt2 != null) {
                    childAt2.setBackgroundDrawable(context.getResources().getDrawable(2131234020));
                }
                if (childAt2 != null && (layoutParams4 = childAt2.getLayoutParams()) != null) {
                    layoutParams4.width = c.a(7.0f);
                }
                if (childAt2 != null && (layoutParams3 = childAt2.getLayoutParams()) != null) {
                    layoutParams3.height = c.a(7.0f);
                }
            } else {
                if (childAt2 != null) {
                    childAt2.setBackgroundDrawable(context.getResources().getDrawable(2131234019));
                }
                if (childAt2 != null && (layoutParams2 = childAt2.getLayoutParams()) != null) {
                    layoutParams2.width = c.a(6.0f);
                }
                if (childAt2 != null && (layoutParams = childAt2.getLayoutParams()) != null) {
                    layoutParams.height = c.a(6.0f);
                }
            }
        }
    }

    public final void setMHandler(@NotNull Handler handler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "748461636")) {
            iSurgeon.surgeon$dispatch("748461636", new Object[]{this, handler});
        } else {
            i.f(handler, "<set-?>");
            this.mHandler = handler;
        }
    }
}
