package com.aliexpress.android.aeaicart.ui.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.s;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0015\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\n2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/widget/AddonNodeProgressBar;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", InitSecurityBridge.BLANK_STRING, "isAnimating", "()Z", "Lcom/alibaba/fastjson/JSONArray;", "progressAtmosList", InitSecurityBridge.BLANK_STRING, "style", "needAnimation", "Lkotlin/Function0;", "Lkotlin/l;", "onFinishCallback", "updateData", "(Lcom/alibaba/fastjson/JSONArray;Ljava/lang/String;ZLkv1/a;)V", "Companion", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AddonNodeProgressBar extends ConstraintLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String STYLE_COMPACT = "compact";

    @NotNull
    public static final String STYLE_LARGE = "large";

    @NotNull
    public final EndPointProgressBar m;

    @NotNull
    public final RemoteImageView n;

    @NotNull
    public final RemoteImageView o;

    @NotNull
    public final ConstraintLayout p;
    public boolean q;

    @NotNull
    public final ArrayList r;

    @NotNull
    public String s;
    public static final int t = com.aliexpress.android.aeaicart.ui.island.d.a(19);
    public static final int u = com.aliexpress.android.aeaicart.ui.island.d.a(11);

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AddonNodeProgressBar(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void bindProgress$default(AddonNodeProgressBar addonNodeProgressBar, JSONArray jSONArray, int i, boolean z, kv1.a aVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        if ((i2 & 8) != 0) {
            aVar = null;
        }
        addonNodeProgressBar.d(jSONArray, i, z, aVar);
    }

    public static void c(AddonNodeProgressBar addonNodeProgressBar, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1120909485")) {
            iSurgeon.surgeon$dispatch("-1120909485", new Object[]{addonNodeProgressBar, valueAnimator});
            return;
        }
        i.f(addonNodeProgressBar, "this$0");
        EndPointProgressBar endPointProgressBar = addonNodeProgressBar.m;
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

    public static /* synthetic */ void renderNNProgressbar$default(AddonNodeProgressBar addonNodeProgressBar, JSONObject jSONObject, boolean z, kv1.a aVar, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            aVar = null;
        }
        addonNodeProgressBar.f(jSONObject, aVar, z);
    }

    public static /* synthetic */ void renderProgressbar$default(AddonNodeProgressBar addonNodeProgressBar, JSONObject jSONObject, boolean z, kv1.a aVar, int i, Object obj) {
        if ((i & 4) != 0) {
            aVar = null;
        }
        addonNodeProgressBar.h(jSONObject, aVar, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateData$default(AddonNodeProgressBar addonNodeProgressBar, JSONArray jSONArray, String str, boolean z, kv1.a aVar, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "compact";
        }
        if ((i & 8) != 0) {
            aVar = null;
        }
        addonNodeProgressBar.updateData(jSONArray, str, z, aVar);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003c A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #2 {all -> 0x0035, blocks: (B:8:0x002e, B:17:0x0045, B:18:0x004b, B:20:0x0051, B:14:0x003c), top: B:50:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0045 A[Catch: all -> 0x0035, TRY_ENTER, TryCatch #2 {all -> 0x0035, blocks: (B:8:0x002e, B:17:0x0045, B:18:0x004b, B:20:0x0051, B:14:0x003c), top: B:50:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0051 A[Catch: all -> 0x0035, LOOP:0: B:18:0x004b->B:20:0x0051, LOOP_END, TRY_LEAVE, TryCatch #2 {all -> 0x0035, blocks: (B:8:0x002e, B:17:0x0045, B:18:0x004b, B:20:0x0051, B:14:0x003c), top: B:50:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:31:0x0078  */
    /* JADX WARN: Code duplicated, block: B:32:0x007a A[Catch: all -> 0x009d, TRY_LEAVE, TryCatch #3 {all -> 0x009d, blocks: (B:6:0x0028, B:15:0x003f, B:26:0x006d, B:29:0x0074, B:32:0x007a, B:25:0x0065, B:22:0x005b), top: B:52:0x0028, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x008d A[Catch: all -> 0x0091, TryCatch #0 {all -> 0x0091, blocks: (B:40:0x0097, B:34:0x0081, B:36:0x008d, B:39:0x0094), top: B:46:0x0081 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0094 A[Catch: all -> 0x0091, TryCatch #0 {all -> 0x0091, blocks: (B:40:0x0097, B:34:0x0081, B:36:0x008d, B:39:0x0094), top: B:46:0x0081 }] */
    public final void d(final JSONArray jSONArray, final int i, final boolean z, final kv1.a<l> aVar) {
        Throwable th;
        Object obj;
        JSONObject jSONObject;
        kv1.a<l> aVar2;
        Iterator it;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1612508398")) {
            iSurgeon.surgeon$dispatch("-1612508398", new Object[]{this, jSONArray, Integer.valueOf(i), Boolean.valueOf(z), aVar});
            return;
        }
        try {
            if (jSONArray.isEmpty()) {
                if (aVar != null) {
                    aVar.invoke();
                }
                if (isAnimating()) {
                    it = this.r.iterator();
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
                    aVar2 = new kv1.a<l>() { // from class: com.aliexpress.android.aeaicart.ui.widget.AddonNodeProgressBar$bindProgress$1$animateEndCallback$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m121invoke();
                            return l.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m121invoke() {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "2064188815")) {
                                iSurgeon2.surgeon$dispatch("2064188815", new Object[]{this});
                            } else {
                                this.$this_runCatching.d(jSONArray, i + 1, z, aVar);
                            }
                        }
                    };
                    if (jSONObject.containsKey("points")) {
                        f(jSONObject, aVar2, z);
                    } else {
                        h(jSONObject, aVar2, z);
                    }
                }
                Result.constructor-impl(l.a);
                return;
            }
            try {
                if (i < jSONArray.size()) {
                    if (isAnimating()) {
                        it = this.r.iterator();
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
                        aVar2 = new kv1.a<l>() { // from class: com.aliexpress.android.aeaicart.ui.widget.AddonNodeProgressBar$bindProgress$1$animateEndCallback$1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m121invoke();
                                return l.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m121invoke() {
                                ISurgeon iSurgeon2 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon2, "2064188815")) {
                                    iSurgeon2.surgeon$dispatch("2064188815", new Object[]{this});
                                } else {
                                    this.$this_runCatching.d(jSONArray, i + 1, z, aVar);
                                }
                            }
                        };
                        if (jSONObject.containsKey("points")) {
                            f(jSONObject, aVar2, z);
                        } else {
                            h(jSONObject, aVar2, z);
                        }
                    }
                    Result.constructor-impl(l.a);
                    return;
                }
                if (aVar != null) {
                    aVar.invoke();
                }
                if (isAnimating()) {
                    it = this.r.iterator();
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
                        aVar2 = new kv1.a<l>() { // from class: com.aliexpress.android.aeaicart.ui.widget.AddonNodeProgressBar$bindProgress$1$animateEndCallback$1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m121invoke();
                                return l.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m121invoke() {
                                ISurgeon iSurgeon2 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon2, "2064188815")) {
                                    iSurgeon2.surgeon$dispatch("2064188815", new Object[]{this});
                                } else {
                                    this.$this_runCatching.d(jSONArray, i + 1, z, aVar);
                                }
                            }
                        };
                        if (jSONObject.containsKey("points")) {
                            f(jSONObject, aVar2, z);
                        } else {
                            h(jSONObject, aVar2, z);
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

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2001310614") ? ((Boolean) iSurgeon.surgeon$dispatch("-2001310614", new Object[]{this})).booleanValue() : i.a(this.s, "large");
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
    public final void f(JSONObject jSONObject, final kv1.a aVar, boolean z) {
        Object obj;
        Object obj2;
        ArrayList<Integer> arrayList;
        EndPointProgressBar endPointProgressBar = this.m;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1823867095")) {
            iSurgeon.surgeon$dispatch("-1823867095", new Object[]{this, jSONObject, Boolean.valueOf(z), aVar});
            return;
        }
        ConstraintLayout constraintLayout = this.p;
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
            RemoteImageView remoteImageView = this.n;
            RemoteImageView remoteImageView2 = this.o;
            if (arrayList == null || arrayList.isEmpty()) {
                g(remoteImageView2, string);
                remoteImageView.setVisibility(8);
            } else {
                remoteImageView2.setVisibility(8);
                remoteImageView.setVisibility(8);
                for (Integer num3 : arrayList) {
                    if (num3 != null && num3.intValue() >= 0 && num3.intValue() <= 100) {
                        RemoteImageView remoteImageView3 = new RemoteImageView(getContext());
                        int i = e() ? t : u;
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
            i(iIntValue, iIntValue2, new kv1.a<l>() { // from class: com.aliexpress.android.aeaicart.ui.widget.AddonNodeProgressBar$renderNNProgressbar$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m122invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m122invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1200012842")) {
                        iSurgeon2.surgeon$dispatch("1200012842", new Object[]{this});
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

    public final void g(RemoteImageView remoteImageView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1715557212")) {
            iSurgeon.surgeon$dispatch("1715557212", new Object[]{this, remoteImageView, str});
        } else if (str == null || w.E(str)) {
            remoteImageView.setVisibility(4);
        } else {
            remoteImageView.setVisibility(0);
            remoteImageView.load(str);
        }
    }

    public final void h(JSONObject jSONObject, final kv1.a aVar, boolean z) {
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
        if (InstrumentAPI.support(iSurgeon, "-1946559191")) {
            iSurgeon.surgeon$dispatch("-1946559191", new Object[]{this, jSONObject, Boolean.valueOf(z), aVar});
            return;
        }
        String string = jSONObject.getString(AEDetailRichTextBannerItem.TYPE_ICON);
        String string2 = jSONObject.getString("midIcon");
        this.p.setVisibility(8);
        g(this.o, string);
        g(this.n, string2);
        JSONArray jSONArray = jSONObject.getJSONArray("stageProgress");
        JSONArray jSONArray2 = jSONObject.getJSONArray("lastStageProgress");
        boolean z2 = string2 != null && (w.E(string2) ^ true);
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
            iIntValue = mv1.a.a((((num != null ? num.intValue() : 0) / 100.0f) * 35) + 65);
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
            iIntValue2 = mv1.a.a((((num3 != null ? num3.intValue() : 0) / 100.0f) * 35) + 65);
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
        EndPointProgressBar endPointProgressBar = this.m;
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
            i(iIntValue2, iIntValue, new kv1.a<l>() { // from class: com.aliexpress.android.aeaicart.ui.widget.AddonNodeProgressBar$renderProgressbar$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m123invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m123invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-543100021")) {
                        iSurgeon2.surgeon$dispatch("-543100021", new Object[]{this});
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

    public final void i(int i, int i2, kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1575238458")) {
            iSurgeon.surgeon$dispatch("1575238458", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), 2200L, Boolean.FALSE, aVar});
            return;
        }
        if (this.q || i2 == this.m.getProgress()) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        i.e(valueAnimatorOfInt, "ofInt(preProgress, progress)");
        valueAnimatorOfInt.setDuration(2200L);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.aliexpress.android.aeaicart.ui.widget.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AddonNodeProgressBar.c(this.a, valueAnimator);
            }
        });
        valueAnimatorOfInt.addListener(new b(this, aVar, i2));
        valueAnimatorOfInt.start();
        this.r.add(valueAnimatorOfInt);
    }

    public final boolean isAnimating() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1407974302") ? ((Boolean) iSurgeon.surgeon$dispatch("1407974302", new Object[]{this})).booleanValue() : true ^ this.r.isEmpty();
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
    public final void updateData(@Nullable JSONArray progressAtmosList, @Nullable String style, boolean needAnimation, @Nullable kv1.a<l> onFinishCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-560115328")) {
            iSurgeon.surgeon$dispatch("-560115328", new Object[]{this, progressAtmosList, style, Boolean.valueOf(needAnimation), onFinishCallback});
            return;
        }
        if (progressAtmosList == null || progressAtmosList.isEmpty()) {
            setVisibility(8);
            return;
        }
        if (style == null) {
            style = "compact";
        }
        this.s = style;
        boolean zE = e();
        RemoteImageView remoteImageView = this.o;
        RemoteImageView remoteImageView2 = this.n;
        EndPointProgressBar endPointProgressBar = this.m;
        if (zE) {
            ViewGroup.LayoutParams layoutParams = endPointProgressBar.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = com.aliexpress.android.aeaicart.ui.island.d.a(5);
            }
            ViewGroup.LayoutParams layoutParams2 = remoteImageView2.getLayoutParams();
            int i = t;
            if (layoutParams2 != null) {
                layoutParams2.width = i;
                layoutParams2.height = i;
            }
            ViewGroup.LayoutParams layoutParams3 = remoteImageView.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.width = i;
                layoutParams3.height = i;
            }
        } else {
            ViewGroup.LayoutParams layoutParams4 = endPointProgressBar.getLayoutParams();
            if (layoutParams4 != null) {
                layoutParams4.height = com.aliexpress.android.aeaicart.ui.island.d.a(3);
            }
            ViewGroup.LayoutParams layoutParams5 = remoteImageView2.getLayoutParams();
            int i2 = u;
            if (layoutParams5 != null) {
                layoutParams5.width = i2;
                layoutParams5.height = i2;
            }
            ViewGroup.LayoutParams layoutParams6 = remoteImageView.getLayoutParams();
            if (layoutParams6 != null) {
                layoutParams6.width = i2;
                layoutParams6.height = i2;
            }
        }
        setVisibility(0);
        d(progressAtmosList, 0, needAnimation, onFinishCallback);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AddonNodeProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ AddonNodeProgressBar(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public AddonNodeProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        this.r = new ArrayList();
        this.s = "compact";
        View.inflate(context, 2131559466, this);
        View viewFindViewById = findViewById(2131365555);
        i.e(viewFindViewById, "findViewById(R.id.progress_bar)");
        this.m = (EndPointProgressBar) viewFindViewById;
        RemoteImageView remoteImageViewFindViewById = findViewById(2131364263);
        i.e(remoteImageViewFindViewById, "findViewById(R.id.iv_icon)");
        this.o = remoteImageViewFindViewById;
        RemoteImageView remoteImageViewFindViewById2 = findViewById(2131364296);
        i.e(remoteImageViewFindViewById2, "findViewById(R.id.iv_mid_icon)");
        this.n = remoteImageViewFindViewById2;
        ConstraintLayout constraintLayoutFindViewById = findViewById(2131365054);
        i.e(constraintLayoutFindViewById, "findViewById(R.id.mid_icon_container)");
        this.p = constraintLayoutFindViewById;
    }
}
