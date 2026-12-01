package com.aliexpress.android.aesearch.recommend.module.jarvis;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.StorageApi;
import com.taobao.accs.common.Constants;
import java.lang.ref.WeakReference;
import kotlin.collections.q;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class JarvisOverlayRenderer implements e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final x0 f19018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public WeakReference<View> f19019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public WeakReference<ViewGroup> f19020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile long f19021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final d f19022e = new d();

    public JarvisOverlayRenderer(@Nullable x0 x0Var) {
        this.f19018a = x0Var;
    }

    public static l c(final x0 engine, AHETemplateItem aHETemplateItem, final JarvisOverlayRenderer this$0, final long j12, final ViewGroup viewGroup, final View view, final sy.c data, final JarvisOverlayRenderer$renderOverlayWithFlip$1 jarvisOverlayRenderer$renderOverlayWithFlip$1, d61.f.e eVar) {
        AHETemplateItem aHETemplateItemF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1239769135")) {
            return (l) iSurgeon.surgeon$dispatch("-1239769135", new Object[]{engine, aHETemplateItem, this$0, Long.valueOf(j12), viewGroup, view, data, jarvisOverlayRenderer$renderOverlayWithFlip$1, eVar});
        }
        i.f(engine, "$engine");
        i.f(this$0, "this$0");
        i.f(data, "$data");
        try {
            engine.u(q.b(aHETemplateItem));
            aHETemplateItemF = engine.f(aHETemplateItem);
        } catch (Exception unused) {
            aHETemplateItemF = null;
        }
        final AHETemplateItem aHETemplateItem2 = aHETemplateItemF;
        if (aHETemplateItem2 == null) {
            return l.f58020a;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.aliexpress.android.aesearch.recommend.module.jarvis.g
            @Override // java.lang.Runnable
            public final void run() {
                AHETemplateItem aHETemplateItem3 = aHETemplateItem2;
                ViewGroup viewGroup2 = viewGroup;
                View view2 = view;
                sy.c cVar = data;
                JarvisOverlayRenderer.d(j12, view2, viewGroup2, engine, aHETemplateItem3, jarvisOverlayRenderer$renderOverlayWithFlip$1, this$0, cVar);
            }
        });
        return l.f58020a;
    }

    public static void d(long j12, View view, ViewGroup viewGroup, x0 engine, AHETemplateItem aHETemplateItem, JarvisOverlayRenderer$renderOverlayWithFlip$1 jarvisOverlayRenderer$renderOverlayWithFlip$1, JarvisOverlayRenderer this$0, sy.c data) {
        View viewJ;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1468242021")) {
            iSurgeon.surgeon$dispatch("-1468242021", new Object[]{this$0, Long.valueOf(j12), engine, viewGroup, view, data, aHETemplateItem, jarvisOverlayRenderer$renderOverlayWithFlip$1});
            return;
        }
        i.f(this$0, "this$0");
        i.f(engine, "$engine");
        i.f(data, "$data");
        if (this$0.f19021d != j12 || (viewJ = this$0.j(engine, viewGroup, view, data, aHETemplateItem)) == null || jarvisOverlayRenderer$renderOverlayWithFlip$1 == null) {
            return;
        }
        jarvisOverlayRenderer$renderOverlayWithFlip$1.invoke(viewJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.aliexpress.android.aesearch.recommend.module.jarvis.JarvisOverlayRenderer$closeWithFlipOrRemove$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void e(final JarvisOverlayRenderer jarvisOverlayRenderer) {
        jarvisOverlayRenderer.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1555194101")) {
            iSurgeon.surgeon$dispatch("1555194101", new Object[]{jarvisOverlayRenderer});
            return;
        }
        WeakReference<View> weakReference = jarvisOverlayRenderer.f19019b;
        final View view = weakReference != null ? weakReference.get() : null;
        WeakReference<ViewGroup> weakReference2 = jarvisOverlayRenderer.f19020c;
        ViewGroup viewGroup = weakReference2 != null ? weakReference2.get() : null;
        if (view == null || viewGroup == null) {
            jarvisOverlayRenderer.clear();
        } else {
            jarvisOverlayRenderer.f19022e.e(viewGroup, view, viewGroup.getLayoutDirection() == 1, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.recommend.module.jarvis.JarvisOverlayRenderer$closeWithFlipOrRemove$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kv1.a
                public /* bridge */ /* synthetic */ l invoke() {
                    invoke2();
                    return l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1025974128")) {
                        iSurgeon2.surgeon$dispatch("-1025974128", new Object[]{this});
                    } else {
                        JarvisOverlayRenderer.f(this.this$0, view);
                    }
                }
            });
        }
    }

    public static final void f(JarvisOverlayRenderer jarvisOverlayRenderer, View view) {
        jarvisOverlayRenderer.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-275433825")) {
            iSurgeon.surgeon$dispatch("-275433825", new Object[]{jarvisOverlayRenderer, view});
            return;
        }
        WeakReference<View> weakReference = jarvisOverlayRenderer.f19019b;
        if ((weakReference != null ? weakReference.get() : null) != view) {
            return;
        }
        jarvisOverlayRenderer.clear();
    }

    @Override // com.aliexpress.android.aesearch.recommend.module.jarvis.e
    @Nullable
    public final View a(@NotNull ViewGroup viewGroup, @NotNull View view, @NotNull sy.c data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1409432677")) {
            return (View) iSurgeon.surgeon$dispatch("1409432677", new Object[]{this, viewGroup, view, data});
        }
        i.f(data, "data");
        return l(viewGroup, view, data, null);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.aliexpress.android.aesearch.recommend.module.jarvis.JarvisOverlayRenderer$renderOverlayWithFlip$1] */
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
    @Override // com.aliexpress.android.aesearch.recommend.module.jarvis.e
    public final void b(@NotNull ViewGroup viewGroup, @NotNull final View view, @NotNull sy.c data, final boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-468347196")) {
            iSurgeon.surgeon$dispatch("-468347196", new Object[]{this, viewGroup, view, data, Boolean.valueOf(z12)});
        } else {
            i.f(data, "data");
            l(viewGroup, view, data, new kv1.l<View, l>() { // from class: com.aliexpress.android.aesearch.recommend.module.jarvis.JarvisOverlayRenderer$renderOverlayWithFlip$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kv1.l
                public /* bridge */ /* synthetic */ l invoke(View view2) {
                    invoke2(view2);
                    return l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull View overlayView) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "2130453181")) {
                        iSurgeon2.surgeon$dispatch("2130453181", new Object[]{this, overlayView});
                        return;
                    }
                    i.f(overlayView, "overlayView");
                    overlayView.setVisibility(8);
                    d.f(this.this$0.f19022e, view, overlayView, z12);
                }
            });
        }
    }

    @Override // com.aliexpress.android.aesearch.recommend.module.jarvis.e
    public final void clear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1092295322")) {
            iSurgeon.surgeon$dispatch("1092295322", new Object[]{this});
        } else {
            g();
            k();
        }
    }

    public final long g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-918839925")) {
            return ((Long) iSurgeon.surgeon$dispatch("-918839925", new Object[]{this})).longValue();
        }
        this.f19021d++;
        return this.f19021d;
    }

    public final JSONObject h(sy.c cVar, float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1011681686")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1011681686", new Object[]{this, cVar, Float.valueOf(f12)});
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject(cVar.d());
        JSONObject jSONObjectB = cVar.b();
        Object objClone = jSONObjectB != null ? jSONObjectB.clone() : null;
        JSONObject jSONObject3 = objClone instanceof JSONObject ? (JSONObject) objClone : null;
        if (jSONObject3 == null) {
            jSONObject3 = new JSONObject();
        }
        jSONObject3.put("containerHeight", Float.valueOf(f12));
        jSONObject.put(Constants.KEY_MODEL, jSONObject2);
        jSONObject.put("status", jSONObject3);
        jSONObject.put(StorageApi.NAME, new JSONObject());
        return jSONObject;
    }

    public final FrameLayout i(Context context, int i12, int i13, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-612623273")) {
            return (FrameLayout) iSurgeon.surgeon$dispatch("-612623273", new Object[]{this, context, Boolean.valueOf(z12), Integer.valueOf(i12), Integer.valueOf(i13)});
        }
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, i13));
        if (z12) {
            frameLayout.setBackgroundColor(-1);
            return frameLayout;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Integer.MIN_VALUE);
        ISurgeon iSurgeon2 = $surgeonFlag;
        gradientDrawable.setCornerRadius(InstrumentAPI.support(iSurgeon2, "1988539932") ? ((Float) iSurgeon2.surgeon$dispatch("1988539932", new Object[]{this, context, Float.valueOf(8.0f)})).floatValue() : context.getResources().getDisplayMetrics().density * 8.0f);
        frameLayout.setBackground(gradientDrawable);
        return frameLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.aliexpress.android.aesearch.recommend.module.jarvis.JarvisOverlayRenderer$doRender$userContext$1$1] */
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
    public final View j(x0 x0Var, ViewGroup viewGroup, View view, sy.c cVar, AHETemplateItem aHETemplateItem) {
        int height;
        int width;
        AHERootView aHERootView;
        FrameLayout.LayoutParams layoutParams;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1118652325")) {
            return (View) iSurgeon.surgeon$dispatch("-1118652325", new Object[]{this, x0Var, viewGroup, view, cVar, aHETemplateItem});
        }
        AHERootView aHERootView2 = null;
        try {
            Context context = viewGroup.getContext();
            if (view.getHeight() <= 0) {
                if (viewGroup.getHeight() > 0) {
                    height = viewGroup.getHeight();
                }
                return null;
            }
            height = view.getHeight();
            int i12 = height;
            if (view.getWidth() <= 0) {
                if (viewGroup.getWidth() > 0) {
                    width = viewGroup.getWidth();
                }
                return null;
            }
            width = view.getWidth();
            int i13 = width;
            float fM = o6.d.m(i12, context);
            if (fM > 0.0f) {
                JSONObject jSONObjectH = h(cVar, fM);
                f0<AHERootView> f0VarK = x0Var.k(context, aHETemplateItem);
                if (!f0VarK.c() && (aHERootView = f0VarK.f7227a) != null) {
                    AHERootView aHERootView3 = aHERootView;
                    com.aliexpress.android.aesearch.common.ahe.handler.e eVar = new com.aliexpress.android.aesearch.common.ahe.handler.e(7, aHERootView2);
                    eVar.K(new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.recommend.module.jarvis.JarvisOverlayRenderer$doRender$userContext$1$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(0);
                        }

                        @Override // kv1.a
                        public /* bridge */ /* synthetic */ l invoke() {
                            invoke2();
                            return l.f58020a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-1883089426")) {
                                iSurgeon2.surgeon$dispatch("-1883089426", new Object[]{this});
                            } else {
                                JarvisOverlayRenderer.e(this.this$0);
                            }
                        }
                    });
                    if (!x0Var.s(context, jSONObjectH, aHERootView3, 0, new AHERenderOptions.a().j(eVar).a()).c()) {
                        aHERootView3.measure(View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE));
                        i.e(context, "context");
                        FrameLayout frameLayoutI = i(context, i13, i12, cVar.a());
                        frameLayoutI.setTag("jarvis_overlay");
                        boolean zA = cVar.a();
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-7142254")) {
                            layoutParams = (FrameLayout.LayoutParams) iSurgeon2.surgeon$dispatch("-7142254", new Object[]{this, Boolean.valueOf(zA), Integer.valueOf(i12)});
                        } else if (zA) {
                            layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        } else {
                            layoutParams = new FrameLayout.LayoutParams(-1, -2);
                            layoutParams.gravity = 80;
                        }
                        frameLayoutI.addView(aHERootView3, layoutParams);
                        viewGroup.addView(frameLayoutI);
                        this.f19019b = new WeakReference<>(frameLayoutI);
                        this.f19020c = new WeakReference<>(viewGroup);
                        frameLayoutI.bringToFront();
                        return frameLayoutI;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final void k() {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1284636808")) {
            iSurgeon.surgeon$dispatch("1284636808", new Object[]{this});
            return;
        }
        WeakReference<View> weakReference = this.f19019b;
        if (weakReference == null || (view = weakReference.get()) == null) {
            return;
        }
        WeakReference<ViewGroup> weakReference2 = this.f19020c;
        ViewGroup viewGroup = weakReference2 != null ? weakReference2.get() : null;
        if (viewGroup != null && i.a(view.getParent(), viewGroup)) {
            viewGroup.removeView(view);
        }
        this.f19019b = null;
        this.f19020c = null;
    }

    public final View l(final ViewGroup viewGroup, final View view, final sy.c cVar, final JarvisOverlayRenderer$renderOverlayWithFlip$1 jarvisOverlayRenderer$renderOverlayWithFlip$1) {
        char c12;
        char c13;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1543979698")) {
            return (View) iSurgeon.surgeon$dispatch("-1543979698", new Object[]{this, viewGroup, view, cVar, jarvisOverlayRenderer$renderOverlayWithFlip$1});
        }
        final x0 x0Var = this.f19018a;
        if (x0Var != null) {
            final long jG = g();
            k();
            sy.f fVarF = cVar.f();
            if (fVarF.a().length() != 0 && fVarF.b().length() != 0) {
                final AHETemplateItem aHETemplateItem = new AHETemplateItem();
                aHETemplateItem.name = fVarF.a();
                Long lI = s.i(fVarF.c());
                aHETemplateItem.version = lI != null ? lI.longValue() : 0L;
                aHETemplateItem.templateUrl = fVarF.b();
                AHETemplateItem aHETemplateItemF = x0Var.f(aHETemplateItem);
                if (aHETemplateItemF != null) {
                    c12 = 3;
                    c13 = 2;
                    if (aHETemplateItemF.version == aHETemplateItem.version) {
                        View viewJ = j(x0Var, viewGroup, view, cVar, aHETemplateItemF);
                        if (viewJ != null) {
                            if (jarvisOverlayRenderer$renderOverlayWithFlip$1 != null) {
                                jarvisOverlayRenderer$renderOverlayWithFlip$1.invoke(viewJ);
                            }
                            return viewJ;
                        }
                    }
                } else {
                    c12 = 3;
                    c13 = 2;
                }
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (!InstrumentAPI.support(iSurgeon2, "2077460369")) {
                    d61.e.b().b(new d61.f.a() { // from class: com.aliexpress.android.aesearch.recommend.module.jarvis.f
                        @Override // d61.f.a
                        public final Object run(d61.f.b bVar) {
                            return JarvisOverlayRenderer.c(x0Var, aHETemplateItem, this, jG, viewGroup, view, cVar, jarvisOverlayRenderer$renderOverlayWithFlip$1, (d61.f.e) bVar);
                        }
                    });
                    return null;
                }
                Long lValueOf = Long.valueOf(jG);
                Object[] objArr = new Object[8];
                objArr[0] = this;
                objArr[1] = x0Var;
                objArr[c13] = viewGroup;
                objArr[c12] = view;
                objArr[4] = cVar;
                objArr[5] = aHETemplateItem;
                objArr[6] = lValueOf;
                objArr[7] = jarvisOverlayRenderer$renderOverlayWithFlip$1;
                iSurgeon2.surgeon$dispatch("2077460369", objArr);
                return null;
            }
        }
        return null;
    }
}
