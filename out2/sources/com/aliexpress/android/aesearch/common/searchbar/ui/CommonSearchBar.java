package com.aliexpress.android.aesearch.common.searchbar.ui;

import android.R;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.types.SearchBarStyleVariant;
import com.aliexpress.android.aesearch.common.searchbar.types.SearchBoxStyle;
import com.aliexpress.android.aesearch.service.searchbar.SearchBarOptions;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.module.home.service.IHomeService;
import com.aliexpress.module.message.service.widgets.MsgRemindView;
import gy.j;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001JJ\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0015\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0016\u0010\u000eJ\u000f\u0010\u0019\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0018\u0010\u000eJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001a\u0010\u000eJ\u001d\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010$\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0004¢\u0006\u0004\b$\u0010%J\u001d\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u0004¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\t¢\u0006\u0004\b-\u0010\fJ\u000f\u0010.\u001a\u00020\u0006H\u0014¢\u0006\u0004\b.\u0010\u000eJ\u000f\u0010/\u001a\u00020\u0006H\u0014¢\u0006\u0004\b/\u0010\u000eR$\u00106\u001a\u0002002\u0006\u00101\u001a\u0002008\u0006@BX\u0086.¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R$\u0010>\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001b\u0010D\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001b\u0010I\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010A\u001a\u0004\bG\u0010H¨\u0006K"}, d2 = {"Lcom/aliexpress/android/aesearch/common/searchbar/ui/CommonSearchBar;", "Landroid/widget/LinearLayout;", "Lgy/h;", "display", InitSecurityBridge.BLANK_STRING, "animateKeywordText", "Lkotlin/l;", "updateShading", "(Lgy/h;Z)V", InitSecurityBridge.BLANK_STRING, "query", "updateDisplayText", "(Ljava/lang/String;)V", "cancelKeywordTextAnimation$harness_ae_search_common_release", "()V", "cancelKeywordTextAnimation", "Lkotlin/Function0;", "onStart", "onStop", "setLifecycleCallbacks$harness_ae_search_common_release", "(Lkv1/a;Lkv1/a;)V", "setLifecycleCallbacks", "clearLifecycleCallbacks$harness_ae_search_common_release", "clearLifecycleCallbacks", "pauseForHostVisibility$harness_ae_search_common_release", "pauseForHostVisibility", "resumeForHostVisibility$harness_ae_search_common_release", "resumeForHostVisibility", "Lcom/aliexpress/android/aesearch/common/searchbar/types/SearchBoxStyle;", "style", "isLightMode", "updateAppearance", "(Lcom/aliexpress/android/aesearch/common/searchbar/types/SearchBoxStyle;Z)V", InitSecurityBridge.BLANK_STRING, "alpha", "animated", "applyStyleVariant", "(FZ)V", "isWhite", "updateBackArrowColor", "(ZZ)V", "show", "updateCameraBadge", "(Z)V", "colorString", "setShadingTextColor", "onAttachedToWindow", "onDetachedFromWindow", "Lcom/aliexpress/android/aesearch/service/searchbar/SearchBarOptions;", "<set-?>", "c", "Lcom/aliexpress/android/aesearch/service/searchbar/SearchBarOptions;", "getOptions", "()Lcom/aliexpress/android/aesearch/service/searchbar/SearchBarOptions;", "options", "Lcom/aliexpress/android/aesearch/common/searchbar/ui/d;", "d", "Lcom/aliexpress/android/aesearch/common/searchbar/ui/d;", "getListener", "()Lcom/aliexpress/android/aesearch/common/searchbar/ui/d;", "setListener", "(Lcom/aliexpress/android/aesearch/common/searchbar/ui/d;)V", "listener", "Lcom/aliexpress/android/aesearch/common/searchbar/ui/g;", "h", "Lkotlin/e;", "getStyleAnimator", "()Lcom/aliexpress/android/aesearch/common/searchbar/ui/g;", "styleAnimator", "Lcom/aliexpress/android/aesearch/common/searchbar/ui/h;", "i", "getShadingTextAnimator", "()Lcom/aliexpress/android/aesearch/common/searchbar/ui/h;", "shadingTextAnimator", "a", "harness-ae-search-common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CommonSearchBar extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @Deprecated
    public static final int BACK_ICON_SIZE_DP = 24;

    @Deprecated
    public static final int CONTAINER_MARGIN_END_DP = 0;

    @Deprecated
    @NotNull
    public static final String FOREGROUND_DARK = "#191919";

    @Deprecated
    @NotNull
    public static final String FOREGROUND_LIGHT = "#FFFFFF";

    @Deprecated
    public static final float ROTATION_RTL = 180.0f;

    @Deprecated
    @NotNull
    public static final String SHADING_TEXT_COLOR = "#191919";

    @Deprecated
    public static final int STROKE_ALPHA_OPAQUE = 255;

    @Deprecated
    public static final float STYLE_ALPHA_OPAQUE = 1.0f;

    @Deprecated
    public static final float STYLE_ALPHA_TRANSPARENT = 0.0f;

    @Deprecated
    public static final int TEXT_PADDING_START_DP = 0;

    @Deprecated
    public static final float TRANSPARENT_BORDER_OVERALL_ALPHA = 0.4f;

    @NotNull
    public final iy.a a;

    @Nullable
    public String b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public SearchBarOptions options;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public d listener;

    @NotNull
    public SearchBoxStyle e;
    public float f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final kotlin.e styleAnimator;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final kotlin.e shadingTextAnimator;

    @NotNull
    public final SearchBarLifecycleBinding j;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Context a;

        @NotNull
        public final FrameLayout b;

        @Nullable
        public SearchBarOptions c;

        public a(@NotNull Context context, @NotNull FrameLayout frameLayout) {
            this.a = context;
            this.b = frameLayout;
        }

        @NotNull
        public final CommonSearchBar a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2128115841")) {
                return (CommonSearchBar) iSurgeon.surgeon$dispatch("-2128115841", new Object[]{this});
            }
            CommonSearchBar commonSearchBar = new CommonSearchBar(this.a, null);
            SearchBarOptions searchBarOptions = this.c;
            if (searchBarOptions == null) {
                searchBarOptions = new SearchBarOptions(null, null, null, null, null, null, false, false, null, 65535);
            }
            commonSearchBar.options = searchBarOptions;
            CommonSearchBar.access$applyConfig(commonSearchBar);
            this.b.addView(commonSearchBar, new LinearLayout.LayoutParams(-1, -2));
            return commonSearchBar;
        }

        @NotNull
        public final a b(@NotNull SearchBarOptions searchBarOptions) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1322146334")) {
                return (a) iSurgeon.surgeon$dispatch("-1322146334", new Object[]{this, searchBarOptions});
            }
            this.c = searchBarOptions;
            return this;
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[SearchBoxStyle.values().length];
            iArr[SearchBoxStyle.BRANDZONE.ordinal()] = 1;
            iArr[SearchBoxStyle.TRANSPARENT_BORDER.ordinal()] = 2;
            iArr[SearchBoxStyle.DEFAULT.ordinal()] = 3;
            iArr[SearchBoxStyle.LIGHT.ordinal()] = 4;
            iArr[SearchBoxStyle.DARK.ordinal()] = 5;
            a = iArr;
            int[] iArr2 = new int[SearchBarStyleVariant.values().length];
            iArr2[SearchBarStyleVariant.DEFAULT.ordinal()] = 1;
            iArr2[SearchBarStyleVariant.TRANSPARENT_BORDER.ordinal()] = 2;
            b = iArr2;
        }
    }

    public static final class c extends androidx.core.view.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void onInitializeAccessibilityNodeInfo(@NotNull View view, @NotNull w wVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-352279733")) {
                iSurgeon.surgeon$dispatch("-352279733", new Object[]{this, view, wVar});
                return;
            }
            i.f(view, "host");
            i.f(wVar, "info");
            super.onInitializeAccessibilityNodeInfo(view, wVar);
            wVar.j("android.widget.Button");
        }
    }

    public CommonSearchBar(final Context context, DefaultConstructorMarker defaultConstructorMarker) {
        super(context);
        iy.a aVar = new iy.a(this);
        this.a = aVar;
        this.e = SearchBoxStyle.DEFAULT;
        this.f = 1.0f;
        this.g = true;
        this.styleAnimator = kotlin.f.b(new kv1.a<g>() { // from class: com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar$styleAnimator$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar$styleAnimator$2$2, reason: invalid class name */
            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            public final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements l<Integer, kotlin.l> {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public AnonymousClass2(Object obj) {
                    super(1, obj, CommonSearchBar.class, "applySearchButtonStyleAlpha", "applySearchButtonStyleAlpha(I)V", 0);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke(((Number) obj).intValue());
                    return kotlin.l.a;
                }

                public final void invoke(int i) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "284194911")) {
                        iSurgeon.surgeon$dispatch("284194911", new Object[]{this, Integer.valueOf(i)});
                    } else {
                        CommonSearchBar.access$applySearchButtonStyleAlpha((CommonSearchBar) ((CallableReference) this).receiver, i);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v11, types: [com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar$styleAnimator$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final g m405invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1765328865")) {
                    return (g) iSurgeon.surgeon$dispatch("-1765328865", new Object[]{this});
                }
                View viewB = this.this$0.a.b(2131362918);
                if (viewB == null) {
                    viewB = this.this$0;
                }
                View view = viewB;
                int iB = ContextCompat.b(context, 2131100073);
                int dimensionPixelSize = this.this$0.getResources().getDimensionPixelSize(2131165490);
                float dimension = this.this$0.getResources().getDimension(2131165489);
                int iB2 = ContextCompat.b(context, R.color.white);
                final CommonSearchBar commonSearchBar = this.this$0;
                return new g(view, iB, dimensionPixelSize, dimension, iB2, new g.a(new l<SearchBoxStyle, kotlin.l>() { // from class: com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar$styleAnimator$2.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((SearchBoxStyle) obj);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull SearchBoxStyle searchBoxStyle) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-976742204")) {
                            iSurgeon2.surgeon$dispatch("-976742204", new Object[]{this, searchBoxStyle});
                        } else {
                            i.f(searchBoxStyle, "style");
                            commonSearchBar.e = searchBoxStyle;
                        }
                    }
                }, new AnonymousClass2(this.this$0)));
            }
        });
        this.shadingTextAnimator = kotlin.f.b(new kv1.a<h>() { // from class: com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar$shadingTextAnimator$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r2v2, types: [com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar$shadingTextAnimator$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final h m404invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2057067675")) {
                    return (h) iSurgeon.surgeon$dispatch("-2057067675", new Object[]{this});
                }
                View viewB = this.this$0.a.b(2131367901);
                if (viewB == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                final CommonSearchBar commonSearchBar = this.this$0;
                return new h((TextView) viewB, new l<String, kotlin.l>() { // from class: com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar$shadingTextAnimator$2.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((String) obj);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull String str) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1137623095")) {
                            iSurgeon2.surgeon$dispatch("-1137623095", new Object[]{this, str});
                        } else {
                            i.f(str, AEDetailRichTextBannerItem.TYPE_TEXT);
                            commonSearchBar.a.k(2131362918, str);
                        }
                    }
                });
            }
        });
        this.j = new SearchBarLifecycleBinding();
        setOrientation(0);
        LayoutInflater.from(context).inflate(2131560900, (ViewGroup) this, true);
        aVar.l(2131362918);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1137077750")) {
            iSurgeon.surgeon$dispatch("-1137077750", new Object[]{this});
        } else {
            aVar.p(2131367901, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar$setupClickListeners$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m398invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m398invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "422232919")) {
                        iSurgeon2.surgeon$dispatch("422232919", new Object[]{this});
                        return;
                    }
                    d listener = this.this$0.getListener();
                    if (listener != null) {
                        listener.d(this.this$0.b);
                    }
                }
            });
            aVar.p(2131362918, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar$setupClickListeners$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m399invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m399invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "551315638")) {
                        iSurgeon2.surgeon$dispatch("551315638", new Object[]{this});
                        return;
                    }
                    d listener = this.this$0.getListener();
                    if (listener != null) {
                        listener.d(this.this$0.b);
                    }
                }
            });
            aVar.p(2131362542, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar$setupClickListeners$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m400invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m400invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "680398357")) {
                        iSurgeon2.surgeon$dispatch("680398357", new Object[]{this});
                        return;
                    }
                    d listener = this.this$0.getListener();
                    if (listener != null) {
                        listener.c(this.this$0.b);
                    }
                }
            });
            aVar.p(2131364144, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar$setupClickListeners$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m401invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m401invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "809481076")) {
                        iSurgeon2.surgeon$dispatch("809481076", new Object[]{this});
                        return;
                    }
                    d listener = this.this$0.getListener();
                    if (listener != null) {
                        listener.e();
                    }
                }
            });
            aVar.p(2131366452, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar$setupClickListeners$5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m402invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m402invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "938563795")) {
                        iSurgeon2.surgeon$dispatch("938563795", new Object[]{this});
                        return;
                    }
                    d listener = this.this$0.getListener();
                    if (listener != null) {
                        listener.e();
                    }
                }
            });
            aVar.p(2131362480, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar$setupClickListeners$6
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m403invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m403invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1067646514")) {
                        iSurgeon2.surgeon$dispatch("1067646514", new Object[]{this});
                        return;
                    }
                    d listener = this.this$0.getListener();
                    if (listener != null) {
                        listener.a();
                    }
                }
            });
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "938554971")) {
            iSurgeon2.surgeon$dispatch("938554971", new Object[]{this});
            return;
        }
        aVar.k(2131362542, getContext().getString(2131886429));
        String string = getContext().getString(2131886427);
        aVar.k(2131364144, string);
        aVar.k(2131366452, string);
        d(2131362542);
        d(2131364144);
        d(2131366452);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void access$applyConfig(CommonSearchBar commonSearchBar) throws NoWhenBranchMatchedException {
        float fFloatValue;
        commonSearchBar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1746145966")) {
            iSurgeon.surgeon$dispatch("1746145966", new Object[]{commonSearchBar});
            return;
        }
        SearchBarStyleVariant searchBarStyleVariantB = gy.c.b(commonSearchBar.getOptions().l());
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "834457198");
        float f = STYLE_ALPHA_TRANSPARENT;
        if (zSupport) {
            fFloatValue = ((Float) iSurgeon2.surgeon$dispatch("834457198", new Object[]{commonSearchBar, searchBarStyleVariantB})).floatValue();
        } else {
            int i = b.b[searchBarStyleVariantB.ordinal()];
            if (i == 1) {
                fFloatValue = 1.0f;
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                fFloatValue = STYLE_ALPHA_TRANSPARENT;
            }
        }
        commonSearchBar.f = fFloatValue;
        ISurgeon iSurgeon3 = $surgeonFlag;
        boolean zSupport2 = InstrumentAPI.support(iSurgeon3, "956410013");
        iy.a aVar = commonSearchBar.a;
        if (zSupport2) {
            iSurgeon3.surgeon$dispatch("956410013", new Object[]{commonSearchBar});
        } else {
            aVar.t(2131362913, commonSearchBar.getOptions().d());
            if (commonSearchBar.getOptions().d()) {
                IHomeService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class);
                View viewBuildLocalizeMsgViewWithContext = serviceInstance != null ? serviceInstance.buildLocalizeMsgViewWithContext(commonSearchBar.getContext()) : null;
                MsgRemindView msgRemindView = viewBuildLocalizeMsgViewWithContext instanceof MsgRemindView ? (MsgRemindView) viewBuildLocalizeMsgViewWithContext : null;
                if (msgRemindView != null) {
                    View viewB = aVar.b(2131362913);
                    if (viewB != null) {
                        FrameLayout frameLayout = (FrameLayout) viewB;
                        frameLayout.removeAllViews();
                        frameLayout.addView((View) msgRemindView, (ViewGroup.LayoutParams) new FrameLayout.LayoutParams(-1, -1));
                    }
                    msgRemindView.setOnClickPreHandler(new com.aliexpress.android.aesearch.common.searchbar.ui.c(commonSearchBar));
                }
            }
        }
        boolean zB = commonSearchBar.getOptions().b();
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1626933148")) {
            iSurgeon4.surgeon$dispatch("-1626933148", new Object[]{commonSearchBar, Boolean.valueOf(zB)});
        } else {
            aVar.t(2131362480, zB);
            if (zB) {
                aVar.o(2131362480, 2131233919);
                boolean z = commonSearchBar.getLayoutDirection() == 1;
                View viewB2 = aVar.b(2131362480);
                if (viewB2 != null) {
                    ImageView imageView = (ImageView) viewB2;
                    if (z) {
                        f = 180.0f;
                    }
                    imageView.setRotation(f);
                }
            }
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1444991626")) {
            iSurgeon5.surgeon$dispatch("1444991626", new Object[]{commonSearchBar});
        } else {
            aVar.t(2131366453, commonSearchBar.getOptions().c());
            aVar.t(2131366452, false);
            aVar.t(2131363136, commonSearchBar.getOptions().c());
            aVar.t(2131363157, false);
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "1151065463")) {
            iSurgeon6.surgeon$dispatch("1151065463", new Object[]{commonSearchBar});
        } else {
            int iB = commonSearchBar.b(24);
            View viewB3 = aVar.b(2131362480);
            if (viewB3 != null) {
                ImageView imageView2 = (ImageView) viewB3;
                ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
                layoutParams.width = iB;
                layoutParams.height = iB;
                imageView2.setLayoutParams(layoutParams);
            }
            aVar.m();
            View viewB4 = aVar.b(2131367901);
            if (viewB4 != null) {
                TextView textView = (TextView) viewB4;
                textView.setPaddingRelative(commonSearchBar.b(0), textView.getPaddingTop(), textView.getPaddingEnd(), textView.getPaddingBottom());
            }
        }
        aVar.t(2131362542, commonSearchBar.getOptions().e());
        commonSearchBar.setShadingTextColor("#191919");
        String strK = commonSearchBar.getOptions().k();
        if (strK != null) {
            String str = kotlin.text.w.E(strK) ? null : strK;
            if (str != null) {
                aVar.q(2131367901, str);
                aVar.k(2131362918, str);
            }
        }
        commonSearchBar.updateAppearance(commonSearchBar.c(commonSearchBar.f), commonSearchBar.g);
    }

    public static final void access$applySearchButtonStyleAlpha(CommonSearchBar commonSearchBar, int i) {
        commonSearchBar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1288892646")) {
            iSurgeon.surgeon$dispatch("-1288892646", new Object[]{commonSearchBar, Integer.valueOf(i)});
            return;
        }
        float f = ((i / STROKE_ALPHA_OPAQUE) * 0.6f) + 0.4f;
        iy.a aVar = commonSearchBar.a;
        aVar.e(f);
        boolean z = i >= 255;
        aVar.t(2131362919, z);
        aVar.t(2131364382, !z);
    }

    private final h getShadingTextAnimator() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-89634947") ? (h) iSurgeon.surgeon$dispatch("-89634947", new Object[]{this}) : (h) this.shadingTextAnimator.getValue();
    }

    private final g getStyleAnimator() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1123280185") ? (g) iSurgeon.surgeon$dispatch("-1123280185", new Object[]{this}) : (g) this.styleAnimator.getValue();
    }

    public final void a(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1464156027")) {
            iSurgeon.surgeon$dispatch("1464156027", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        String str = (!z || dh0.f.d()) ? FOREGROUND_LIGHT : "#191919";
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2110731079")) {
            iSurgeon2.surgeon$dispatch("2110731079", new Object[]{this, str});
            return;
        }
        iy.a aVar = this.a;
        aVar.j(str);
        aVar.l(2131362480);
    }

    public final void applyStyleVariant(float alpha, boolean animated) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1206079760")) {
            iSurgeon.surgeon$dispatch("-1206079760", new Object[]{this, Float.valueOf(alpha), Boolean.valueOf(animated)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        float fFloatValue = InstrumentAPI.support(iSurgeon2, "678600588") ? ((Float) iSurgeon2.surgeon$dispatch("678600588", new Object[]{this, Float.valueOf(alpha)})).floatValue() : kotlin.ranges.h.a(alpha, 1.0f);
        if (this.f == fFloatValue && getStyleAnimator().f() == null) {
            return;
        }
        this.f = fFloatValue;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1981822470")) {
            iSurgeon3.surgeon$dispatch("-1981822470", new Object[]{this, Float.valueOf(fFloatValue), Boolean.valueOf(animated)});
            return;
        }
        SearchBoxStyle searchBoxStyle = this.e;
        if (searchBoxStyle == SearchBoxStyle.DEFAULT || searchBoxStyle == SearchBoxStyle.TRANSPARENT_BORDER) {
            int iE = e(fFloatValue);
            int iE2 = getStyleAnimator().e();
            SearchBoxStyle searchBoxStyleC = c(fFloatValue);
            if (animated) {
                getStyleAnimator().b(iE, iE2, searchBoxStyleC);
            } else {
                getStyleAnimator().g(iE, searchBoxStyleC);
            }
        }
    }

    public final int b(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1371575609") ? ((Integer) iSurgeon.surgeon$dispatch("1371575609", new Object[]{this, Integer.valueOf(i)})).intValue() : (int) (i * getResources().getDisplayMetrics().density);
    }

    public final SearchBoxStyle c(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-864649195")) {
            return (SearchBoxStyle) iSurgeon.surgeon$dispatch("-864649195", new Object[]{this, Float.valueOf(f)});
        }
        return f <= STYLE_ALPHA_TRANSPARENT ? SearchBoxStyle.TRANSPARENT_BORDER : SearchBoxStyle.DEFAULT;
    }

    public final void cancelKeywordTextAnimation$harness_ae_search_common_release() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "253889124")) {
            iSurgeon.surgeon$dispatch("253889124", new Object[]{this});
        } else {
            getShadingTextAnimator().b();
        }
    }

    public final void clearLifecycleCallbacks$harness_ae_search_common_release() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1471231461")) {
            iSurgeon.surgeon$dispatch("-1471231461", new Object[]{this});
        } else {
            this.j.b();
        }
    }

    public final void d(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1512887023")) {
            iSurgeon.surgeon$dispatch("-1512887023", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        View viewB = this.a.b(i);
        if (viewB != null) {
            ViewCompat.p(viewB, new c());
        }
    }

    public final int e(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1394532416") ? ((Integer) iSurgeon.surgeon$dispatch("-1394532416", new Object[]{this, Float.valueOf(f)})).intValue() : (int) (f * STROKE_ALPHA_OPAQUE);
    }

    @Nullable
    public final d getListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "381907864") ? (d) iSurgeon.surgeon$dispatch("381907864", new Object[]{this}) : this.listener;
    }

    @NotNull
    public final SearchBarOptions getOptions() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1779130564")) {
            return (SearchBarOptions) iSurgeon.surgeon$dispatch("-1779130564", new Object[]{this});
        }
        SearchBarOptions searchBarOptions = this.options;
        if (searchBarOptions != null) {
            return searchBarOptions;
        }
        i.o("options");
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1952638210")) {
            iSurgeon.surgeon$dispatch("-1952638210", new Object[]{this});
        } else {
            super.onAttachedToWindow();
            this.j.a(ViewTreeLifecycleOwner.a(this));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-494163295")) {
            iSurgeon.surgeon$dispatch("-494163295", new Object[]{this});
            return;
        }
        this.j.h();
        super.onDetachedFromWindow();
        getStyleAnimator().d();
        getShadingTextAnimator().b();
    }

    public final void pauseForHostVisibility$harness_ae_search_common_release() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-368605687")) {
            iSurgeon.surgeon$dispatch("-368605687", new Object[]{this});
        } else {
            this.j.c();
        }
    }

    public final void resumeForHostVisibility$harness_ae_search_common_release() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "939698496")) {
            iSurgeon.surgeon$dispatch("939698496", new Object[]{this});
        } else {
            this.j.e();
        }
    }

    public final void setLifecycleCallbacks$harness_ae_search_common_release(@NotNull kv1.a<kotlin.l> onStart, @NotNull kv1.a<kotlin.l> onStop) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "956595966")) {
            iSurgeon.surgeon$dispatch("956595966", new Object[]{this, onStart, onStop});
            return;
        }
        i.f(onStart, "onStart");
        i.f(onStop, "onStop");
        SearchBarLifecycleBinding searchBarLifecycleBinding = this.j;
        searchBarLifecycleBinding.f(onStart, onStop);
        if (isAttachedToWindow()) {
            searchBarLifecycleBinding.a(ViewTreeLifecycleOwner.a(this));
        }
    }

    public final void setListener(@Nullable d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1977185356")) {
            iSurgeon.surgeon$dispatch("1977185356", new Object[]{this, dVar});
        } else {
            this.listener = dVar;
        }
    }

    public final void setShadingTextColor(@NotNull String colorString) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2084093146")) {
            iSurgeon.surgeon$dispatch("2084093146", new Object[]{this, colorString});
        } else {
            i.f(colorString, "colorString");
            this.a.s(2131367901, colorString);
        }
    }

    public final void updateAppearance(@NotNull SearchBoxStyle style, boolean isLightMode) {
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1625172694")) {
            iSurgeon.surgeon$dispatch("-1625172694", new Object[]{this, style, Boolean.valueOf(isLightMode)});
            return;
        }
        i.f(style, "style");
        this.g = isLightMode;
        if (style == SearchBoxStyle.DEFAULT || style == SearchBoxStyle.TRANSPARENT_BORDER) {
            getStyleAnimator().g(e(this.f), c(this.f));
            a(isLightMode);
            return;
        }
        getStyleAnimator().d();
        iy.a aVar = this.a;
        aVar.e(1.0f);
        this.e = style;
        int i2 = b.a[style.ordinal()];
        if (i2 == 1) {
            i = 2131231193;
        } else if (i2 == 2) {
            i = 2131231196;
        } else if (i2 == 3) {
            i = 2131231192;
        } else if (i2 == 4) {
            i = 2131231195;
        } else {
            if (i2 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            i = 2131231194;
        }
        aVar.f(ContextCompat.c.b(getContext(), i));
        a(isLightMode);
    }

    public final void updateBackArrowColor(boolean isWhite, boolean isLightMode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "788030338")) {
            iSurgeon.surgeon$dispatch("788030338", new Object[]{this, Boolean.valueOf(isWhite), Boolean.valueOf(isLightMode)});
            return;
        }
        if (!isWhite) {
            a(isLightMode);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2110731079")) {
            iSurgeon2.surgeon$dispatch("2110731079", new Object[]{this, FOREGROUND_LIGHT});
            return;
        }
        iy.a aVar = this.a;
        aVar.j(FOREGROUND_LIGHT);
        aVar.l(2131362480);
    }

    public final void updateCameraBadge(boolean show) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1762919627")) {
            iSurgeon.surgeon$dispatch("1762919627", new Object[]{this, Boolean.valueOf(show)});
        } else {
            this.a.t(2131363157, show);
        }
    }

    public final void updateDisplayText(@NotNull String query) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1563824190")) {
            iSurgeon.surgeon$dispatch("-1563824190", new Object[]{this, query});
            return;
        }
        i.f(query, "query");
        if (query.length() == 0) {
            return;
        }
        this.b = query;
        getShadingTextAnimator().c(query, false);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    public final void updateShading(@NotNull gy.h display, boolean animateKeywordText) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "739638674")) {
            iSurgeon.surgeon$dispatch("739638674", new Object[]{this, display, Boolean.valueOf(animateKeywordText)});
            return;
        }
        i.f(display, "display");
        this.b = display.c();
        String strD = display.d();
        if (strD == null) {
            strD = getContext().getString(2131889152);
        } else {
            if (kotlin.text.w.E(strD)) {
                strD = null;
            }
            if (strD == null) {
                strD = getContext().getString(2131889152);
            }
        }
        h shadingTextAnimator = getShadingTextAnimator();
        i.e(strD, AEDetailRichTextBannerItem.TYPE_TEXT);
        shadingTextAnimator.c(strD, animateKeywordText);
        j jVarB = display.b();
        String strA = jVarB != null ? jVarB.a() : null;
        iy.a aVar = this.a;
        if (strA == null || strA.length() == 0) {
            aVar.t(2131364395, false);
            aVar.n();
            return;
        }
        aVar.t(2131364395, true);
        View viewB = aVar.b(2131364395);
        if (viewB != null) {
            te.g.n().q((ImageView) viewB, RequestParams.p().O0(strA));
        }
    }
}
