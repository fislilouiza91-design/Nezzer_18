package com.aliexpress.anc.core.container;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.MainThread;
import androidx.core.view.d0;
import androidx.core.view.x0;
import androidx.core.view.y0;
import androidx.fragment.app.g0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.viewholder2.w;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.anc.adapter.base.AbstractANCViewHolder;
import com.aliexpress.anc.core.container.exposure.ExposureHelper;
import com.aliexpress.anc.core.container.exposure.SearchExposureHelper;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.source.DataSourceCallbackManager;
import com.aliexpress.anc.core.container.uitoken.UiTokenHelper;
import com.aliexpress.anc.sticky.StickyGridLayoutManager;
import com.aliexpress.anc.sticky.StickyLinearLayoutManager;
import com.aliexpress.anc.sticky.StickyStaggeredLayoutManager;
import com.aliexpress.anc.view.ParentRecyclerView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.bumptech.glide.Glide;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.r;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\b\u0097\u0001\u0098\u0001\u0099\u0001\u009a\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$J\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020%¢\u0006\u0004\b,\u0010-J\u0015\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b2\u00101J\r\u00103\u001a\u00020\u000f¢\u0006\u0004\b3\u0010\u001dJ\u0017\u00105\u001a\u00020\u000f2\b\u0010/\u001a\u0004\u0018\u000104¢\u0006\u0004\b5\u00106J\u0017\u0010:\u001a\u0004\u0018\u0001092\u0006\u00108\u001a\u000207¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\u00020\n2\u0006\u00108\u001a\u000207¢\u0006\u0004\b<\u0010=J\u0015\u0010?\u001a\u00020\u000f2\u0006\u0010>\u001a\u000207¢\u0006\u0004\b?\u0010@J\u000f\u0010B\u001a\u0004\u0018\u00010A¢\u0006\u0004\bB\u0010CJ\u0017\u0010F\u001a\u00020\u00122\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bF\u0010GJ)\u0010K\u001a\u00020\u000f2\u0006\u0010H\u001a\u0002072\b\b\u0002\u0010I\u001a\u00020\n2\b\b\u0002\u0010J\u001a\u00020\u0012¢\u0006\u0004\bK\u0010LJ)\u0010N\u001a\u00020\u000f2\u0006\u0010M\u001a\u00020\n2\b\b\u0002\u0010I\u001a\u00020\n2\b\b\u0002\u0010J\u001a\u00020\u0012¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u00020\u000f2\b\b\u0002\u0010J\u001a\u00020\u0012¢\u0006\u0004\bP\u0010\u0015J\u0015\u0010S\u001a\u00020\u000f2\u0006\u0010R\u001a\u00020Q¢\u0006\u0004\bS\u0010TJ\u0017\u0010W\u001a\u00020\u000f2\b\u0010V\u001a\u0004\u0018\u00010U¢\u0006\u0004\bW\u0010XJ\r\u0010Y\u001a\u00020\u000f¢\u0006\u0004\bY\u0010\u001dJ\r\u0010Z\u001a\u00020\u000f¢\u0006\u0004\bZ\u0010\u001dJ\r\u0010[\u001a\u00020\u000f¢\u0006\u0004\b[\u0010\u001dJ\u000f\u0010\\\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\\\u0010\u001dJ\u000f\u0010]\u001a\u00020\u000fH\u0016¢\u0006\u0004\b]\u0010\u001dJ\u000f\u0010^\u001a\u00020\u000fH\u0016¢\u0006\u0004\b^\u0010\u001dJ\u000f\u0010_\u001a\u00020\u000fH\u0016¢\u0006\u0004\b_\u0010\u001dJ\r\u0010`\u001a\u00020\u000f¢\u0006\u0004\b`\u0010\u001dJ\r\u0010a\u001a\u00020\u000f¢\u0006\u0004\ba\u0010\u001dJ\u000f\u0010b\u001a\u00020\u000fH\u0014¢\u0006\u0004\bb\u0010\u001dJ#\u0010g\u001a\u00020\u00122\u0006\u0010d\u001a\u00020c2\f\u0010f\u001a\b\u0012\u0004\u0012\u0002070e¢\u0006\u0004\bg\u0010hJ+\u0010j\u001a\u00020\u00122\u0006\u0010d\u001a\u00020c2\u0006\u0010i\u001a\u00020\n2\f\u0010f\u001a\b\u0012\u0004\u0012\u0002070e¢\u0006\u0004\bj\u0010kJ+\u0010l\u001a\u00020\n2\u0006\u0010d\u001a\u00020c2\u0006\u0010i\u001a\u00020\n2\f\u0010f\u001a\b\u0012\u0004\u0012\u0002070e¢\u0006\u0004\bl\u0010mJ+\u0010o\u001a\u00020n2\u0006\u0010d\u001a\u00020c2\u0006\u0010i\u001a\u00020\n2\f\u0010f\u001a\b\u0012\u0004\u0012\u0002070e¢\u0006\u0004\bo\u0010pJ\u0015\u0010s\u001a\u00020\u000f2\u0006\u0010r\u001a\u00020q¢\u0006\u0004\bs\u0010tJ\u0017\u0010v\u001a\u00020\u000f2\b\u0010/\u001a\u0004\u0018\u00010u¢\u0006\u0004\bv\u0010wJ\u0017\u0010x\u001a\u0004\u0018\u0001092\u0006\u00108\u001a\u000207¢\u0006\u0004\bx\u0010;J\u0015\u0010y\u001a\u00020\n2\u0006\u0010I\u001a\u00020\n¢\u0006\u0004\by\u0010zJ\r\u0010{\u001a\u00020\n¢\u0006\u0004\b{\u0010|J\u001d\u0010~\u001a\u00020\u000f2\u0006\u0010}\u001a\u00020\n2\u0006\u0010I\u001a\u00020\n¢\u0006\u0004\b~\u0010\u007fJ\u0019\u0010\u0081\u0001\u001a\u00020\u000f2\u0007\u0010\u0080\u0001\u001a\u00020\n¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0016\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u0002070e¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0019\u0010\u0086\u0001\u001a\u00020\u000f2\u0007\u0010\u0085\u0001\u001a\u00020c¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J \u0010\u0088\u0001\u001a\u00020\u000f2\f\u0010>\u001a\b\u0012\u0004\u0012\u0002070eH\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J(\u0010\u008a\u0001\u001a\u00020\u000f2\u0014\u0010>\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002070e\u0018\u00010eH\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u0089\u0001J\"\u0010\u008b\u0001\u001a\u00020\u000f2\u000e\u0010>\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010eH\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u0089\u0001J\"\u0010\u008c\u0001\u001a\u00020\u000f2\u000e\u0010>\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010eH\u0002¢\u0006\u0006\b\u008c\u0001\u0010\u0089\u0001J)\u0010\u008e\u0001\u001a\u00020\u000f2\u0015\u0010\u008d\u0001\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002070e\u0018\u00010eH\u0002¢\u0006\u0006\b\u008e\u0001\u0010\u0089\u0001J\u0012\u0010\u008f\u0001\u001a\u00020UH\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001R!\u0010\u0096\u0001\u001a\u00030\u0091\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001¨\u0006\u009b\u0001"}, d2 = {"Lcom/aliexpress/anc/core/container/ANCContainerView;", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "Lcom/aliexpress/anc/core/container/ANCLifeDelegate$a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Let/b;", "viewPool", "Lkotlin/l;", "setAncViewPool", "(Let/b;)V", InitSecurityBridge.BLANK_STRING, "isAdaptive", "setAdaptiveHeight", "(Z)V", "Lcom/aliexpress/anc/core/container/ANCContainerView$LayoutType;", "type", "setLayoutType", "(Lcom/aliexpress/anc/core/container/ANCContainerView$LayoutType;)V", "canChildScrollUp", "()Z", "setSearchExposureStrategy", "()V", "Lcom/aliexpress/anc/core/container/ANCAdapterHelper;", "getAdapterHelper", "()Lcom/aliexpress/anc/core/container/ANCAdapterHelper;", "Lcom/aliexpress/anc/core/container/vm/o;", "ancViewModel", "setViewModel", "(Lcom/aliexpress/anc/core/container/vm/o;)V", "Lvt/b;", "getLayoutManager", "()Lvt/b;", "Lcom/aliexpress/anc/sticky/StickyLinearLayoutManager;", "layoutManager", "setLayoutManager", "(Lcom/aliexpress/anc/sticky/StickyLinearLayoutManager;)V", "setAncLayoutManger", "(Lvt/b;)V", "Lcom/aliexpress/anc/core/container/ANCContainerView$b;", "listener", "addOffsetListener", "(Lcom/aliexpress/anc/core/container/ANCContainerView$b;)V", "removeOffsetListener", "clearOffsetListener", "Lcom/aliexpress/anc/core/container/ANCContainerView$c;", "addStartDragListener", "(Lcom/aliexpress/anc/core/container/ANCContainerView$c;)V", "Lcom/aliexpress/anc/core/container/pojo/IAncItemModel;", "model", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getViewHolderByModel", "(Lcom/aliexpress/anc/core/container/pojo/IAncItemModel;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getDataPositionByModel", "(Lcom/aliexpress/anc/core/container/pojo/IAncItemModel;)I", AHEWrapperView.DATA, "notifyItemDataSetChanged", "(Lcom/aliexpress/anc/core/container/pojo/IAncItemModel;)V", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "Landroid/view/MotionEvent;", "ev", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "floor", "offset", "smooth", "scrollToFloor", "(Lcom/aliexpress/anc/core/container/pojo/IAncItemModel;IZ)V", "position", "scrollToPosition", "(IIZ)V", "scrollToTop", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "bindObserver", "(Landroidx/lifecycle/Lifecycle;)V", "Lut/b;", "loadMore", "setLoadMoreProvider", "(Lut/b;)V", "setLoadMoreEnd", "triggerExposure", "resetExposure", "onResume", "onPause", "onStop", "onDestroy", "refreshViewAppear", "refreshViewDisappear", "onDetachedFromWindow", InitSecurityBridge.BLANK_STRING, "key", InitSecurityBridge.BLANK_STRING, "remoteData", "verifyAndSaveSpData", "(Ljava/lang/String;Ljava/util/List;)Z", "limitCount", "verifyValidSPData", "(Ljava/lang/String;ILjava/util/List;)Z", "getValidSPDataSize", "(Ljava/lang/String;ILjava/util/List;)I", "Lcom/alibaba/fastjson/JSONArray;", "getValidSPDataList", "(Ljava/lang/String;ILjava/util/List;)Lcom/alibaba/fastjson/JSONArray;", "Lcom/aliexpress/anc/core/container/o;", ManifestProperty.FetchType.CONFIG, "setAncSpConfig", "(Lcom/aliexpress/anc/core/container/o;)V", "Lxt/b;", "addOnChildContainerHeightAdjustListener", "(Lxt/b;)V", "getStickyHolder", "findFirstVisibleItemPosWithOffset", "(I)I", "findLastVisibleItemPos", "()I", "pos", "setPendingAnchorPosition", "(II)V", "num", "setPreloadNumber", "(I)V", "getCurrentRenderModels", "()Ljava/util/List;", "stickyType", "setStickyType", "(Ljava/lang/String;)V", "setBody", "(Ljava/util/List;)V", "setSectionBody", "setTopSticky", "setBottomSticky", "originData", "setSectionList", "getLoadMoreProvider", "()Lut/b;", "Lut/a;", "M", "Lkotlin/e;", "getDefaultLoadMoreImpl", "()Lut/a;", "defaultLoadMoreImpl", "a", "LayoutType", "b", "c", "anc-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class ANCContainerView extends SwipeRefreshLayout implements ANCLifeDelegate.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final f C0;

    @Nullable
    public com.aliexpress.anc.core.container.vm.o D;

    @Nullable
    public final ParentRecyclerView E;

    @Nullable
    public final ANCCompositionLayout F;

    @NotNull
    public final ANCLifeDelegate G;

    @NotNull
    public LayoutType H;

    @Nullable
    public ArrayList I;

    @Nullable
    public ArrayList J;

    @NotNull
    public final ANCAdapterHelper K;

    @NotNull
    public vt.b L;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    @NotNull
    public final kotlin.e defaultLoadMoreImpl;

    @Nullable
    public ut.b N;
    public final int O;

    @Nullable
    public o P;

    @NotNull
    public final UiTokenHelper Q;

    @NotNull
    public com.aliexpress.anc.core.container.exposure.b R;

    @Nullable
    public IAncItemModel R0;

    @NotNull
    public String S;
    public float S0;

    @Nullable
    public ArrayList T;
    public float T0;
    public float U0;

    @Nullable
    public c V;
    public boolean V0;

    @NotNull
    public final kotlin.e<LinearLayout> W;
    public boolean W0;
    public boolean X0;

    @NotNull
    public final g Y0;

    @NotNull
    public final kotlin.e<LinearLayout> c0;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/aliexpress/anc/core/container/ANCContainerView$LayoutType;", InitSecurityBridge.BLANK_STRING, "state", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;II)V", "LAYOUT_LINEAR", "LAYOUT_STAGGERED", "LAYOUT_GRID", "anc-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum LayoutType {
        LAYOUT_LINEAR(0),
        LAYOUT_STAGGERED(1),
        LAYOUT_GRID(2);

        private final int state;

        LayoutType(int i) {
            this.state = i;
        }
    }

    public static final class a implements o {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: com.aliexpress.anc.core.container.ANCContainerView$a$a, reason: collision with other inner class name */
        public static final class C0026a implements y4.d {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public final boolean a(long j, @NotNull JSONObject jSONObject) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "2065136870") ? ((Boolean) iSurgeon.surgeon$dispatch("2065136870", new Object[]{this, Long.valueOf(j), jSONObject})).booleanValue() : y4.d.a.a(this, j, jSONObject);
            }
        }

        public static final class b implements ac0.a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // ac0.a
            public final void a(@Nullable AHESnapshotModel aHESnapshotModel) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-33155876")) {
                    iSurgeon.surgeon$dispatch("-33155876", new Object[]{this, aHESnapshotModel});
                }
            }
        }

        @Override // com.aliexpress.anc.core.container.o
        @NotNull
        public final y4.d l() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-846512155") ? (y4.d) iSurgeon.surgeon$dispatch("-846512155", new Object[]{this}) : new C0026a();
        }

        @Override // com.aliexpress.anc.core.container.o
        @NotNull
        public final ac0.a o() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "7587037") ? (ac0.a) iSurgeon.surgeon$dispatch("7587037", new Object[]{this}) : new b();
        }

        @Override // com.aliexpress.anc.core.container.o
        public final int p() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1902386335")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1902386335", new Object[]{this})).intValue();
            }
            return 3;
        }

        @Override // com.aliexpress.anc.core.container.o
        public final boolean q() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "818079028")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("818079028", new Object[]{this})).booleanValue();
            }
            return false;
        }

        @Override // com.aliexpress.anc.core.container.o
        public final boolean r(@NotNull IAncItemModel iAncItemModel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1396389849")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1396389849", new Object[]{this, iAncItemModel})).booleanValue();
            }
            kotlin.jvm.internal.i.f(iAncItemModel, "model");
            return false;
        }
    }

    public interface b {
        void p(@NotNull ViewGroup viewGroup, int i, int i2, int i3, int i4, int i5);
    }

    public interface c {
        boolean a(float f, boolean z, boolean z2);
    }

    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[LayoutType.values().length];
            iArr[LayoutType.LAYOUT_LINEAR.ordinal()] = 1;
            iArr[LayoutType.LAYOUT_GRID.ordinal()] = 2;
            iArr[LayoutType.LAYOUT_STAGGERED.ordinal()] = 3;
            a = iArr;
            int[] iArr2 = new int[Lifecycle.Event.values().length];
            iArr2[Lifecycle.Event.ON_RESUME.ordinal()] = 1;
            iArr2[Lifecycle.Event.ON_PAUSE.ordinal()] = 2;
            iArr2[Lifecycle.Event.ON_STOP.ordinal()] = 3;
            iArr2[Lifecycle.Event.ON_DESTROY.ordinal()] = 4;
            b = iArr2;
        }
    }

    public static final class e implements View.OnLayoutChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ RecyclerView.ViewHolder b;

        public e(RecyclerView.ViewHolder viewHolder) {
            this.b = viewHolder;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(@Nullable View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1474840783")) {
                iSurgeon.surgeon$dispatch("1474840783", new Object[]{this, view, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8)});
                return;
            }
            View view2 = this.b.itemView;
            kotlin.jvm.internal.i.e(view2, "holder.itemView");
            ANCContainerView.this.t(view2);
        }
    }

    public static final class f implements dt.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public f() {
        }

        @Override // dt.b
        public final void a() {
            DataSourceCallbackManager dataSourceCallbackManagerN1;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1155593338")) {
                iSurgeon.surgeon$dispatch("-1155593338", new Object[]{this});
                return;
            }
            com.aliexpress.anc.core.container.vm.o oVar = ANCContainerView.this.D;
            com.aliexpress.anc.core.container.vm.j jVar = oVar instanceof com.aliexpress.anc.core.container.vm.j ? (com.aliexpress.anc.core.container.vm.j) oVar : null;
            if (jVar == null || (dataSourceCallbackManagerN1 = jVar.n1()) == null) {
                return;
            }
            dataSourceCallbackManagerN1.a();
        }
    }

    public static final class g extends RecyclerView.OnScrollListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public int a;
        public int b;

        public g() {
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "688896410")) {
                iSurgeon.surgeon$dispatch("688896410", new Object[]{this, 0});
            } else {
                this.a = 0;
            }
        }

        public final void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1610044880")) {
                iSurgeon.surgeon$dispatch("-1610044880", new Object[]{this, recyclerView, Integer.valueOf(i)});
            } else {
                kotlin.jvm.internal.i.f(recyclerView, "recyclerView");
                super.onScrollStateChanged(recyclerView, i);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v1, types: [android.view.ViewGroup, com.aliexpress.anc.core.container.ANCContainerView] */
        public final void onScrolled(@NotNull RecyclerView recyclerView, int i, int i2) {
            IAncItemModel iAncItemModel;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-46196753")) {
                iSurgeon.surgeon$dispatch("-46196753", new Object[]{this, recyclerView, Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            kotlin.jvm.internal.i.f(recyclerView, "recyclerView");
            ?? r4 = ANCContainerView.this;
            int iD = r4.L.d();
            this.a += i2;
            this.b += i;
            if (recyclerView.computeVerticalScrollOffset() == 0) {
                this.a = 0;
            }
            try {
                int iA = r4.L.a();
                kotlin.l lVar = null;
                if (iD > iA) {
                    iAncItemModel = null;
                    break;
                }
                int i3 = iD;
                while (true) {
                    int i4 = i3 + 1;
                    dt.a aVar = r4.K.g().s().get(i3);
                    if (!(aVar instanceof qt.a)) {
                        if (aVar instanceof IAncItemModel) {
                            iAncItemModel = (IAncItemModel) aVar;
                            break;
                        }
                    } else if (i3 != iA) {
                        i3 = i4;
                    }
                    iAncItemModel = null;
                    break;
                }
                List<IAncItemModel> listI = r4.K.i();
                if (listI != null) {
                    iD = listI.indexOf(iAncItemModel);
                    lVar = kotlin.l.a;
                }
                Result.constructor-impl(lVar);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            int i5 = iD;
            List<b> list = r4.T;
            if (list != null) {
                for (b bVar : list) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    int iIntValue = InstrumentAPI.support(iSurgeon2, "1326270481") ? ((Integer) iSurgeon2.surgeon$dispatch("1326270481", new Object[]{this})).intValue() : this.b;
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    int i6 = i;
                    int i7 = i2;
                    bVar.p(r4, i6, i7, iIntValue, InstrumentAPI.support(iSurgeon3, "1326300272") ? ((Integer) iSurgeon3.surgeon$dispatch("1326300272", new Object[]{this})).intValue() : this.a, i5);
                    i = i6;
                    i2 = i7;
                }
            }
            r4.R.c();
        }
    }

    public static final class h implements dt.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;

        public h(int i, int i2) {
            this.b = i;
            this.c = i2;
        }

        @Override // dt.c
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "892636833")) {
                iSurgeon.surgeon$dispatch("892636833", new Object[]{this});
            } else {
                ANCContainerView.this.L.b(this.b, this.c);
            }
        }
    }

    public static final class i {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-626862517")) {
                iSurgeon.surgeon$dispatch("-626862517", new Object[]{this, Boolean.valueOf(z)});
            }
        }
    }

    public static final class j extends RecyclerView.OnScrollListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public boolean a;

        public final void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "509379297")) {
                iSurgeon.surgeon$dispatch("509379297", new Object[]{this, recyclerView, Integer.valueOf(i)});
                return;
            }
            kotlin.jvm.internal.i.f(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i);
            try {
                Context context = recyclerView.getContext();
                if (!(context instanceof Activity) || (!((Activity) context).isFinishing() && !((Activity) context).isDestroyed())) {
                    if (i == 0) {
                        if (this.a) {
                            Glide.with(context).t();
                        }
                        this.a = false;
                    } else if (i == 1 || i == 2) {
                        this.a = true;
                        Glide.with(context).s();
                    }
                    Result.constructor-impl(kotlin.l.a);
                }
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        public final void onScrolled(@NotNull RecyclerView recyclerView, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-985627618")) {
                iSurgeon.surgeon$dispatch("-985627618", new Object[]{this, recyclerView, Integer.valueOf(i), Integer.valueOf(i2)});
            } else {
                kotlin.jvm.internal.i.f(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, i, i2);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ANCContainerView(@NotNull Context context) {
        this(context, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005d  */
    public static void f(ANCContainerView aNCContainerView, com.aliexpress.anc.core.container.vm.o oVar, com.alibaba.arch.h hVar) {
        ParentRecyclerView parentRecyclerView;
        boolean z;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1535677821")) {
            iSurgeon.surgeon$dispatch("-1535677821", new Object[]{aNCContainerView, oVar, hVar});
            return;
        }
        kotlin.jvm.internal.i.f(oVar, "$this_run");
        if (kotlin.jvm.internal.i.a(hVar, com.alibaba.arch.h.d)) {
            ParentRecyclerView parentRecyclerView2 = aNCContainerView.E;
            if (parentRecyclerView2 != null) {
                parentRecyclerView2.loadMoreComplete();
            }
        } else if (hVar.a() && (parentRecyclerView = aNCContainerView.E) != null) {
            parentRecyclerView.loadMoreError(hVar.b);
        }
        if (!kotlin.jvm.internal.i.a(hVar, com.alibaba.arch.h.e)) {
            Boolean bool = (Boolean) oVar.h().d();
            z = bool == null ? false : bool.booleanValue();
        }
        aNCContainerView.setEnabled(z);
    }

    public static void g(ANCContainerView aNCContainerView, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "948841365")) {
            iSurgeon.surgeon$dispatch("948841365", new Object[]{aNCContainerView, list});
        } else {
            aNCContainerView.setTopSticky(list);
        }
    }

    private final ut.a getDefaultLoadMoreImpl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-203075423") ? (ut.a) iSurgeon.surgeon$dispatch("-203075423", new Object[]{this}) : (ut.a) this.defaultLoadMoreImpl.getValue();
    }

    private final ut.b getLoadMoreProvider() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "40029075")) {
            return (ut.b) iSurgeon.surgeon$dispatch("40029075", new Object[]{this});
        }
        ut.b bVar = this.N;
        return bVar == null ? getDefaultLoadMoreImpl() : bVar;
    }

    public static void i(ANCContainerView aNCContainerView, JSONObject jSONObject) {
        Boolean bool;
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1414171163")) {
            iSurgeon.surgeon$dispatch("-1414171163", new Object[]{aNCContainerView, jSONObject});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2046816827")) {
            iSurgeon2.surgeon$dispatch("-2046816827", new Object[]{aNCContainerView, jSONObject});
            return;
        }
        aNCContainerView.Q.d(jSONObject);
        if (jSONObject != null && (bool = jSONObject.getBoolean("compensate")) != null) {
            zBooleanValue = bool.booleanValue();
        }
        if (zBooleanValue) {
            ANCAdapterHelper aNCAdapterHelper = aNCContainerView.K;
            List<IAncItemModel> listI = aNCAdapterHelper.i();
            if (listI != null) {
                aNCContainerView.setBody(listI);
            }
            List<List<IAncItemModel>> listJ = aNCAdapterHelper.j();
            if (listJ == null) {
                return;
            }
            aNCContainerView.setSectionList(listJ);
        }
    }

    public static void j(ANCContainerView aNCContainerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-782526769")) {
            iSurgeon.surgeon$dispatch("-782526769", new Object[]{aNCContainerView});
        } else {
            aNCContainerView.Y0.b();
        }
    }

    public static void k(ANCContainerView aNCContainerView, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1160191884")) {
            iSurgeon.surgeon$dispatch("-1160191884", new Object[]{aNCContainerView, list});
        } else {
            aNCContainerView.setBottomSticky(list);
        }
    }

    public static void l(ANCContainerView aNCContainerView, Boolean bool) {
        ParentRecyclerView parentRecyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1739936955")) {
            iSurgeon.surgeon$dispatch("-1739936955", new Object[]{aNCContainerView, bool});
            return;
        }
        ParentRecyclerView parentRecyclerView2 = aNCContainerView.E;
        if (parentRecyclerView2 != null) {
            kotlin.jvm.internal.i.e(bool, "it");
            parentRecyclerView2.enableLoadMore(bool.booleanValue());
        }
        kotlin.jvm.internal.i.e(bool, "it");
        if (bool.booleanValue()) {
            ParentRecyclerView parentRecyclerView3 = aNCContainerView.E;
            if ((parentRecyclerView3 == null ? null : parentRecyclerView3.getLoadMoreProvider()) != null || (parentRecyclerView = aNCContainerView.E) == null) {
                return;
            }
            parentRecyclerView.setLoadMoreProvider(aNCContainerView.getLoadMoreProvider());
        }
    }

    public static void m(ANCContainerView aNCContainerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-762189394")) {
            iSurgeon.surgeon$dispatch("-762189394", new Object[]{aNCContainerView});
            return;
        }
        ParentRecyclerView parentRecyclerView = aNCContainerView.E;
        if (parentRecyclerView == null) {
            return;
        }
        parentRecyclerView.scrollInnerRVToTop();
    }

    public static void n(ANCContainerView aNCContainerView, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1871650941")) {
            iSurgeon.surgeon$dispatch("1871650941", new Object[]{aNCContainerView, list});
        } else {
            aNCContainerView.setSectionList(list);
        }
    }

    public static void p(ANCContainerView aNCContainerView, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-314283106")) {
            iSurgeon.surgeon$dispatch("-314283106", new Object[]{aNCContainerView, list});
        } else if (list != null) {
            aNCContainerView.setBody(list);
        } else {
            aNCContainerView.setBody(EmptyList.INSTANCE);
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
    public static void q(ANCContainerView aNCContainerView, com.alibaba.arch.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1130403748")) {
            iSurgeon.surgeon$dispatch("-1130403748", new Object[]{aNCContainerView, hVar});
        } else if (aNCContainerView.isEnabled()) {
            aNCContainerView.setRefreshing(kotlin.jvm.internal.i.a(hVar, com.alibaba.arch.h.e));
        }
    }

    public static void r(ANCContainerView aNCContainerView, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-872884730")) {
            iSurgeon.surgeon$dispatch("-872884730", new Object[]{aNCContainerView, bool});
        } else {
            kotlin.jvm.internal.i.e(bool, "it");
            aNCContainerView.setEnabled(bool.booleanValue());
        }
    }

    public static void s(ANCContainerView aNCContainerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "604660192")) {
            iSurgeon.surgeon$dispatch("604660192", new Object[]{aNCContainerView});
            return;
        }
        ParentRecyclerView parentRecyclerView = aNCContainerView.E;
        if (parentRecyclerView == null) {
            return;
        }
        parentRecyclerView.scrollInnerRVToTop();
    }

    public static /* synthetic */ void scrollToFloor$default(ANCContainerView aNCContainerView, IAncItemModel iAncItemModel, int i2, boolean z, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scrollToFloor");
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        aNCContainerView.scrollToFloor(iAncItemModel, i2, z);
    }

    public static /* synthetic */ void scrollToPosition$default(ANCContainerView aNCContainerView, int i2, int i3, boolean z, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scrollToPosition");
        }
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        if ((i4 & 4) != 0) {
            z = false;
        }
        aNCContainerView.scrollToPosition(i2, i3, z);
    }

    public static /* synthetic */ void scrollToTop$default(ANCContainerView aNCContainerView, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scrollToTop");
        }
        if ((i2 & 1) != 0) {
            z = false;
        }
        aNCContainerView.scrollToTop(z);
    }

    public static /* synthetic */ void setAdaptiveHeight$default(ANCContainerView aNCContainerView, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setAdaptiveHeight");
        }
        if ((i2 & 1) != 0) {
            z = true;
        }
        aNCContainerView.setAdaptiveHeight(z);
    }

    private final void setBody(List<? extends IAncItemModel> data) {
        IAncItemModel next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1672000008")) {
            iSurgeon.surgeon$dispatch("-1672000008", new Object[]{this, data});
            return;
        }
        ArrayList arrayListJ0 = y.j0(this.Q.a(data));
        try {
            Iterator<? extends IAncItemModel> it = data.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!next.isScrollable());
            try {
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                th = th;
                Result.constructor-impl(kotlin.g.a(th));
            }
        } catch (Throwable th2) {
            th = th2;
            next = null;
        }
        this.L.e(this.C0);
        ANCAdapterHelper aNCAdapterHelper = this.K;
        aNCAdapterHelper.x(data);
        aNCAdapterHelper.u(arrayListJ0);
        this.R.e(this.D);
        if (next != null) {
            u(next);
            return;
        }
        ParentRecyclerView parentRecyclerView = this.E;
        if (parentRecyclerView != null) {
            parentRecyclerView.resetInnerScroll();
        }
        this.R0 = null;
    }

    private final void setBottomSticky(List<? extends IAncItemModel> data) {
        ANCCompositionLayout aNCCompositionLayout = this.F;
        int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "749802086")) {
            iSurgeon.surgeon$dispatch("749802086", new Object[]{this, data});
            return;
        }
        boolean zW = w(data);
        if (aNCCompositionLayout != null) {
            aNCCompositionLayout.setBottomFloat(zW);
        }
        List listP = this.K.p(data, this.J, (ViewGroup) this.c0.getValue());
        ArrayList arrayList = null;
        if (listP != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listP) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    r.l();
                    throw null;
                }
                IAncItemModel iAncItemModel = (((AbstractANCViewHolder) obj) == null || data == null) ? null : (IAncItemModel) y.J(i2, data);
                if (iAncItemModel != null) {
                    arrayList2.add(iAncItemModel);
                }
                i2 = i3;
            }
            arrayList = arrayList2;
        }
        this.J = arrayList;
        if (aNCCompositionLayout == null) {
            return;
        }
        aNCCompositionLayout.requestLayout();
    }

    private final void setSectionBody(List<? extends List<? extends IAncItemModel>> data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1643230741")) {
            iSurgeon.surgeon$dispatch("-1643230741", new Object[]{this, data});
            return;
        }
        this.L.e(this.C0);
        ArrayList arrayList = new ArrayList();
        if (data != null) {
            Iterator<? extends List<? extends IAncItemModel>> it = data.iterator();
            while (it.hasNext()) {
                arrayList.addAll(it.next());
            }
        }
        ANCAdapterHelper aNCAdapterHelper = this.K;
        aNCAdapterHelper.x(arrayList);
        List<IAncItemModel> listV = aNCAdapterHelper.v(data, this.Q.a(arrayList));
        this.R.e(this.D);
        if (listV != null) {
            for (IAncItemModel iAncItemModel : listV) {
                if (iAncItemModel.isScrollable()) {
                    u(iAncItemModel);
                    return;
                }
            }
        }
        ParentRecyclerView parentRecyclerView = this.E;
        if (parentRecyclerView != null) {
            parentRecyclerView.resetInnerScroll();
        }
        this.R0 = null;
    }

    private final void setSectionList(List<? extends List<? extends IAncItemModel>> originData) {
        kotlin.l lVar;
        int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1817634449")) {
            iSurgeon.surgeon$dispatch("-1817634449", new Object[]{this, originData});
            return;
        }
        ANCAdapterHelper aNCAdapterHelper = this.K;
        if (originData == null) {
            lVar = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (List<? extends IAncItemModel> list : originData) {
                int i3 = i2 + 1;
                if (i2 == 0) {
                    arrayList.add(this.Q.a(list));
                } else {
                    arrayList.add(list);
                }
                i2 = i3;
            }
            aNCAdapterHelper.s(arrayList);
            lVar = kotlin.l.a;
        }
        if (lVar == null) {
            aNCAdapterHelper.s(null);
        }
    }

    private final void setTopSticky(List<? extends IAncItemModel> data) {
        ANCCompositionLayout aNCCompositionLayout = this.F;
        int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-878671340")) {
            iSurgeon.surgeon$dispatch("-878671340", new Object[]{this, data});
            return;
        }
        boolean zW = w(data);
        if (aNCCompositionLayout != null) {
            aNCCompositionLayout.setTopFloat(zW);
        }
        List listP = this.K.p(data, this.I, (ViewGroup) this.W.getValue());
        ArrayList arrayList = null;
        if (listP != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listP) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    r.l();
                    throw null;
                }
                IAncItemModel iAncItemModel = (((AbstractANCViewHolder) obj) == null || data == null) ? null : (IAncItemModel) y.J(i2, data);
                if (iAncItemModel != null) {
                    arrayList2.add(iAncItemModel);
                }
                i2 = i3;
            }
            arrayList = arrayList2;
        }
        this.I = arrayList;
        if (aNCCompositionLayout == null) {
            return;
        }
        aNCCompositionLayout.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setupView$lambda-3, reason: not valid java name */
    public static final void m69setupView$lambda3(ANCContainerView aNCContainerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1786139833")) {
            iSurgeon.surgeon$dispatch("1786139833", new Object[]{aNCContainerView});
            return;
        }
        kotlin.jvm.internal.i.f(aNCContainerView, "this$0");
        com.aliexpress.anc.core.container.vm.o oVar = aNCContainerView.D;
        if (oVar == null) {
            return;
        }
        oVar.l0(new i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setupView$lambda-4, reason: not valid java name */
    public static final void m70setupView$lambda4(ANCContainerView aNCContainerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1806477208")) {
            iSurgeon.surgeon$dispatch("1806477208", new Object[]{aNCContainerView});
            return;
        }
        kotlin.jvm.internal.i.f(aNCContainerView, "this$0");
        ParentRecyclerView parentRecyclerView = aNCContainerView.E;
        if (parentRecyclerView == null) {
            return;
        }
        parentRecyclerView.addOnScrollListener(new j());
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0092  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r5v4, types: [ct.b] */
    public static final void v(ANCContainerView aNCContainerView, IAncItemModel iAncItemModel) {
        x lifecycleOwner;
        Lifecycle lifecycle;
        ?? r0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "469524950")) {
            iSurgeon.surgeon$dispatch("469524950", new Object[]{aNCContainerView, iAncItemModel});
            return;
        }
        ParentRecyclerView parentRecyclerView = aNCContainerView.E;
        if (parentRecyclerView != null) {
            parentRecyclerView.resetInnerScroll();
        }
        ANCAdapterHelper aNCAdapterHelper = aNCContainerView.K;
        int iG = aNCAdapterHelper.g().E().g(-1, iAncItemModel);
        com.aliexpress.anc.adapter.multitype.c<Object, RecyclerView.ViewHolder> cVarC = aNCAdapterHelper.g().C(iG);
        ParentRecyclerView parentRecyclerView2 = aNCContainerView.E;
        ?? r3 = parentRecyclerView2;
        if (parentRecyclerView2 == null) {
            r3 = aNCContainerView;
        }
        RecyclerView.ViewHolder viewHolderPreInitHolder = cVarC.preInitHolder(r3, iAncItemModel);
        if (viewHolderPreInitHolder == null) {
            ?? G = aNCAdapterHelper.g();
            ParentRecyclerView parentRecyclerView3 = aNCContainerView.E;
            if (parentRecyclerView3 == null) {
                r0 = parentRecyclerView3;
                r0 = aNCContainerView;
            }
            r0 = parentRecyclerView3;
            viewHolderPreInitHolder = G.onCreateViewHolder(r0, iG);
        }
        AbstractANCViewHolder abstractANCViewHolder = viewHolderPreInitHolder instanceof AbstractANCViewHolder ? (AbstractANCViewHolder) viewHolderPreInitHolder : null;
        if (abstractANCViewHolder != null && (lifecycleOwner = cVarC.getLifecycleOwner()) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.a(abstractANCViewHolder);
        }
        View view = viewHolderPreInitHolder.itemView;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = g0.b(view) ? (ViewGroup) view : null;
            if (viewGroup != null && viewGroup.getChildCount() == 0) {
                viewHolderPreInitHolder.itemView.addOnLayoutChangeListener(aNCContainerView.new e(viewHolderPreInitHolder));
            } else {
                View view2 = viewHolderPreInitHolder.itemView;
                kotlin.jvm.internal.i.e(view2, "holder.itemView");
                aNCContainerView.t(view2);
            }
        } else {
            View view3 = viewHolderPreInitHolder.itemView;
            kotlin.jvm.internal.i.e(view3, "holder.itemView");
            aNCContainerView.t(view3);
        }
        ParentRecyclerView parentRecyclerView4 = aNCContainerView.E;
        if (parentRecyclerView4 == null) {
            return;
        }
        View view4 = viewHolderPreInitHolder.itemView;
        kotlin.jvm.internal.i.e(view4, "holder.itemView");
        parentRecyclerView4.setChildPagerContainer(view4);
    }

    public final void addOffsetListener(@NotNull b listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-542519207")) {
            iSurgeon.surgeon$dispatch("-542519207", new Object[]{this, listener});
            return;
        }
        kotlin.jvm.internal.i.f(listener, "listener");
        ArrayList arrayList = this.T;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.T = arrayList;
        }
        arrayList.add(listener);
    }

    public final void addOnChildContainerHeightAdjustListener(@Nullable xt.b listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "270512227")) {
            iSurgeon.surgeon$dispatch("270512227", new Object[]{this, listener});
            return;
        }
        ParentRecyclerView parentRecyclerView = this.E;
        if (parentRecyclerView == null) {
            return;
        }
        parentRecyclerView.setAdjustHeight(listener);
    }

    public final void addStartDragListener(@Nullable c listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-562605080")) {
            iSurgeon.surgeon$dispatch("-562605080", new Object[]{this, listener});
        } else {
            this.V = listener;
        }
    }

    public final void bindObserver(@NotNull Lifecycle lifecycle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1460299204")) {
            iSurgeon.surgeon$dispatch("-1460299204", new Object[]{this, lifecycle});
        } else {
            kotlin.jvm.internal.i.f(lifecycle, "lifecycle");
            lifecycle.a(this.G);
        }
    }

    public boolean canChildScrollUp() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1041788655")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1041788655", new Object[]{this})).booleanValue();
        }
        d0 d0Var = this.E;
        Boolean boolValueOf = d0Var == null ? null : Boolean.valueOf(d0Var.canScrollVertically(-1));
        if (boolValueOf == null) {
            return false;
        }
        return boolValueOf.booleanValue();
    }

    public final void clearOffsetListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1257885463")) {
            iSurgeon.surgeon$dispatch("1257885463", new Object[]{this});
            return;
        }
        ArrayList arrayList = this.T;
        if (arrayList == null) {
            return;
        }
        arrayList.clear();
    }

    public final int findFirstVisibleItemPosWithOffset(int offset) {
        IAncItemModel iAncItemModel;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1907585782")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1907585782", new Object[]{this, Integer.valueOf(offset)})).intValue();
        }
        int iC = this.L.c(offset);
        ANCAdapterHelper aNCAdapterHelper = this.K;
        if (iC >= aNCAdapterHelper.g().s().size()) {
            iC = aNCAdapterHelper.g().s().size() - 1;
        }
        if (iC == -1) {
            return -1;
        }
        int size = aNCAdapterHelper.g().s().size();
        if (iC >= size) {
            iAncItemModel = null;
            break;
        }
        int i2 = iC;
        while (true) {
            int i3 = i2 + 1;
            dt.a aVar = aNCAdapterHelper.g().s().get(i2);
            if (!(aVar instanceof qt.a)) {
                if (aVar instanceof IAncItemModel) {
                    iAncItemModel = (IAncItemModel) aVar;
                    break;
                }
            } else if (i3 < size) {
                i2 = i3;
            }
            iAncItemModel = null;
            break;
        }
        if (iAncItemModel == null && iC >= 0) {
            int i4 = iC;
            while (true) {
                int i5 = i4 - 1;
                dt.a aVar2 = aNCAdapterHelper.g().s().get(i4);
                if (!(aVar2 instanceof qt.a)) {
                    iAncItemModel = aVar2 instanceof IAncItemModel ? (IAncItemModel) aVar2 : null;
                    break;
                }
                if (i5 < 0) {
                    break;
                }
                i4 = i5;
            }
        }
        List<IAncItemModel> listI = aNCAdapterHelper.i();
        return listI == null ? iC : listI.indexOf(iAncItemModel);
    }

    public final int findLastVisibleItemPos() {
        IAncItemModel iAncItemModel;
        int size;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1805140620")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1805140620", new Object[]{this})).intValue();
        }
        int iA = this.L.a();
        ANCAdapterHelper aNCAdapterHelper = this.K;
        if (iA >= aNCAdapterHelper.g().s().size()) {
            iA = aNCAdapterHelper.g().s().size() - 1;
        }
        if (iA == -1) {
            return -1;
        }
        if (iA < 0) {
            iAncItemModel = null;
            break;
        }
        int i2 = iA;
        while (true) {
            int i3 = i2 - 1;
            dt.a aVar = aNCAdapterHelper.g().s().get(i2);
            if (!(aVar instanceof qt.a)) {
                if (aVar instanceof IAncItemModel) {
                    iAncItemModel = (IAncItemModel) aVar;
                    break;
                }
            } else if (i3 >= 0) {
                i2 = i3;
            }
            iAncItemModel = null;
            break;
        }
        if (iAncItemModel == null && iA < (size = aNCAdapterHelper.g().s().size())) {
            int i4 = iA;
            while (true) {
                int i5 = i4 + 1;
                dt.a aVar2 = aNCAdapterHelper.g().s().get(i4);
                if (!(aVar2 instanceof qt.a)) {
                    iAncItemModel = aVar2 instanceof IAncItemModel ? (IAncItemModel) aVar2 : null;
                    break;
                }
                if (i5 >= size) {
                    break;
                }
                i4 = i5;
            }
        }
        List<IAncItemModel> listI = aNCAdapterHelper.i();
        return listI == null ? iA : listI.indexOf(iAncItemModel);
    }

    @NotNull
    public final ANCAdapterHelper getAdapterHelper() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1986390768") ? (ANCAdapterHelper) iSurgeon.surgeon$dispatch("-1986390768", new Object[]{this}) : this.K;
    }

    @NotNull
    public final List<IAncItemModel> getCurrentRenderModels() {
        Object obj;
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1197543595")) {
            return (List) iSurgeon.surgeon$dispatch("1197543595", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        try {
            d0 d0Var = this.E;
            if (d0Var == null) {
                lVar = null;
            } else {
                x0 it = y0.a(d0Var).iterator();
                while (true) {
                    x0 x0Var = it;
                    if (!x0Var.hasNext()) {
                        break;
                    }
                    arrayList.add((IAncItemModel) this.K.g().s().get(d0Var.getChildViewHolder((View) x0Var.next()).getBindingAdapterPosition()));
                }
                lVar = kotlin.l.a;
            }
            obj = Result.constructor-impl(lVar);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
        return arrayList;
    }

    public final int getDataPositionByModel(@NotNull IAncItemModel model) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2086920260")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2086920260", new Object[]{this, model})).intValue();
        }
        kotlin.jvm.internal.i.f(model, "model");
        return this.K.g().s().indexOf(model);
    }

    @NotNull
    public final vt.b getLayoutManager() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1598190844") ? (vt.b) iSurgeon.surgeon$dispatch("-1598190844", new Object[]{this}) : this.L;
    }

    @Nullable
    public final RecyclerView getRecyclerView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2006276776") ? (RecyclerView) iSurgeon.surgeon$dispatch("-2006276776", new Object[]{this}) : this.E;
    }

    @Nullable
    public final RecyclerView.ViewHolder getStickyHolder(@NotNull IAncItemModel model) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2075312225")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("-2075312225", new Object[]{this, model});
        }
        kotlin.jvm.internal.i.f(model, "model");
        return this.L.i(model);
    }

    @NotNull
    public final JSONArray getValidSPDataList(@NotNull String key, int limitCount, @NotNull List<? extends IAncItemModel> remoteData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1886492040")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("1886492040", new Object[]{this, key, Integer.valueOf(limitCount), remoteData});
        }
        kotlin.jvm.internal.i.f(key, "key");
        kotlin.jvm.internal.i.f(remoteData, "remoteData");
        com.aliexpress.anc.core.container.vm.o oVar = this.D;
        com.aliexpress.anc.core.container.vm.m mVar = oVar instanceof com.aliexpress.anc.core.container.vm.m ? (com.aliexpress.anc.core.container.vm.m) oVar : null;
        JSONArray jSONArrayV0 = mVar != null ? mVar.V0(key, limitCount, remoteData) : null;
        return jSONArrayV0 == null ? new JSONArray() : jSONArrayV0;
    }

    public final int getValidSPDataSize(@NotNull String key, int limitCount, @NotNull List<? extends IAncItemModel> remoteData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "837407500")) {
            return ((Integer) iSurgeon.surgeon$dispatch("837407500", new Object[]{this, key, Integer.valueOf(limitCount), remoteData})).intValue();
        }
        kotlin.jvm.internal.i.f(key, "key");
        kotlin.jvm.internal.i.f(remoteData, "remoteData");
        com.aliexpress.anc.core.container.vm.o oVar = this.D;
        com.aliexpress.anc.core.container.vm.m mVar = oVar instanceof com.aliexpress.anc.core.container.vm.m ? (com.aliexpress.anc.core.container.vm.m) oVar : null;
        if (mVar == null) {
            return -1;
        }
        return mVar.W0(key, limitCount, remoteData);
    }

    @Nullable
    public final RecyclerView.ViewHolder getViewHolderByModel(@NotNull IAncItemModel model) {
        ParentRecyclerView parentRecyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1554037045")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("-1554037045", new Object[]{this, model});
        }
        kotlin.jvm.internal.i.f(model, "model");
        com.aliexpress.anc.core.container.vm.o oVar = this.D;
        if (oVar != null) {
            List list = (List) oVar.n().d();
            ANCAdapterHelper aNCAdapterHelper = this.K;
            if (list != null && list.contains(model)) {
                return aNCAdapterHelper.f(model);
            }
            List list2 = (List) oVar.H().d();
            if (list2 != null && list2.contains(model)) {
                return aNCAdapterHelper.f(model);
            }
            int iIndexOf = aNCAdapterHelper.g().s().indexOf(model);
            if (iIndexOf == -1 || (parentRecyclerView = this.E) == null) {
                return null;
            }
            return parentRecyclerView.findViewHolderForAdapterPosition(iIndexOf);
        }
        return null;
    }

    public final void notifyItemDataSetChanged(@NotNull IAncItemModel data) {
        ArrayList arrayList;
        RecyclerView.Adapter adapter;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2019083326")) {
            iSurgeon.surgeon$dispatch("-2019083326", new Object[]{this, data});
            return;
        }
        kotlin.jvm.internal.i.f(data, AHEWrapperView.DATA);
        int dataPositionByModel = getDataPositionByModel(data);
        if (dataPositionByModel != -1) {
            ParentRecyclerView parentRecyclerView = this.E;
            if (parentRecyclerView == null || (adapter = parentRecyclerView.getAdapter()) == null) {
                return;
            }
            adapter.notifyItemChanged(dataPositionByModel);
            return;
        }
        ArrayList arrayList2 = this.I;
        if ((arrayList2 != null && arrayList2.contains(data)) || ((arrayList = this.J) != null && arrayList.contains(data))) {
            this.K.m(data);
        }
    }

    @Override // com.aliexpress.anc.core.container.ANCLifeDelegate.a
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1093560880")) {
            iSurgeon.surgeon$dispatch("1093560880", new Object[]{this});
        } else {
            this.R.clear();
            x(Lifecycle.Event.ON_DESTROY);
        }
    }

    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-338859372")) {
            iSurgeon.surgeon$dispatch("-338859372", new Object[]{this});
        } else {
            super.onDetachedFromWindow();
            this.R.clear();
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c0  */
    public boolean onInterceptTouchEvent(@NotNull MotionEvent ev2) {
        boolean zA;
        c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-558817626")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-558817626", new Object[]{this, ev2})).booleanValue();
        }
        kotlin.jvm.internal.i.f(ev2, "ev");
        if (ev2.getAction() != 0) {
            if (ev2.getAction() == 2) {
                float fAbs = Math.abs(ev2.getRawX() - this.S0);
                float fAbs2 = Math.abs(ev2.getRawY() - this.T0);
                ParentRecyclerView parentRecyclerView = this.E;
                kotlin.jvm.internal.i.c(parentRecyclerView);
                boolean z = parentRecyclerView.computeVerticalScrollOffset() == 0;
                this.W0 = z;
                if (this.V0 || fAbs2 < fAbs || fAbs2 <= this.O || (cVar = this.V) == null) {
                    zA = false;
                } else {
                    if (this.X0) {
                        zA = z ? cVar.a(ev2.getRawY() - this.U0, false, true) : false;
                    } else {
                        zA = cVar.a(ev2.getRawY() - this.U0, true, this.W0);
                    }
                    this.V0 = zA;
                    this.W0 = false;
                    this.X0 = true;
                }
                this.U0 = ev2.getRawY();
            }
            if (ev2.getAction() != 1 || ev2.getAction() == 3) {
                this.W0 = false;
            }
            if (zA) {
                return true;
            }
            return super.onInterceptTouchEvent(ev2);
        }
        this.S0 = ev2.getRawX();
        float rawY = ev2.getRawY();
        this.T0 = rawY;
        this.X0 = false;
        this.U0 = rawY;
        this.V0 = false;
        zA = false;
        if (ev2.getAction() != 1) {
            this.W0 = false;
        } else {
            this.W0 = false;
        }
        if (zA) {
            return true;
        }
        return super.onInterceptTouchEvent(ev2);
    }

    @Override // com.aliexpress.anc.core.container.ANCLifeDelegate.a
    public void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-58586124")) {
            iSurgeon.surgeon$dispatch("-58586124", new Object[]{this});
        } else {
            refreshViewDisappear();
        }
    }

    @Override // com.aliexpress.anc.core.container.ANCLifeDelegate.a
    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-168383341")) {
            iSurgeon.surgeon$dispatch("-168383341", new Object[]{this});
        } else {
            refreshViewAppear();
        }
    }

    @Override // com.aliexpress.anc.core.container.ANCLifeDelegate.a
    public void onStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1373175970")) {
            iSurgeon.surgeon$dispatch("-1373175970", new Object[]{this});
        } else {
            x(Lifecycle.Event.ON_STOP);
        }
    }

    public final void refreshViewAppear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-975141578")) {
            iSurgeon.surgeon$dispatch("-975141578", new Object[]{this});
        } else {
            x(Lifecycle.Event.ON_RESUME);
        }
    }

    public final void refreshViewDisappear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-756298308")) {
            iSurgeon.surgeon$dispatch("-756298308", new Object[]{this});
        } else {
            x(Lifecycle.Event.ON_PAUSE);
        }
    }

    public final void removeOffsetListener(@NotNull b listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "987427688")) {
            iSurgeon.surgeon$dispatch("987427688", new Object[]{this, listener});
            return;
        }
        kotlin.jvm.internal.i.f(listener, "listener");
        ArrayList arrayList = this.T;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(listener);
    }

    public final void resetExposure() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1173905675")) {
            iSurgeon.surgeon$dispatch("-1173905675", new Object[]{this});
        } else {
            this.R.d();
        }
    }

    public final void scrollToFloor(@NotNull IAncItemModel floor, int offset, boolean smooth) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1151245133")) {
            iSurgeon.surgeon$dispatch("-1151245133", new Object[]{this, floor, Integer.valueOf(offset), Boolean.valueOf(smooth)});
        } else {
            kotlin.jvm.internal.i.f(floor, "floor");
            scrollToPosition(this.K.g().t(floor), offset, smooth);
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
    public final void scrollToPosition(int position, int offset, boolean smooth) {
        Object obj;
        d0 d0Var = this.E;
        int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1860591558")) {
            iSurgeon.surgeon$dispatch("1860591558", new Object[]{this, Integer.valueOf(position), Integer.valueOf(offset), Boolean.valueOf(smooth)});
            return;
        }
        if (position == -1) {
            return;
        }
        if (d0Var != null) {
            try {
                d0Var.stopScroll();
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
        }
        if (!smooth) {
            this.L.g(position, offset);
            if (position == 0) {
                post(new com.aliexpress.anc.core.container.e(this, i2));
            }
        } else if (offset == 0) {
            if (d0Var != null) {
                d0Var.smoothScrollToPosition(position);
            }
        } else if (d0Var != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1750240240")) {
                iSurgeon2.surgeon$dispatch("-1750240240", new Object[]{this, d0Var, Integer.valueOf(position), Integer.valueOf(offset)});
            } else {
                m mVar = new m(offset, d0Var.getContext());
                mVar.setTargetPosition(position);
                RecyclerView.LayoutManager layoutManager = d0Var.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.startSmoothScroll(mVar);
                }
            }
        }
        obj = Result.constructor-impl(Boolean.valueOf(post(new com.aliexpress.anc.core.container.f(this, i2))));
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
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
    public final void scrollToTop(boolean smooth) {
        int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-690106346")) {
            iSurgeon.surgeon$dispatch("-690106346", new Object[]{this, Boolean.valueOf(smooth)});
        } else {
            scrollToPosition(0, 0, smooth);
            post(new com.aliexpress.anc.core.container.g(this, i2));
        }
    }

    @Deprecated(message = "do not use it after")
    public final void setAdaptiveHeight(boolean isAdaptive) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1265145400")) {
            iSurgeon.surgeon$dispatch("-1265145400", new Object[]{this, Boolean.valueOf(isAdaptive)});
        }
    }

    public final void setAncLayoutManger(@NotNull vt.b layoutManager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-325805465")) {
            iSurgeon.surgeon$dispatch("-325805465", new Object[]{this, layoutManager});
            return;
        }
        kotlin.jvm.internal.i.f(layoutManager, "layoutManager");
        this.L.h();
        this.L = layoutManager;
        layoutManager.e(this.C0);
        ParentRecyclerView parentRecyclerView = this.E;
        if (parentRecyclerView == null) {
            return;
        }
        parentRecyclerView.setLayoutManager(this.L.get());
    }

    public final void setAncSpConfig(@NotNull o config) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "637982745")) {
            iSurgeon.surgeon$dispatch("637982745", new Object[]{this, config});
            return;
        }
        kotlin.jvm.internal.i.f(config, ManifestProperty.FetchType.CONFIG);
        this.P = config;
        com.aliexpress.anc.core.container.vm.o oVar = this.D;
        com.aliexpress.anc.core.container.vm.m mVar = oVar instanceof com.aliexpress.anc.core.container.vm.m ? (com.aliexpress.anc.core.container.vm.m) oVar : null;
        if (mVar == null) {
            return;
        }
        mVar.a1(config);
    }

    public final void setAncViewPool(@Nullable et.b viewPool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2037357797")) {
            iSurgeon.surgeon$dispatch("-2037357797", new Object[]{this, viewPool});
            return;
        }
        this.K.r(viewPool);
        ParentRecyclerView parentRecyclerView = this.E;
        if (parentRecyclerView == null) {
            return;
        }
        parentRecyclerView.setViewCacheExtension(viewPool == null ? null : viewPool.b());
    }

    @Deprecated(message = "use setAncLayoutManger instead")
    public final void setLayoutManager(@NotNull StickyLinearLayoutManager layoutManager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "791818796")) {
            iSurgeon.surgeon$dispatch("791818796", new Object[]{this, layoutManager});
            return;
        }
        kotlin.jvm.internal.i.f(layoutManager, "layoutManager");
        this.L.h();
        this.L = layoutManager;
        layoutManager.e(this.C0);
        ParentRecyclerView parentRecyclerView = this.E;
        if (parentRecyclerView == null) {
            return;
        }
        parentRecyclerView.setLayoutManager(this.L.get());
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
    public final void setLayoutType(@NotNull LayoutType type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1665093562")) {
            iSurgeon.surgeon$dispatch("1665093562", new Object[]{this, type});
            return;
        }
        kotlin.jvm.internal.i.f(type, "type");
        if (this.H == type) {
            return;
        }
        this.H = type;
        this.L.h();
        int i2 = d.a[type.ordinal()];
        if (i2 == 1) {
            this.L = new StickyLinearLayoutManager(getContext(), this.S);
        } else if (i2 == 2) {
            this.L = new StickyGridLayoutManager(getContext(), this.K.g());
        } else if (i2 == 3) {
            getContext();
            this.L = new StickyStaggeredLayoutManager(this.S);
        }
        this.L.e(this.C0);
        ParentRecyclerView parentRecyclerView = this.E;
        if (parentRecyclerView == null) {
            return;
        }
        parentRecyclerView.setLayoutManager(this.L.get());
    }

    public final void setLoadMoreEnd() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1196063489")) {
            iSurgeon.surgeon$dispatch("1196063489", new Object[]{this});
            return;
        }
        ParentRecyclerView parentRecyclerView = this.E;
        if (parentRecyclerView == null) {
            return;
        }
        parentRecyclerView.loadMoreEnd();
    }

    public final void setLoadMoreProvider(@Nullable ut.b loadMore) {
        ParentRecyclerView parentRecyclerView = this.E;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2117275811")) {
            iSurgeon.surgeon$dispatch("2117275811", new Object[]{this, loadMore});
            return;
        }
        this.N = loadMore;
        if ((parentRecyclerView == null ? null : parentRecyclerView.getLoadMoreProvider()) == null || parentRecyclerView == null) {
            return;
        }
        parentRecyclerView.setLoadMoreProvider(this.N);
    }

    public final void setPendingAnchorPosition(int pos, int offset) {
        DataSourceCallbackManager dataSourceCallbackManagerN1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "689885772")) {
            iSurgeon.surgeon$dispatch("689885772", new Object[]{this, Integer.valueOf(pos), Integer.valueOf(offset)});
            return;
        }
        com.aliexpress.anc.core.container.vm.o oVar = this.D;
        com.aliexpress.anc.core.container.vm.j jVar = oVar instanceof com.aliexpress.anc.core.container.vm.j ? (com.aliexpress.anc.core.container.vm.j) oVar : null;
        if (jVar == null || (dataSourceCallbackManagerN1 = jVar.n1()) == null) {
            return;
        }
        dataSourceCallbackManagerN1.e(new h(pos, offset));
    }

    public final void setPreloadNumber(int num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "601730900")) {
            iSurgeon.surgeon$dispatch("601730900", new Object[]{this, Integer.valueOf(num)});
            return;
        }
        ParentRecyclerView parentRecyclerView = this.E;
        if (parentRecyclerView == null) {
            return;
        }
        parentRecyclerView.setPreloadNumber(num);
    }

    public final void setSearchExposureStrategy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-167742393")) {
            iSurgeon.surgeon$dispatch("-167742393", new Object[]{this});
        } else {
            this.R = new SearchExposureHelper(this);
        }
    }

    public final void setStickyType(@NotNull String stickyType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "237694352")) {
            iSurgeon.surgeon$dispatch("237694352", new Object[]{this, stickyType});
            return;
        }
        kotlin.jvm.internal.i.f(stickyType, "stickyType");
        this.S = stickyType;
        ParentRecyclerView parentRecyclerView = this.E;
        if (parentRecyclerView == null) {
            return;
        }
        parentRecyclerView.setStickyType(stickyType);
    }

    @MainThread
    public final void setViewModel(@NotNull com.aliexpress.anc.core.container.vm.o ancViewModel) {
        int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1315815593")) {
            iSurgeon.surgeon$dispatch("-1315815593", new Object[]{this, ancViewModel});
            return;
        }
        kotlin.jvm.internal.i.f(ancViewModel, "ancViewModel");
        if (kotlin.jvm.internal.i.a(this.D, ancViewModel)) {
            return;
        }
        this.D = ancViewModel;
        this.K.t(ancViewModel);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1807448169")) {
            iSurgeon2.surgeon$dispatch("1807448169", new Object[]{this});
            return;
        }
        final com.aliexpress.anc.core.container.vm.o oVar = this.D;
        if (oVar == null) {
            return;
        }
        o aVar = this.P;
        if (aVar == null) {
            aVar = new a();
        }
        setAncSpConfig(aVar);
        LiveData<List<IAncItemModel>> liveDataN = oVar.n();
        com.aliexpress.anc.core.container.h hVar = new com.aliexpress.anc.core.container.h(this, i2);
        ANCLifeDelegate aNCLifeDelegate = this.G;
        liveDataN.f(aNCLifeDelegate, hVar);
        oVar.H().f(aNCLifeDelegate, new com.aliexpress.anc.core.container.i(this, i2));
        oVar.L().f(aNCLifeDelegate, new com.alibaba.global.verifysdk.card.d(this, 1));
        oVar.g0().f(aNCLifeDelegate, new com.alibaba.global.verifysdk.card.e(this, 1));
        oVar.i().f(aNCLifeDelegate, new com.alibaba.global.verifysdk.card.f(this, 1));
        oVar.getState().f(aNCLifeDelegate, new w(this, 1));
        oVar.c().f(aNCLifeDelegate, new f0() { // from class: com.aliexpress.anc.core.container.b
            public final void onChanged(Object obj) {
                ANCContainerView.f(this.a, oVar, (com.alibaba.arch.h) obj);
            }
        });
        oVar.b().f(aNCLifeDelegate, new com.alibaba.global.payment.ui.viewholder2.y(this, 1));
        oVar.h().f(aNCLifeDelegate, new com.aliexpress.anc.core.container.c(this, i2));
    }

    public final boolean t(View view) {
        ParentRecyclerView parentRecyclerView = this.E;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1398275264")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1398275264", new Object[]{this, view})).booleanValue();
        }
        if (view instanceof RecyclerView) {
            if (parentRecyclerView != null) {
                parentRecyclerView.setInnerRecyclerView((RecyclerView) view);
            }
            return true;
        }
        if (view instanceof ViewPager2) {
            if (parentRecyclerView != null) {
                parentRecyclerView.setInnerViewPager2((ViewPager2) view);
            }
            return true;
        }
        if (view instanceof ViewPager) {
            if (parentRecyclerView != null) {
                parentRecyclerView.setInnerViewPager((ViewPager) view);
            }
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount() - 1;
            if (childCount >= 0) {
                while (true) {
                    int i2 = childCount - 1;
                    View childAt = viewGroup.getChildAt(childCount);
                    kotlin.jvm.internal.i.e(childAt, "tempView.getChildAt(i)");
                    if (t(childAt)) {
                        return true;
                    }
                    if (i2 >= 0) {
                        childCount = i2;
                    }
                }
            }
        }
        return false;
    }

    public final void triggerExposure() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1026595476")) {
            iSurgeon.surgeon$dispatch("-1026595476", new Object[]{this});
        } else {
            this.R.c();
        }
    }

    public final void u(IAncItemModel iAncItemModel) {
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "893815093")) {
            iSurgeon.surgeon$dispatch("893815093", new Object[]{this, iAncItemModel});
            return;
        }
        IAncItemModel iAncItemModel2 = this.R0;
        if (iAncItemModel2 == null) {
            lVar = null;
        } else {
            if (!iAncItemModel2.sameFloor(iAncItemModel)) {
                v(this, iAncItemModel);
            }
            lVar = kotlin.l.a;
        }
        if (lVar == null) {
            v(this, iAncItemModel);
        }
        this.R0 = iAncItemModel;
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
    public final boolean verifyAndSaveSpData(@NotNull String key, @NotNull List<? extends IAncItemModel> remoteData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1123000872")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1123000872", new Object[]{this, key, remoteData})).booleanValue();
        }
        kotlin.jvm.internal.i.f(key, "key");
        kotlin.jvm.internal.i.f(remoteData, "remoteData");
        com.aliexpress.anc.core.container.vm.o oVar = this.D;
        com.aliexpress.anc.core.container.vm.m mVar = oVar instanceof com.aliexpress.anc.core.container.vm.m ? (com.aliexpress.anc.core.container.vm.m) oVar : null;
        if (mVar == null) {
            return false;
        }
        Context context = getContext();
        kotlin.jvm.internal.i.e(context, "context");
        return mVar.Z0(context, key, remoteData);
    }

    public final boolean verifyValidSPData(@NotNull String key, int limitCount, @NotNull List<? extends IAncItemModel> remoteData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2019030195")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2019030195", new Object[]{this, key, Integer.valueOf(limitCount), remoteData})).booleanValue();
        }
        kotlin.jvm.internal.i.f(key, "key");
        kotlin.jvm.internal.i.f(remoteData, "remoteData");
        com.aliexpress.anc.core.container.vm.o oVar = this.D;
        com.aliexpress.anc.core.container.vm.m mVar = oVar instanceof com.aliexpress.anc.core.container.vm.m ? (com.aliexpress.anc.core.container.vm.m) oVar : null;
        if (mVar == null) {
            return false;
        }
        return mVar.b1(key, limitCount, remoteData);
    }

    public final boolean w(List<? extends IAncItemModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2035702236")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2035702236", new Object[]{this, list})).booleanValue();
        }
        if (list == null) {
            return false;
        }
        Iterator<? extends IAncItemModel> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().isFloating()) {
                return true;
            }
        }
        return false;
    }

    public final void x(Lifecycle.Event event) {
        int iD;
        int iA;
        AbstractANCViewHolder abstractANCViewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1363328926")) {
            iSurgeon.surgeon$dispatch("-1363328926", new Object[]{this, event});
            return;
        }
        ParentRecyclerView parentRecyclerView = this.E;
        if (parentRecyclerView == null || (iD = this.L.d()) > (iA = this.L.a())) {
            return;
        }
        while (true) {
            int i2 = iD + 1;
            int i3 = d.b[event.ordinal()];
            if (i3 == 1) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = parentRecyclerView.findViewHolderForAdapterPosition(iD);
                abstractANCViewHolder = viewHolderFindViewHolderForAdapterPosition instanceof AbstractANCViewHolder ? (AbstractANCViewHolder) viewHolderFindViewHolderForAdapterPosition : null;
                if (abstractANCViewHolder != null) {
                    abstractANCViewHolder.viewWillAppear();
                }
            } else if (i3 == 2) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = parentRecyclerView.findViewHolderForAdapterPosition(iD);
                abstractANCViewHolder = viewHolderFindViewHolderForAdapterPosition2 instanceof AbstractANCViewHolder ? (AbstractANCViewHolder) viewHolderFindViewHolderForAdapterPosition2 : null;
                if (abstractANCViewHolder != null) {
                    abstractANCViewHolder.viewWillDisappear();
                }
            } else if (i3 == 3) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition3 = parentRecyclerView.findViewHolderForAdapterPosition(iD);
                abstractANCViewHolder = viewHolderFindViewHolderForAdapterPosition3 instanceof AbstractANCViewHolder ? (AbstractANCViewHolder) viewHolderFindViewHolderForAdapterPosition3 : null;
                if (abstractANCViewHolder != null) {
                    abstractANCViewHolder.ctxStopInternal();
                }
            } else if (i3 == 4) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition4 = parentRecyclerView.findViewHolderForAdapterPosition(iD);
                abstractANCViewHolder = viewHolderFindViewHolderForAdapterPosition4 instanceof AbstractANCViewHolder ? (AbstractANCViewHolder) viewHolderFindViewHolderForAdapterPosition4 : null;
                if (abstractANCViewHolder != null) {
                    abstractANCViewHolder.ctxDestroyInternal();
                }
            }
            if (iD == iA) {
                return;
            } else {
                iD = i2;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ANCContainerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.i.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
    public ANCContainerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        d0 d0Var;
        super(context, attributeSet);
        int i3 = 0;
        kotlin.jvm.internal.i.f(context, "context");
        ANCLifeDelegate aNCLifeDelegate = new ANCLifeDelegate(this);
        this.G = aNCLifeDelegate;
        this.H = LayoutType.LAYOUT_LINEAR;
        ANCAdapterHelper aNCAdapterHelper = new ANCAdapterHelper(aNCLifeDelegate);
        this.K = aNCAdapterHelper;
        this.L = new StickyLinearLayoutManager(getContext(), "sticky_type_replace");
        this.defaultLoadMoreImpl = kotlin.f.b(new kv1.a<ut.a>() { // from class: com.aliexpress.anc.core.container.ANCContainerView$defaultLoadMoreImpl$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            public final ut.a invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "2066604153")) {
                    return (ut.a) iSurgeon.surgeon$dispatch("2066604153", new Object[]{this});
                }
                Context context2 = this.this$0.getContext();
                kotlin.jvm.internal.i.e(context2, "context");
                return new ut.a(context2);
            }
        });
        this.Q = new UiTokenHelper();
        this.R = new ExposureHelper(this);
        this.S = "sticky_type_replace";
        this.W = kotlin.f.b(new kv1.a<LinearLayout>() { // from class: com.aliexpress.anc.core.container.ANCContainerView$topStickyContainerDelegate$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final LinearLayout m73invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1198027633")) {
                    return (LinearLayout) iSurgeon.surgeon$dispatch("-1198027633", new Object[]{this});
                }
                LinearLayout linearLayout = new LinearLayout(this.this$0.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setTag(ANCCompositionLayout.TAG_HEAD_CONTAINER);
                ANCCompositionLayout aNCCompositionLayout = this.this$0.F;
                if (aNCCompositionLayout == null) {
                    return linearLayout;
                }
                aNCCompositionLayout.addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
                return linearLayout;
            }
        });
        this.c0 = kotlin.f.b(new kv1.a<LinearLayout>() { // from class: com.aliexpress.anc.core.container.ANCContainerView$bottomStickyContainerDelegate$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final LinearLayout m71invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1161299069")) {
                    return (LinearLayout) iSurgeon.surgeon$dispatch("-1161299069", new Object[]{this});
                }
                LinearLayout linearLayout = new LinearLayout(this.this$0.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setTag(ANCCompositionLayout.TAG_BOTTOM_CONTAINER);
                ANCCompositionLayout aNCCompositionLayout = this.this$0.F;
                if (aNCCompositionLayout == null) {
                    return linearLayout;
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                layoutParams.gravity = 80;
                kotlin.l lVar = kotlin.l.a;
                aNCCompositionLayout.addView(linearLayout, layoutParams);
                return linearLayout;
            }
        });
        this.C0 = new f();
        g gVar = new g();
        this.Y0 = gVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-329294925")) {
            iSurgeon.surgeon$dispatch("-329294925", new Object[]{this, context, attributeSet, Integer.valueOf(i2)});
            return;
        }
        n.a.a(context, this);
        this.O = ViewConfiguration.get(context).getScaledTouchSlop();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1150356695")) {
            iSurgeon2.surgeon$dispatch("-1150356695", new Object[]{this});
            return;
        }
        this.E = (ParentRecyclerView) findViewById(2131366109);
        this.F = (ANCCompositionLayout) findViewById(2131363461);
        aNCLifeDelegate.a();
        ParentRecyclerView parentRecyclerView = this.E;
        if (parentRecyclerView != null) {
            parentRecyclerView.addOnScrollListener(gVar);
        }
        ParentRecyclerView parentRecyclerView2 = this.E;
        if (parentRecyclerView2 != null) {
            parentRecyclerView2.setLayoutManager(this.L.get());
        }
        ParentRecyclerView parentRecyclerView3 = this.E;
        if (parentRecyclerView3 != null) {
            parentRecyclerView3.setAdapter(aNCAdapterHelper.g());
        }
        ParentRecyclerView parentRecyclerView4 = this.E;
        if (parentRecyclerView4 != null) {
            parentRecyclerView4.addOnChildAttachStateChangeListener(new k(this));
        }
        setOnRefreshListener(new com.aliexpress.anc.core.container.a(this));
        ParentRecyclerView parentRecyclerView5 = this.E;
        if (parentRecyclerView5 != null) {
            parentRecyclerView5.setLoadMoreListener(new l(this));
        }
        ParentRecyclerView parentRecyclerView6 = this.E;
        if (parentRecyclerView6 != null) {
            parentRecyclerView6.setCloseGapStrategy(wt.d.a.e());
        }
        if (!wt.d.a.g() || (d0Var = this.E) == null) {
            return;
        }
        d0Var.post(new com.aliexpress.anc.core.container.d(this, i3));
    }
}
