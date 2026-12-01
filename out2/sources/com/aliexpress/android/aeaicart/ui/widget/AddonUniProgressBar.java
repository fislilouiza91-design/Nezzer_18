package com.aliexpress.android.aeaicart.ui.widget;

import aa0.c0;
import aa0.d0;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.credentials.d1;
import com.alibaba.aliexpress.aeui.countdownview.AECountDownTimerLayout;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.fragments.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.ui.OrderSearchActivity;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import com.aliexpress.service.nav.Nav;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import kotlin.text.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002 !B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015JE\u0010\u001d\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\f2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/widget/AddonUniProgressBar;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "ctx", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "style", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", InitSecurityBridge.BLANK_STRING, "isAnimating", "()Z", "Lkotlin/l;", "onAttachedToWindow", "()V", "Lcom/aliexpress/android/aeaicart/ui/widget/AddonUniProgressBar$b;", "trackData", "updateTrackData", "(Lcom/aliexpress/android/aeaicart/ui/widget/AddonUniProgressBar$b;)V", "Lcom/alibaba/fastjson/JSONObject;", AHEWrapperView.DATA, InitSecurityBridge.BLANK_STRING, "hostPageName", "needAnimation", "Lkotlin/Function0;", "onFinishCallback", "updateData", "(Lcom/alibaba/fastjson/JSONObject;Ljava/lang/String;Ljava/lang/String;ZLkv1/a;)V", "Companion", "a", "b", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AddonUniProgressBar extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String STYLE_COMPACT = "compact";

    @NotNull
    public static final String STYLE_LARGE = "large";

    @NotNull
    public final ViewGroup a;

    @NotNull
    public final EndPointProgressBar b;

    @NotNull
    public final RemoteImageView c;

    @NotNull
    public final RemoteImageView d;

    @NotNull
    public final TextView e;

    @NotNull
    public final TextView f;

    @NotNull
    public final TextView g;

    @NotNull
    public final ViewGroup h;

    @NotNull
    public final TextView i;

    @NotNull
    public final AECountDownTimerLayout j;

    @NotNull
    public final ConstraintLayout k;
    public boolean l;

    @NotNull
    public final ArrayList m;

    @NotNull
    public String n;

    @Nullable
    public String o;

    @Nullable
    public JSONObject p;

    @NotNull
    public b q;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final int r = com.aliexpress.android.aeaicart.ui.island.d.a(19);
    public static final int s = com.aliexpress.android.aeaicart.ui.island.d.a(10);
    public static final int t = 35;

    /* JADX INFO: renamed from: com.aliexpress.android.aeaicart.ui.widget.AddonUniProgressBar$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a(@Nullable JSONArray jSONArray) {
            JSONObject jSONObject;
            Object obj;
            JSONObject jSONObject2;
            Object obj2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-270973942")) {
                return (String) iSurgeon.surgeon$dispatch("-270973942", new Object[]{this, jSONArray});
            }
            if (jSONArray != null) {
                try {
                    jSONObject = jSONArray.getJSONObject(0);
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
            } else {
                jSONObject = null;
            }
            obj = Result.constructor-impl(jSONObject);
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            JSONObject jSONObject3 = (JSONObject) obj;
            if (jSONArray != null) {
                try {
                    jSONObject2 = jSONArray.getJSONObject(1);
                } catch (Throwable th2) {
                    obj2 = Result.constructor-impl(kotlin.g.a(th2));
                }
            } else {
                jSONObject2 = null;
            }
            obj2 = Result.constructor-impl(jSONObject2);
            return b(jSONObject3) + '_' + b((JSONObject) (Result.isFailure-impl(obj2) ? null : obj2));
        }

        public final String b(JSONObject jSONObject) {
            Integer integer;
            Object obj;
            Integer integer2;
            Object obj2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1079935976")) {
                return (String) iSurgeon.surgeon$dispatch("-1079935976", new Object[]{this, jSONObject});
            }
            if (jSONObject == null) {
                return InitSecurityBridge.BLANK_STRING;
            }
            JSONArray jSONArray = jSONObject.getJSONArray("stageProgress");
            JSONArray jSONArray2 = jSONObject.getJSONArray("lastStageProgress");
            if (jSONArray != null) {
                try {
                    integer = jSONArray.getInteger(0);
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
            } else {
                integer = null;
            }
            obj = Result.constructor-impl(integer);
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            Integer num = (Integer) obj;
            int iIntValue = num != null ? num.intValue() : 0;
            if (jSONArray2 != null) {
                try {
                    integer2 = jSONArray2.getInteger(0);
                } catch (Throwable th2) {
                    obj2 = Result.constructor-impl(kotlin.g.a(th2));
                }
            } else {
                integer2 = null;
            }
            obj2 = Result.constructor-impl(integer2);
            Integer num2 = (Integer) (Result.isFailure-impl(obj2) ? null : obj2);
            int iIntValue2 = num2 != null ? num2.intValue() : 0;
            StringBuilder sb = new StringBuilder();
            sb.append(iIntValue2);
            sb.append('_');
            sb.append(iIntValue);
            return sb.toString();
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        @NotNull
        public final String c;

        @Nullable
        public final LinkedHashMap d;

        public b(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable LinkedHashMap linkedHashMap) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = linkedHashMap;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-423009956") ? (String) iSurgeon.surgeon$dispatch("-423009956", new Object[]{this}) : this.b;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2109732513") ? (String) iSurgeon.surgeon$dispatch("-2109732513", new Object[]{this}) : this.a;
        }

        @Nullable
        public final Map<String, String> c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1202551448") ? (Map) iSurgeon.surgeon$dispatch("-1202551448", new Object[]{this}) : this.d;
        }

        @NotNull
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2053658599") ? (String) iSurgeon.surgeon$dispatch("2053658599", new Object[]{this}) : "Page_FusionBarCart";
        }

        @NotNull
        public final String e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-123220775") ? (String) iSurgeon.surgeon$dispatch("-123220775", new Object[]{this}) : this.c;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1640037026")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1640037026", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof b) {
                    b bVar = (b) obj;
                    bVar.getClass();
                    if (this.a.equals(bVar.a) && this.b.equals(bVar.b) && this.c.equals(bVar.c) && i.a(this.d, bVar.d)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "59404889")) {
                return ((Integer) iSurgeon.surgeon$dispatch("59404889", new Object[]{this})).intValue();
            }
            int iA = d1.a(d1.a(d1.a(300444769, 31, this.a), 31, this.b), 31, this.c);
            LinkedHashMap linkedHashMap = this.d;
            return iA + (linkedHashMap != null ? linkedHashMap.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "413216459")) {
                return (String) iSurgeon.surgeon$dispatch("413216459", new Object[]{this});
            }
            return "TrackData(pageName=Page_FusionBarCart, exposureName=" + this.a + ", clickName=" + this.b + ", spm=" + this.c + ", extrasArgs=" + this.d + ')';
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddonUniProgressBar(@NotNull Context context) {
        super(context);
        i.f(context, "ctx");
        this.m = new ArrayList();
        this.n = "compact";
        View.inflate(getContext(), 2131559467, this);
        View viewFindViewById = findViewById(2131365555);
        i.e(viewFindViewById, "findViewById(R.id.progress_bar)");
        this.b = (EndPointProgressBar) viewFindViewById;
        RemoteImageView remoteImageViewFindViewById = findViewById(2131364263);
        i.e(remoteImageViewFindViewById, "findViewById(R.id.iv_icon)");
        this.d = remoteImageViewFindViewById;
        RemoteImageView remoteImageViewFindViewById2 = findViewById(2131364296);
        i.e(remoteImageViewFindViewById2, "findViewById(R.id.iv_mid_icon)");
        this.c = remoteImageViewFindViewById2;
        ConstraintLayout constraintLayoutFindViewById = findViewById(2131365054);
        i.e(constraintLayoutFindViewById, "findViewById(R.id.mid_icon_container)");
        this.k = constraintLayoutFindViewById;
        View viewFindViewById2 = findViewById(2131368044);
        i.e(viewFindViewById2, "findViewById(R.id.tv_text)");
        this.e = (TextView) viewFindViewById2;
        AECountDownTimerLayout aECountDownTimerLayoutFindViewById = findViewById(2131362974);
        i.e(aECountDownTimerLayoutFindViewById, "findViewById(R.id.count_down)");
        this.j = aECountDownTimerLayoutFindViewById;
        View viewFindViewById3 = findViewById(2131367434);
        i.e(viewFindViewById3, "findViewById(R.id.tv_get_btn)");
        this.f = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(2131367532);
        i.e(viewFindViewById4, "findViewById(R.id.tv_large_arrow_icon)");
        this.g = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(2131362865);
        i.e(viewFindViewById5, "findViewById(R.id.compact_mode_right_layout)");
        this.h = (ViewGroup) viewFindViewById5;
        View viewFindViewById6 = findViewById(2131367203);
        i.e(viewFindViewById6, "findViewById(R.id.tv_compact_arrow_icon)");
        this.i = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(2131362947);
        i.e(viewFindViewById7, "findViewById(R.id.content_root)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById7;
        this.a = viewGroup;
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        i.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).gravity = 16;
        this.q = new b("Show_fusion_bar", "Click_fusion_bar", "a1z65.fusionbarcart", null);
    }

    public static void a(View view, AddonUniProgressBar addonUniProgressBar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-429037242")) {
            iSurgeon.surgeon$dispatch("-429037242", new Object[]{str, addonUniProgressBar, view});
        } else {
            if (str == null || w.E(str)) {
                return;
            }
            addonUniProgressBar.e(str);
        }
    }

    public static void b(View view, AddonUniProgressBar addonUniProgressBar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-332127054")) {
            iSurgeon.surgeon$dispatch("-332127054", new Object[]{addonUniProgressBar, str, view});
        } else {
            addonUniProgressBar.e(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void bindProgress$default(AddonUniProgressBar addonUniProgressBar, JSONArray jSONArray, int i, boolean z, kv1.a aVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        if ((i2 & 8) != 0) {
            aVar = null;
        }
        addonUniProgressBar.f(jSONArray, i, z, aVar);
    }

    public static void c(AddonUniProgressBar addonUniProgressBar, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "716207979")) {
            iSurgeon.surgeon$dispatch("716207979", new Object[]{addonUniProgressBar, valueAnimator});
            return;
        }
        i.f(addonUniProgressBar, "this$0");
        EndPointProgressBar endPointProgressBar = addonUniProgressBar.b;
        try {
            if (endPointProgressBar.isAttachedToWindow()) {
                Object animatedValue = valueAnimator.getAnimatedValue();
                i.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                endPointProgressBar.setProgress(((Integer) animatedValue).intValue());
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static void d(View view, AddonUniProgressBar addonUniProgressBar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1026774061")) {
            iSurgeon.surgeon$dispatch("-1026774061", new Object[]{addonUniProgressBar, str, view});
        } else {
            addonUniProgressBar.e(str);
        }
    }

    public static /* synthetic */ void renderNNProgressbar$default(AddonUniProgressBar addonUniProgressBar, JSONObject jSONObject, boolean z, kv1.a aVar, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            aVar = null;
        }
        addonUniProgressBar.k(jSONObject, aVar, z);
    }

    public static /* synthetic */ void renderProgressbar$default(AddonUniProgressBar addonUniProgressBar, JSONObject jSONObject, boolean z, kv1.a aVar, int i, Object obj) {
        if ((i & 4) != 0) {
            aVar = null;
        }
        addonUniProgressBar.m(jSONObject, aVar, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateData$default(AddonUniProgressBar addonUniProgressBar, JSONObject jSONObject, String str, String str2, boolean z, kv1.a aVar, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "compact";
        }
        String str3 = str2;
        if ((i & 16) != 0) {
            aVar = null;
        }
        addonUniProgressBar.updateData(jSONObject, str, str3, z, aVar);
    }

    public final void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1049228117")) {
            iSurgeon.surgeon$dispatch("1049228117", new Object[]{this, str});
            return;
        }
        if (str == null || w.E(str)) {
            return;
        }
        try {
            ke.i.E(this.q.d(), this.q.a(), this.q.e(), g());
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        Nav.d(getContext()).z(str);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003c A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #2 {all -> 0x0035, blocks: (B:8:0x002e, B:17:0x0045, B:18:0x004b, B:20:0x0051, B:14:0x003c), top: B:50:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0045 A[Catch: all -> 0x0035, TRY_ENTER, TryCatch #2 {all -> 0x0035, blocks: (B:8:0x002e, B:17:0x0045, B:18:0x004b, B:20:0x0051, B:14:0x003c), top: B:50:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0051 A[Catch: all -> 0x0035, LOOP:0: B:18:0x004b->B:20:0x0051, LOOP_END, TRY_LEAVE, TryCatch #2 {all -> 0x0035, blocks: (B:8:0x002e, B:17:0x0045, B:18:0x004b, B:20:0x0051, B:14:0x003c), top: B:50:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:31:0x0078  */
    /* JADX WARN: Code duplicated, block: B:32:0x007a A[Catch: all -> 0x009d, TRY_LEAVE, TryCatch #3 {all -> 0x009d, blocks: (B:6:0x0028, B:15:0x003f, B:26:0x006d, B:29:0x0074, B:32:0x007a, B:25:0x0065, B:22:0x005b), top: B:52:0x0028, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x008d A[Catch: all -> 0x0091, TryCatch #0 {all -> 0x0091, blocks: (B:40:0x0097, B:34:0x0081, B:36:0x008d, B:39:0x0094), top: B:46:0x0081 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0094 A[Catch: all -> 0x0091, TryCatch #0 {all -> 0x0091, blocks: (B:40:0x0097, B:34:0x0081, B:36:0x008d, B:39:0x0094), top: B:46:0x0081 }] */
    public final void f(final JSONArray jSONArray, final int i, final boolean z, final kv1.a<l> aVar) {
        Throwable th;
        Object obj;
        JSONObject jSONObject;
        kv1.a<l> aVar2;
        Iterator it;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1090705272")) {
            iSurgeon.surgeon$dispatch("-1090705272", new Object[]{this, jSONArray, Integer.valueOf(i), Boolean.valueOf(z), aVar});
            return;
        }
        try {
            if (jSONArray.isEmpty()) {
                if (aVar != null) {
                    aVar.invoke();
                }
                if (isAnimating()) {
                    it = this.m.iterator();
                    while (it.hasNext()) {
                        ((ValueAnimator) it.next()).cancel();
                    }
                }
                obj = Result.constructor-impl(jSONArray.getJSONObject(i));
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                jSONObject = (JSONObject) obj;
                if (jSONObject != null) {
                    aVar2 = new kv1.a<l>() { // from class: com.aliexpress.android.aeaicart.ui.widget.AddonUniProgressBar$bindProgress$1$animateEndCallback$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m124invoke();
                            return l.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m124invoke() {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-1305240059")) {
                                iSurgeon2.surgeon$dispatch("-1305240059", new Object[]{this});
                            } else {
                                this.this$0.f(jSONArray, i + 1, z, aVar);
                            }
                        }
                    };
                    if (jSONObject.containsKey("points")) {
                        k(jSONObject, aVar2, z);
                    } else {
                        m(jSONObject, aVar2, z);
                    }
                }
                Result.constructor-impl(l.a);
                return;
            }
            try {
                if (i < jSONArray.size()) {
                    if (isAnimating()) {
                        it = this.m.iterator();
                        while (it.hasNext()) {
                            ((ValueAnimator) it.next()).cancel();
                        }
                    }
                    obj = Result.constructor-impl(jSONArray.getJSONObject(i));
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    jSONObject = (JSONObject) obj;
                    if (jSONObject != null) {
                        aVar2 = new kv1.a<l>() { // from class: com.aliexpress.android.aeaicart.ui.widget.AddonUniProgressBar$bindProgress$1$animateEndCallback$1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m124invoke();
                                return l.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m124invoke() {
                                ISurgeon iSurgeon2 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon2, "-1305240059")) {
                                    iSurgeon2.surgeon$dispatch("-1305240059", new Object[]{this});
                                } else {
                                    this.this$0.f(jSONArray, i + 1, z, aVar);
                                }
                            }
                        };
                        if (jSONObject.containsKey("points")) {
                            k(jSONObject, aVar2, z);
                        } else {
                            m(jSONObject, aVar2, z);
                        }
                    }
                    Result.constructor-impl(l.a);
                    return;
                }
                if (aVar != null) {
                    aVar.invoke();
                }
                if (isAnimating()) {
                    it = this.m.iterator();
                    while (it.hasNext()) {
                        ((ValueAnimator) it.next()).cancel();
                    }
                }
                try {
                    obj = Result.constructor-impl(jSONArray.getJSONObject(i));
                } catch (Throwable th2) {
                    obj = Result.constructor-impl(kotlin.g.a(th2));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                jSONObject = (JSONObject) obj;
                if (jSONObject != null) {
                    try {
                        aVar2 = new kv1.a<l>() { // from class: com.aliexpress.android.aeaicart.ui.widget.AddonUniProgressBar$bindProgress$1$animateEndCallback$1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m124invoke();
                                return l.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m124invoke() {
                                ISurgeon iSurgeon2 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon2, "-1305240059")) {
                                    iSurgeon2.surgeon$dispatch("-1305240059", new Object[]{this});
                                } else {
                                    this.this$0.f(jSONArray, i + 1, z, aVar);
                                }
                            }
                        };
                        if (jSONObject.containsKey("points")) {
                            k(jSONObject, aVar2, z);
                        } else {
                            m(jSONObject, aVar2, z);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                Result.constructor-impl(l.a);
                return;
            } catch (Throwable th4) {
                th = th4;
            }
            th = th;
            th = th;
        } catch (Throwable th5) {
            th = th5;
        }
        Result.constructor-impl(kotlin.g.a(th));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:46:0x0092  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ab A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:10:0x0029, B:12:0x002e, B:17:0x003c, B:31:0x0069, B:34:0x0070, B:50:0x00a0, B:53:0x00a7, B:55:0x00ab, B:57:0x00b1, B:59:0x00ba, B:63:0x00d3, B:65:0x00de, B:66:0x00e3, B:49:0x0098, B:30:0x0061, B:39:0x0078, B:41:0x0082, B:43:0x008b, B:47:0x0093, B:22:0x004a, B:24:0x0054, B:28:0x005c), top: B:72:0x0029, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00b1 A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:10:0x0029, B:12:0x002e, B:17:0x003c, B:31:0x0069, B:34:0x0070, B:50:0x00a0, B:53:0x00a7, B:55:0x00ab, B:57:0x00b1, B:59:0x00ba, B:63:0x00d3, B:65:0x00de, B:66:0x00e3, B:49:0x0098, B:30:0x0061, B:39:0x0078, B:41:0x0082, B:43:0x008b, B:47:0x0093, B:22:0x004a, B:24:0x0054, B:28:0x005c), top: B:72:0x0029, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00de A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:10:0x0029, B:12:0x002e, B:17:0x003c, B:31:0x0069, B:34:0x0070, B:50:0x00a0, B:53:0x00a7, B:55:0x00ab, B:57:0x00b1, B:59:0x00ba, B:63:0x00d3, B:65:0x00de, B:66:0x00e3, B:49:0x0098, B:30:0x0061, B:39:0x0078, B:41:0x0082, B:43:0x008b, B:47:0x0093, B:22:0x004a, B:24:0x0054, B:28:0x005c), top: B:72:0x0029, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final Map<String, String> g() {
        String string;
        Object obj;
        String str;
        JSONObject jSONObject;
        JSONArray jSONArray;
        Integer integer;
        Object obj2;
        JSONObject jSONObject2;
        String str2;
        Map<String, String> mapC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-61200191")) {
            return (Map) iSurgeon.surgeon$dispatch("-61200191", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str3 = this.o;
        String str4 = InitSecurityBridge.BLANK_STRING;
        if (str3 == null) {
            str3 = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("hostPage", str3);
        try {
            JSONObject jSONObject3 = this.p;
            l lVar = null;
            JSONObject jSONObject4 = jSONObject3 != null ? jSONObject3.getJSONObject("guideProgressAtmos") : null;
            JSONArray jSONArray2 = jSONObject4 != null ? jSONObject4.getJSONArray("progressAtmosList") : null;
            if (jSONArray2 != null) {
                try {
                    JSONObject jSONObject5 = jSONArray2.getJSONObject(r.f(jSONArray2));
                    if (jSONObject5 != null) {
                        string = jSONObject5.getString("identity");
                    } else {
                        string = null;
                    }
                    obj = Result.constructor-impl(string);
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                str = (String) obj;
                if (str != null) {
                    str4 = str;
                }
                if (jSONArray2 != null) {
                    try {
                        jSONObject = jSONArray2.getJSONObject(r.f(jSONArray2));
                        if (jSONObject != null || (jSONArray = jSONObject.getJSONArray("stageProgress")) == null) {
                            integer = null;
                        } else {
                            integer = jSONArray.getInteger(0);
                        }
                        obj2 = Result.constructor-impl(integer);
                    } catch (Throwable th2) {
                        obj2 = Result.constructor-impl(kotlin.g.a(th2));
                    }
                    if (Result.isFailure-impl(obj2)) {
                        obj2 = null;
                    }
                    Integer num = (Integer) obj2;
                    int iIntValue = num != null ? num.intValue() : 0;
                    if (jSONObject4 != null) {
                        jSONObject2 = jSONObject4.getJSONObject("countDown");
                    } else {
                        jSONObject2 = null;
                    }
                    linkedHashMap.put("identity", str4);
                    linkedHashMap.put("progress", String.valueOf(iIntValue));
                    if (jSONObject2 != null) {
                        str2 = "true";
                    } else {
                        str2 = "false";
                    }
                    linkedHashMap.put("hasCountDown", str2);
                    mapC = this.q.c();
                    if (mapC != null) {
                        linkedHashMap.putAll(mapC);
                        lVar = l.a;
                    }
                    Result.constructor-impl(lVar);
                } else {
                    integer = null;
                    obj2 = Result.constructor-impl(integer);
                    if (Result.isFailure-impl(obj2)) {
                        obj2 = null;
                    }
                    Integer num2 = (Integer) obj2;
                    if (num2 != null) {
                    }
                    if (jSONObject4 != null) {
                        jSONObject2 = jSONObject4.getJSONObject("countDown");
                    } else {
                        jSONObject2 = null;
                    }
                    linkedHashMap.put("identity", str4);
                    linkedHashMap.put("progress", String.valueOf(iIntValue));
                    if (jSONObject2 != null) {
                        str2 = "true";
                    } else {
                        str2 = "false";
                    }
                    linkedHashMap.put("hasCountDown", str2);
                    mapC = this.q.c();
                    if (mapC != null) {
                        linkedHashMap.putAll(mapC);
                        lVar = l.a;
                    }
                    Result.constructor-impl(lVar);
                }
            } else {
                string = null;
                obj = Result.constructor-impl(string);
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                str = (String) obj;
                if (str != null) {
                    str4 = str;
                }
                if (jSONArray2 != null) {
                    jSONObject = jSONArray2.getJSONObject(r.f(jSONArray2));
                    if (jSONObject != null) {
                        integer = null;
                    } else {
                        integer = null;
                    }
                    obj2 = Result.constructor-impl(integer);
                    if (Result.isFailure-impl(obj2)) {
                        obj2 = null;
                    }
                    Integer num3 = (Integer) obj2;
                    if (num3 != null) {
                    }
                    if (jSONObject4 != null) {
                        jSONObject2 = jSONObject4.getJSONObject("countDown");
                    } else {
                        jSONObject2 = null;
                    }
                    linkedHashMap.put("identity", str4);
                    linkedHashMap.put("progress", String.valueOf(iIntValue));
                    if (jSONObject2 != null) {
                        str2 = "true";
                    } else {
                        str2 = "false";
                    }
                    linkedHashMap.put("hasCountDown", str2);
                    mapC = this.q.c();
                    if (mapC != null) {
                        linkedHashMap.putAll(mapC);
                        lVar = l.a;
                    }
                    Result.constructor-impl(lVar);
                } else {
                    integer = null;
                    obj2 = Result.constructor-impl(integer);
                    if (Result.isFailure-impl(obj2)) {
                        obj2 = null;
                    }
                    Integer num4 = (Integer) obj2;
                    if (num4 != null) {
                    }
                    if (jSONObject4 != null) {
                        jSONObject2 = jSONObject4.getJSONObject("countDown");
                    } else {
                        jSONObject2 = null;
                    }
                    linkedHashMap.put("identity", str4);
                    linkedHashMap.put("progress", String.valueOf(iIntValue));
                    if (jSONObject2 != null) {
                        str2 = "true";
                    } else {
                        str2 = "false";
                    }
                    linkedHashMap.put("hasCountDown", str2);
                    mapC = this.q.c();
                    if (mapC != null) {
                        linkedHashMap.putAll(mapC);
                        lVar = l.a;
                    }
                    Result.constructor-impl(lVar);
                }
            }
        } catch (Throwable th3) {
            Result.constructor-impl(kotlin.g.a(th3));
        }
        return linkedHashMap;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1038884916") ? ((Boolean) iSurgeon.surgeon$dispatch("1038884916", new Object[]{this})).booleanValue() : i.a(this.n, "large");
    }

    public final boolean i(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-253671864")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-253671864", new Object[]{this, str})).booleanValue();
        }
        return str.equals("homePage") || str.equals(OrderSearchActivity.CLICK_CONTROL_SPM) || str.equals("myAE") || str.equals("cartGroup") || str.equals("aheCartGroup");
    }

    public final boolean isAnimating() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1773148648") ? ((Boolean) iSurgeon.surgeon$dispatch("1773148648", new Object[]{this})).booleanValue() : true ^ this.m.isEmpty();
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1162532108")) {
            iSurgeon.surgeon$dispatch("1162532108", new Object[]{this});
            return;
        }
        try {
            ke.i.e(this.q.d(), this.q.b(), this.q.e(), g());
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void k(JSONObject jSONObject, final kv1.a aVar, boolean z) {
        Object obj;
        Object obj2;
        ArrayList<Integer> arrayList;
        EndPointProgressBar endPointProgressBar = this.b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2104031475")) {
            iSurgeon.surgeon$dispatch("2104031475", new Object[]{this, jSONObject, Boolean.valueOf(z), aVar});
            return;
        }
        ConstraintLayout constraintLayout = this.k;
        constraintLayout.setVisibility(0);
        constraintLayout.removeAllViews();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("lastStageProgress");
            obj = Result.constructor-impl(jSONArray != null ? jSONArray.getInteger(0) : null);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        int iIntValue = num != null ? num.intValue() : 0;
        try {
            JSONArray jSONArray2 = jSONObject.getJSONArray("stageProgress");
            obj2 = Result.constructor-impl(jSONArray2 != null ? jSONArray2.getInteger(0) : null);
        } catch (Throwable th2) {
            obj2 = Result.constructor-impl(kotlin.g.a(th2));
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        Integer num2 = (Integer) obj2;
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        try {
            JSONArray jSONArray3 = jSONObject.getJSONArray("points");
            if (jSONArray3 != null) {
                arrayList = new ArrayList(s.m(jSONArray3));
                for (Object obj3 : jSONArray3) {
                    arrayList.add(obj3 instanceof String ? Integer.valueOf(Integer.parseInt((String) obj3)) : (Integer) obj3);
                }
            } else {
                arrayList = null;
            }
            String string = jSONObject.getString(AEDetailRichTextBannerItem.TYPE_ICON);
            String string2 = jSONObject.getString("midIcon");
            RemoteImageView remoteImageView = this.c;
            RemoteImageView remoteImageView2 = this.d;
            if (arrayList == null || arrayList.isEmpty()) {
                l(remoteImageView2, string);
                remoteImageView.setVisibility(8);
            } else {
                remoteImageView2.setVisibility(8);
                remoteImageView.setVisibility(8);
                for (Integer num3 : arrayList) {
                    if (num3 != null && num3.intValue() >= 0 && num3.intValue() <= 100) {
                        RemoteImageView remoteImageView3 = new RemoteImageView(getContext());
                        int i = h() ? r : s;
                        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(i, i);
                        layoutParams.h = 0;
                        layoutParams.k = 0;
                        layoutParams.q = 0;
                        layoutParams.s = 0;
                        layoutParams.z = num3.intValue() / 100.0f;
                        l lVar = l.a;
                        constraintLayout.addView(remoteImageView3, layoutParams);
                        remoteImageView3.load(iIntValue2 >= num3.intValue() ? string2 : string);
                    }
                }
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("progressStyle");
            endPointProgressBar.setVisibility(0);
            String string3 = jSONObject2 != null ? jSONObject2.getString("startColor") : null;
            if (string3 == null) {
                string3 = "#FFDE52";
            }
            String string4 = jSONObject2 != null ? jSONObject2.getString("endColor") : null;
            if (string4 == null) {
                string4 = "#FFAA2B";
            }
            String string5 = jSONObject2 != null ? jSONObject2.getString("backgroundColor") : null;
            if (string5 == null) {
                string5 = "#F0EEE9";
            }
            endPointProgressBar.setProgressStyle(string3, string4, string5);
            Result.constructor-impl(l.a);
        } catch (Throwable th3) {
            Result.constructor-impl(kotlin.g.a(th3));
        }
        if (z) {
            n(iIntValue, iIntValue2, new kv1.a<l>() { // from class: com.aliexpress.android.aeaicart.ui.widget.AddonUniProgressBar$renderNNProgressbar$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m125invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m125invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-588399328")) {
                        iSurgeon2.surgeon$dispatch("-588399328", new Object[]{this});
                        return;
                    }
                    kv1.a<l> aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.invoke();
                    }
                }
            });
            return;
        }
        endPointProgressBar.setProgress(iIntValue2);
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void l(RemoteImageView remoteImageView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1865174438")) {
            iSurgeon.surgeon$dispatch("1865174438", new Object[]{this, remoteImageView, str});
            return;
        }
        if (str == null || w.E(str)) {
            remoteImageView.setVisibility(i.a(this.o, "cartGroup") ? 8 : 4);
            return;
        }
        remoteImageView.setVisibility(0);
        int i = h() ? r : s;
        ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i;
            layoutParams.height = i;
        }
        remoteImageView.load(str);
    }

    public final void m(JSONObject jSONObject, final kv1.a aVar, boolean z) {
        Integer integer;
        Object obj;
        int iIntValue;
        Integer integer2;
        Object obj2;
        int iIntValue2;
        Integer integer3;
        Object obj3;
        Integer integer4;
        Object obj4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1816183155")) {
            iSurgeon.surgeon$dispatch("1816183155", new Object[]{this, jSONObject, Boolean.valueOf(z), aVar});
            return;
        }
        String string = jSONObject.getString(AEDetailRichTextBannerItem.TYPE_ICON);
        String string2 = jSONObject.getString("midIcon");
        this.k.setVisibility(8);
        l(this.d, string);
        l(this.c, string2);
        JSONArray jSONArray = jSONObject.getJSONArray("stageProgress");
        JSONArray jSONArray2 = jSONObject.getJSONArray("lastStageProgress");
        boolean z2 = string2 != null && (w.E(string2) ^ true);
        int i = t;
        if (z2) {
            if (jSONArray != null) {
                try {
                    integer4 = jSONArray.getInteger(0);
                } catch (Throwable th) {
                    obj4 = Result.constructor-impl(kotlin.g.a(th));
                }
            } else {
                integer4 = null;
            }
            obj4 = Result.constructor-impl(integer4);
            if (Result.isFailure-impl(obj4)) {
                obj4 = null;
            }
            Integer num = (Integer) obj4;
            iIntValue = mv1.a.a((((num != null ? num.intValue() : 0) / 100.0f) * i) + 65);
        } else {
            if (jSONArray != null) {
                try {
                    integer = jSONArray.getInteger(0);
                } catch (Throwable th2) {
                    obj = Result.constructor-impl(kotlin.g.a(th2));
                }
            } else {
                integer = null;
            }
            obj = Result.constructor-impl(integer);
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            Integer num2 = (Integer) obj;
            iIntValue = num2 != null ? num2.intValue() : 0;
        }
        if (z2) {
            if (jSONArray2 != null) {
                try {
                    integer3 = jSONArray2.getInteger(0);
                } catch (Throwable th3) {
                    obj3 = Result.constructor-impl(kotlin.g.a(th3));
                }
            } else {
                integer3 = null;
            }
            obj3 = Result.constructor-impl(integer3);
            if (Result.isFailure-impl(obj3)) {
                obj3 = null;
            }
            Integer num3 = (Integer) obj3;
            iIntValue2 = mv1.a.a((((num3 != null ? num3.intValue() : 0) / 100.0f) * i) + 65);
        } else {
            if (jSONArray2 != null) {
                try {
                    integer2 = jSONArray2.getInteger(0);
                } catch (Throwable th4) {
                    obj2 = Result.constructor-impl(kotlin.g.a(th4));
                }
            } else {
                integer2 = null;
            }
            obj2 = Result.constructor-impl(integer2);
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            Integer num4 = (Integer) obj2;
            iIntValue2 = num4 != null ? num4.intValue() : 0;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("progressStyle");
        EndPointProgressBar endPointProgressBar = this.b;
        endPointProgressBar.setVisibility(0);
        String string3 = jSONObject2 != null ? jSONObject2.getString("startColor") : null;
        if (string3 == null) {
            string3 = "#FFDE52";
        }
        String string4 = jSONObject2 != null ? jSONObject2.getString("endColor") : null;
        if (string4 == null) {
            string4 = "#FFAA2B";
        }
        String string5 = jSONObject2 != null ? jSONObject2.getString("backgroundColor") : null;
        if (string5 == null) {
            string5 = "#F0EEE9";
        }
        endPointProgressBar.setProgressStyle(string3, string4, string5);
        if (z) {
            n(iIntValue2, iIntValue, new kv1.a<l>() { // from class: com.aliexpress.android.aeaicart.ui.widget.AddonUniProgressBar$renderProgressbar$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m126invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m126invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1434925057")) {
                        iSurgeon2.surgeon$dispatch("1434925057", new Object[]{this});
                        return;
                    }
                    kv1.a<l> aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.invoke();
                    }
                }
            });
            return;
        }
        endPointProgressBar.setProgress(iIntValue);
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void n(int i, int i2, kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1114826756")) {
            iSurgeon.surgeon$dispatch("1114826756", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), 2200L, Boolean.FALSE, aVar});
            return;
        }
        if (this.l || i2 == this.b.getProgress()) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        i.e(valueAnimatorOfInt, "ofInt(preProgress, progress)");
        valueAnimatorOfInt.setDuration(2200L);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.aliexpress.android.aeaicart.ui.widget.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AddonUniProgressBar.c(this.a, valueAnimator);
            }
        });
        valueAnimatorOfInt.addListener(new d(this, aVar, i2));
        valueAnimatorOfInt.start();
        this.m.add(valueAnimatorOfInt);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1490228476")) {
            iSurgeon.surgeon$dispatch("-1490228476", new Object[]{this});
        } else {
            super.onAttachedToWindow();
            j();
        }
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0164  */
    public final void updateData(@Nullable JSONObject data, @NotNull String hostPageName, @Nullable String style, boolean needAnimation, @Nullable kv1.a<l> onFinishCallback) {
        int i;
        char c;
        char c2;
        String string;
        Object obj;
        String string2;
        String string3;
        Long l;
        String string4;
        String string5;
        long jLongValue;
        Long l2;
        String string6;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1433564330")) {
            iSurgeon.surgeon$dispatch("-1433564330", new Object[]{this, data, hostPageName, style, Boolean.valueOf(needAnimation), onFinishCallback});
            return;
        }
        i.f(hostPageName, "hostPageName");
        this.p = data;
        JSONObject jSONObject2 = data != null ? data.getJSONObject("guideProgressAtmos") : null;
        JSONObject jSONObject3 = (data == null || (jSONObject = data.getJSONObject("actionEnrich")) == null) ? null : jSONObject.getJSONObject("redirect");
        if (jSONObject2 == null) {
            Objects.toString(data != null ? data.keySet() : null);
            setVisibility(8);
            return;
        }
        this.n = style == null ? "compact" : style;
        this.o = hostPageName;
        String string7 = jSONObject2.getString(AEDetailRichTextBannerItem.TYPE_TEXT);
        if (string7 != null) {
            x.c0(30, string7);
        }
        JSONArray jSONArray = jSONObject2.getJSONArray("progressAtmosList");
        if (jSONArray != null) {
            jSONArray.size();
        }
        if (jSONObject3 == null || (string6 = jSONObject3.getString(hostPageName)) == null) {
            i = 5;
        } else {
            i = 5;
            x.c0(50, string6);
        }
        boolean zH = h();
        ViewGroup viewGroup = this.a;
        if (zH) {
            viewGroup.getLayoutParams().height = -2;
            getLayoutParams().height = -2;
        } else {
            getLayoutParams().height = -1;
            viewGroup.getLayoutParams().height = -1;
        }
        boolean zH2 = h();
        EndPointProgressBar endPointProgressBar = this.b;
        if (zH2) {
            setPadding(0, com.aliexpress.android.aeaicart.ui.island.d.a(8), 0, com.aliexpress.android.aeaicart.ui.island.d.a(2));
            ViewGroup.LayoutParams layoutParams = endPointProgressBar.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = com.aliexpress.android.aeaicart.ui.island.d.a(i);
            }
        } else {
            setPadding(0, i(hostPageName) ? com.aliexpress.service.utils.a.a(getContext(), 3.2f) : com.aliexpress.android.aeaicart.ui.island.d.a(i), 0, i(hostPageName) ? com.aliexpress.android.aeaicart.ui.island.d.a(0) : com.aliexpress.android.aeaicart.ui.island.d.a(i));
            ViewGroup.LayoutParams layoutParams2 = endPointProgressBar.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = com.aliexpress.android.aeaicart.ui.island.d.a(3);
            }
        }
        if (hostPageName.equals("aheCartGroup")) {
            View viewFindViewById = findViewById(2131362947);
            ViewGroup.LayoutParams layoutParams3 = viewFindViewById != null ? viewFindViewById.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            if (marginLayoutParams != null) {
                ViewGroup.LayoutParams layoutParams4 = getLayoutParams();
                c = 2;
                if (!(layoutParams4 instanceof ViewGroup.MarginLayoutParams)) {
                    layoutParams4 = null;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4;
                int i2 = marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0;
                ViewGroup.LayoutParams layoutParams5 = getLayoutParams();
                c2 = 1;
                if (!(layoutParams5 instanceof ViewGroup.MarginLayoutParams)) {
                    layoutParams5 = null;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams5;
                marginLayoutParams.setMargins(0, i2, 0, marginLayoutParams3 != null ? marginLayoutParams3.bottomMargin : 0);
            } else {
                c = 2;
                c2 = 1;
            }
        } else {
            c = 2;
            c2 = 1;
        }
        setVisibility(0);
        String string8 = jSONObject2.getString(AEDetailRichTextBannerItem.TYPE_TEXT);
        TextView textView = this.e;
        if (string8 == null || string8.length() == 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(com.aliexpress.htmlspannable.a.a(textView, string8));
            textView.setMaxLines(hostPageName.equals("addon") ? Integer.MAX_VALUE : 1);
        }
        String string9 = jSONObject2.getString("bgColor");
        Integer numValueOf = string9 != null ? Integer.valueOf(wu.g.a(-1, string9)) : null;
        if (numValueOf != null) {
            setBackgroundColor(numValueOf.intValue());
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2118509894")) {
            Object[] objArr = new Object[3];
            objArr[0] = this;
            objArr[c2] = jSONObject2;
            objArr[c] = jSONObject3;
            iSurgeon2.surgeon$dispatch("-2118509894", objArr);
            l = null;
        } else {
            JSONObject jSONObject4 = jSONObject2.getJSONObject("action");
            String string10 = jSONObject3 != null ? jSONObject3.getString(this.o) : null;
            String string11 = jSONObject4 != null ? jSONObject4.getString(AEDetailRichTextBannerItem.TYPE_TEXT) : null;
            JSONObject jSONObject5 = jSONObject2.getJSONObject("countDown");
            boolean zH3 = h();
            ViewGroup viewGroup2 = this.h;
            TextView textView2 = this.f;
            TextView textView3 = this.g;
            if (zH3) {
                int iA = (jSONObject4 == null || (string5 = jSONObject4.getString("largeTextColor")) == null) ? AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR : wu.g.a(AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR, string5);
                viewGroup2.setVisibility(8);
                if (string10 == null || w.E(string10)) {
                    textView3.setVisibility(8);
                } else {
                    textView3.setVisibility(0);
                    if (jSONObject5 == null) {
                        if (com.aliexpress.service.utils.a.p(getContext())) {
                            if (string11 == null || w.E(string11)) {
                                string4 = getContext().getString(2131888416);
                            } else {
                                StringBuilder sbA = m0.b.a(string11);
                                sbA.append(getContext().getString(2131888416));
                                string4 = sbA.toString();
                            }
                        } else if (string11 == null || w.E(string11)) {
                            string4 = getContext().getString(2131888420);
                        } else {
                            StringBuilder sbA2 = m0.b.a(string11);
                            sbA2.append(getContext().getString(2131888420));
                            string4 = sbA2.toString();
                        }
                        textView3.setText(string4);
                    }
                    textView3.setTextColor(iA);
                }
            } else {
                textView3.setVisibility(8);
                if (string10 == null || w.E(string10)) {
                    viewGroup2.setVisibility(8);
                } else {
                    viewGroup2.setVisibility(0);
                }
                int iA2 = (jSONObject4 == null || (string3 = jSONObject4.getString("arrowColor")) == null) ? AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR : wu.g.a(AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR, string3);
                TextView textView4 = this.i;
                if ((string11 == null || w.E(string11)) && string10 != null && (!w.E(string10))) {
                    if (com.aliexpress.service.utils.a.p(getContext())) {
                        textView4.setText(2131888415);
                    } else {
                        textView4.setText(2131888419);
                    }
                    textView4.setTextColor(iA2);
                    textView4.setVisibility(0);
                } else {
                    textView4.setVisibility(8);
                }
                if (jSONObject4 != null) {
                    try {
                        string = jSONObject4.getString("textBgColor");
                    } catch (Throwable th) {
                        obj = Result.constructor-impl(kotlin.g.a(th));
                    }
                } else {
                    string = null;
                }
                obj = Result.constructor-impl(Integer.valueOf(Color.parseColor(string)));
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                Integer num = (Integer) obj;
                if (num != null) {
                    textView2.setBackgroundColor(num.intValue());
                }
                textView2.setTextColor((jSONObject4 == null || (string2 = jSONObject4.getString("textColor")) == null) ? -1 : wu.g.a(-1, string2));
                textView2.setText(string11 != null ? com.aliexpress.htmlspannable.a.a(textView, string11) : null);
                textView2.setVisibility((string11 == null || w.E(string11)) ? 8 : 0);
            }
            if (string11 == null || w.E(string11) || string10 == null || w.E(string10)) {
                l = null;
                textView2.setOnClickListener(null);
                textView3.setOnClickListener(null);
            } else {
                textView2.setOnClickListener(new j(this, string10, 2));
                textView3.setOnClickListener(new c0(this, string10, 3));
                l = null;
            }
            setOnClickListener(new d0(string10, this));
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1286399825")) {
            iSurgeon3.surgeon$dispatch("1286399825", new Object[]{this, jSONObject2});
        } else {
            JSONObject jSONObject6 = jSONObject2.getJSONObject("countDown");
            if (jSONObject6 == null || (l2 = jSONObject6.getLong("endTime")) == null) {
                Long l3 = jSONObject6 != null ? jSONObject6.getLong("endTimeStamp") : l;
                jLongValue = l3 != null ? l3.longValue() : 0L;
            } else {
                jLongValue = l2.longValue();
            }
            AECountDownTimerLayout aECountDownTimerLayout = this.j;
            if (jSONObject6 == null || jLongValue <= 0) {
                aECountDownTimerLayout.setVisibility(8);
            } else {
                String string12 = jSONObject6.getString("timeColor");
                int iA3 = string12 != null ? wu.g.a(AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR, string12) : AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
                String string13 = jSONObject6.getString("boxColor");
                int iA4 = string13 != null ? wu.g.a(-1, string13) : -1;
                aECountDownTimerLayout.setVisibility(0);
                aECountDownTimerLayout.setTimeStamp(jLongValue);
                aECountDownTimerLayout.setStyle(AECountDownTimerLayout.AECountDownTimerStyleEnum.AE_COUNT_DOWN_TIMER_STYLE_FORCED_COUNTDOWN);
                aECountDownTimerLayout.setPlainMode(false);
                v7.a.a aVar = v7.a.c;
                Context context = aECountDownTimerLayout.getContext();
                i.e(context, "countDownView.context");
                aVar.getClass();
                Typeface typefaceB = v7.a.a.b(1, context);
                if (typefaceB == null) {
                    typefaceB = Typeface.defaultFromStyle(0);
                }
                aECountDownTimerLayout.setCountDownTextStyle(typefaceB, 10, iA3, iA4, false);
                aECountDownTimerLayout.setCountDownColonColor(iA4);
                aECountDownTimerLayout.show();
            }
        }
        boolean booleanValue = jSONObject2.getBooleanValue("hiddenProgress");
        JSONArray jSONArray2 = jSONObject2.getJSONArray("progressAtmosList");
        if (jSONArray2 != null && !jSONArray2.isEmpty() && !booleanValue) {
            f(jSONArray2, 0, needAnimation, onFinishCallback);
            return;
        }
        endPointProgressBar.setVisibility(4);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
    }

    public final void updateTrackData(@NotNull b trackData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "460206706")) {
            iSurgeon.surgeon$dispatch("460206706", new Object[]{this, trackData});
            return;
        }
        i.f(trackData, "trackData");
        b bVar = this.q;
        this.q = trackData;
        if (i.a(bVar.b(), this.q.b())) {
            return;
        }
        j();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddonUniProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "ctx");
        this.m = new ArrayList();
        this.n = "compact";
        View.inflate(getContext(), 2131559467, this);
        View viewFindViewById = findViewById(2131365555);
        i.e(viewFindViewById, "findViewById(R.id.progress_bar)");
        this.b = (EndPointProgressBar) viewFindViewById;
        RemoteImageView remoteImageViewFindViewById = findViewById(2131364263);
        i.e(remoteImageViewFindViewById, "findViewById(R.id.iv_icon)");
        this.d = remoteImageViewFindViewById;
        RemoteImageView remoteImageViewFindViewById2 = findViewById(2131364296);
        i.e(remoteImageViewFindViewById2, "findViewById(R.id.iv_mid_icon)");
        this.c = remoteImageViewFindViewById2;
        ConstraintLayout constraintLayoutFindViewById = findViewById(2131365054);
        i.e(constraintLayoutFindViewById, "findViewById(R.id.mid_icon_container)");
        this.k = constraintLayoutFindViewById;
        View viewFindViewById2 = findViewById(2131368044);
        i.e(viewFindViewById2, "findViewById(R.id.tv_text)");
        this.e = (TextView) viewFindViewById2;
        AECountDownTimerLayout aECountDownTimerLayoutFindViewById = findViewById(2131362974);
        i.e(aECountDownTimerLayoutFindViewById, "findViewById(R.id.count_down)");
        this.j = aECountDownTimerLayoutFindViewById;
        View viewFindViewById3 = findViewById(2131367434);
        i.e(viewFindViewById3, "findViewById(R.id.tv_get_btn)");
        this.f = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(2131367532);
        i.e(viewFindViewById4, "findViewById(R.id.tv_large_arrow_icon)");
        this.g = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(2131362865);
        i.e(viewFindViewById5, "findViewById(R.id.compact_mode_right_layout)");
        this.h = (ViewGroup) viewFindViewById5;
        View viewFindViewById6 = findViewById(2131367203);
        i.e(viewFindViewById6, "findViewById(R.id.tv_compact_arrow_icon)");
        this.i = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(2131362947);
        i.e(viewFindViewById7, "findViewById(R.id.content_root)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById7;
        this.a = viewGroup;
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        i.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).gravity = 16;
        this.q = new b("Show_fusion_bar", "Click_fusion_bar", "a1z65.fusionbarcart", null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddonUniProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "ctx");
        this.m = new ArrayList();
        this.n = "compact";
        View.inflate(getContext(), 2131559467, this);
        View viewFindViewById = findViewById(2131365555);
        i.e(viewFindViewById, "findViewById(R.id.progress_bar)");
        this.b = (EndPointProgressBar) viewFindViewById;
        RemoteImageView remoteImageViewFindViewById = findViewById(2131364263);
        i.e(remoteImageViewFindViewById, "findViewById(R.id.iv_icon)");
        this.d = remoteImageViewFindViewById;
        RemoteImageView remoteImageViewFindViewById2 = findViewById(2131364296);
        i.e(remoteImageViewFindViewById2, "findViewById(R.id.iv_mid_icon)");
        this.c = remoteImageViewFindViewById2;
        ConstraintLayout constraintLayoutFindViewById = findViewById(2131365054);
        i.e(constraintLayoutFindViewById, "findViewById(R.id.mid_icon_container)");
        this.k = constraintLayoutFindViewById;
        View viewFindViewById2 = findViewById(2131368044);
        i.e(viewFindViewById2, "findViewById(R.id.tv_text)");
        this.e = (TextView) viewFindViewById2;
        AECountDownTimerLayout aECountDownTimerLayoutFindViewById = findViewById(2131362974);
        i.e(aECountDownTimerLayoutFindViewById, "findViewById(R.id.count_down)");
        this.j = aECountDownTimerLayoutFindViewById;
        View viewFindViewById3 = findViewById(2131367434);
        i.e(viewFindViewById3, "findViewById(R.id.tv_get_btn)");
        this.f = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(2131367532);
        i.e(viewFindViewById4, "findViewById(R.id.tv_large_arrow_icon)");
        this.g = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(2131362865);
        i.e(viewFindViewById5, "findViewById(R.id.compact_mode_right_layout)");
        this.h = (ViewGroup) viewFindViewById5;
        View viewFindViewById6 = findViewById(2131367203);
        i.e(viewFindViewById6, "findViewById(R.id.tv_compact_arrow_icon)");
        this.i = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(2131362947);
        i.e(viewFindViewById7, "findViewById(R.id.content_root)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById7;
        this.a = viewGroup;
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        i.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).gravity = 16;
        this.q = new b("Show_fusion_bar", "Click_fusion_bar", "a1z65.fusionbarcart", null);
    }
}
