package com.alibaba.aliexpress.android.search.core.header.ahe;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class AncAHEView extends c9.b<d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f6964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public AncAHEView$getView$frameLayout$1 f6965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public AHERootView f6966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public x0 f6967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public d f6968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6969f;

    public AncAHEView(@NotNull Context context, @NotNull ViewGroup viewGroup) {
        this.f6964a = context;
    }

    public static boolean e(View view, MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1752661533")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1752661533", new Object[]{view, motionEvent})).booleanValue();
        }
        return motionEvent.getAction() == 0;
    }

    @Override // c9.b
    public final void d(w9.a aVar) {
        AHEngine aHEngineH;
        AHEngine aHEngineH2;
        final d dVar = (d) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1940679764")) {
            iSurgeon.surgeon$dispatch("1940679764", new Object[]{this, dVar});
            return;
        }
        if (!dVar.isShow()) {
            i();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "631636238")) {
            iSurgeon2.surgeon$dispatch("631636238", new Object[]{this});
        } else {
            AncAHEView$getView$frameLayout$1 ancAHEView$getView$frameLayout$1 = this.f6965b;
            if (ancAHEView$getView$frameLayout$1 != null) {
                ancAHEView$getView$frameLayout$1.setVisibility(0);
            }
        }
        final AHEModsBean aHEModsBeanN0 = dVar.N0();
        if (aHEModsBeanN0 == null) {
            return;
        }
        this.f6968e = dVar;
        final JSONObject data = aHEModsBeanN0.getData();
        x0 aHEEngine = dVar.getAHEEngine() != null ? dVar.getAHEEngine() : k8.b.f14397a.c();
        this.f6967d = aHEEngine;
        if (aHEEngine == null) {
            i();
            return;
        }
        v8.b bVar = v8.b.f16656a;
        AHEModsBean aHEModsBeanN1 = dVar.N0();
        AHETemplateItem aHETemplateItemL = null;
        AHETemplateItem aHETemplateItemH = bVar.h(aHEEngine, aHEModsBeanN1 != null ? aHEModsBeanN1.getTemplateName() : null, dVar.getSearchResult());
        if (aHETemplateItemH == null) {
            i();
            f(dVar, "template is empty", aHEModsBeanN0.getTemplateName());
            return;
        }
        x0 x0Var = this.f6967d;
        AHETemplateItem aHETemplateItemM = (x0Var == null || (aHEngineH2 = x0Var.h()) == null) ? null : aHEngineH2.m(aHETemplateItemH);
        if (aHETemplateItemM == null) {
            x0 x0Var2 = this.f6967d;
            if (x0Var2 != null && (aHEngineH = x0Var2.h()) != null) {
                aHETemplateItemL = aHEngineH.l(aHETemplateItemH);
            }
            aHETemplateItemM = aHETemplateItemL;
        }
        if (aHETemplateItemM == null) {
            a aVar2 = a.f6975a;
            x0 x0Var3 = this.f6967d;
            i.c(x0Var3);
            aVar2.b(x0Var3, aHETemplateItemH, new l<AHETemplateItem, kotlin.l>() { // from class: com.alibaba.aliexpress.android.search.core.header.ahe.AncAHEView$bindData$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((AHETemplateItem) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable AHETemplateItem aHETemplateItem) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "86699381")) {
                        iSurgeon3.surgeon$dispatch("86699381", new Object[]{this, aHETemplateItem});
                        return;
                    }
                    JSONObject jSONObject = data;
                    if (jSONObject != null && aHETemplateItem != null) {
                        this.g(aHETemplateItem, dVar, jSONObject);
                        return;
                    }
                    this.i();
                    AncAHEView ancAHEView = this;
                    d dVar2 = dVar;
                    AHEModsBean aHEModsBean = aHEModsBeanN0;
                    ancAHEView.f(dVar2, "handleAHEItemInfo template is empty", aHEModsBean != null ? aHEModsBean.getTemplateName() : null);
                }
            });
        }
        if (data == null || aHETemplateItemM == null) {
            i();
        } else {
            g(aHETemplateItemM, dVar, data);
        }
    }

    public final void f(d dVar, String str, String str2) {
        String pageName;
        w9.b searchResult;
        w9.b searchResult2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1549147107")) {
            iSurgeon.surgeon$dispatch("-1549147107", new Object[]{this, dVar, str, str2});
            return;
        }
        if (dVar == null || (searchResult2 = dVar.getSearchResult()) == null || (pageName = searchResult2.getPageName()) == null) {
            pageName = "ProductList";
        }
        String strA = com.aliexpress.framework.base.a.a(str, " , templateName = ", str2);
        Pair pair = new Pair("scenario", (dVar == null || (searchResult = dVar.getSearchResult()) == null) ? null : searchResult.getBizType());
        Pair pair2 = new Pair("renderType", "renderCommonTemplate");
        if (str2 == null) {
            str2 = "null";
        }
        sb.a.C0186a.b(30002, 2, pageName, strA, i0.g(new Pair[]{pair, pair2, new Pair("message", str2)}));
    }

    public final void g(AHETemplateItem aHETemplateItem, d dVar, JSONObject jSONObject) {
        AHEngine aHEngineH;
        AHEngine aHEngineH2;
        AncAHEView$getView$frameLayout$1 ancAHEView$getView$frameLayout$1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1181429204")) {
            iSurgeon.surgeon$dispatch("1181429204", new Object[]{this, dVar, aHETemplateItem, jSONObject});
            return;
        }
        if (this.f6966c != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "837037802")) {
                iSurgeon2.surgeon$dispatch("837037802", new Object[]{this, dVar, jSONObject, aHETemplateItem});
                return;
            }
            h(aHETemplateItem, dVar, jSONObject);
            x0 x0Var = this.f6967d;
            if (x0Var == null || (aHEngineH = x0Var.h()) == null) {
                return;
            }
            aHEngineH.F(this.f6966c);
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1455167603")) {
            iSurgeon3.surgeon$dispatch("1455167603", new Object[]{this, dVar, jSONObject, aHETemplateItem});
            return;
        }
        x0 x0Var2 = this.f6967d;
        f0<AHERootView> f0VarK = x0Var2 != null ? x0Var2.k(this.f6964a, aHETemplateItem) : null;
        if (f0VarK == null || !f0VarK.c()) {
            if ((f0VarK != null ? f0VarK.f5124a : null) != null) {
                AHERootView aHERootView = this.f6966c;
                if (aHERootView != null && (ancAHEView$getView$frameLayout$1 = this.f6965b) != null) {
                    ancAHEView$getView$frameLayout$1.removeView(aHERootView);
                }
                this.f6966c = f0VarK.f5124a;
                h(aHETemplateItem, dVar, jSONObject);
                x0 x0Var3 = this.f6967d;
                if (x0Var3 != null && (aHEngineH2 = x0Var3.h()) != null) {
                    aHEngineH2.F(this.f6966c);
                }
                AncAHEView$getView$frameLayout$1 ancAHEView$getView$frameLayout$2 = this.f6965b;
                if (ancAHEView$getView$frameLayout$2 != null) {
                    ancAHEView$getView$frameLayout$2.addView(this.f6966c);
                    return;
                }
                return;
            }
        }
        if ((f0VarK != null ? f0VarK.a() : null) != null) {
            f(dVar, f0VarK.a().toString(), aHETemplateItem.name);
        } else {
            f(dVar, "createViewAndRender : ahe has error", aHETemplateItem.name);
        }
        i();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View, com.alibaba.aliexpress.android.search.core.header.ahe.AncAHEView$getView$frameLayout$1] */
    @NotNull
    public final View getView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1882807366")) {
            return (View) iSurgeon.surgeon$dispatch("1882807366", new Object[]{this});
        }
        if (this.f6965b == null) {
            final Context context = this.f6964a;
            ?? r1 = new FrameLayout(context) { // from class: com.alibaba.aliexpress.android.search.core.header.ahe.AncAHEView$getView$frameLayout$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                @NotNull
                public final Path f6970a = new Path();

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                @NotNull
                public final RectF f6971b = new RectF();

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final float f6972c = getResources().getDisplayMetrics().density * 8.0f;

                @Override // android.view.ViewGroup, android.view.View
                public void dispatchDraw(@NotNull Canvas canvas) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "460526927")) {
                        iSurgeon2.surgeon$dispatch("460526927", new Object[]{this, canvas});
                        return;
                    }
                    i.f(canvas, "canvas");
                    if (!this.this$0.f6969f || getWidth() == 0 || getHeight() == 0) {
                        super.dispatchDraw(canvas);
                        return;
                    }
                    int iSave = canvas.save();
                    RectF rectF = this.f6971b;
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    Path path = this.f6970a;
                    path.reset();
                    float f10 = this.f6972c;
                    path.addRoundRect(rectF, new float[]{f10, f10, f10, f10, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
                    canvas.clipPath(path);
                    super.dispatchDraw(canvas);
                    canvas.restoreToCount(iSave);
                }
            };
            r1.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            this.f6965b = r1;
            r1.setOnTouchListener(new c());
        }
        AncAHEView$getView$frameLayout$1 ancAHEView$getView$frameLayout$1 = this.f6965b;
        i.c(ancAHEView$getView$frameLayout$1);
        return ancAHEView$getView$frameLayout$1;
    }

    public final void h(@Nullable AHETemplateItem aHETemplateItem, @Nullable d dVar, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-136595973")) {
            iSurgeon.surgeon$dispatch("-136595973", new Object[]{this, dVar, jSONObject, aHETemplateItem});
            return;
        }
        AHERootView aHERootView = this.f6966c;
        if (aHERootView != null) {
            aHERootView.setTag(2131365169, this);
        }
        x0 x0Var = this.f6967d;
        f0<AHERootView> f0VarS = null;
        if (x0Var != null) {
            AHERootView aHERootView2 = this.f6966c;
            AHERenderOptions.a aVar = new AHERenderOptions.a();
            d dVar2 = this.f6968e;
            f0VarS = x0Var.s(this.f6964a, jSONObject, aHERootView2, 0, aVar.j(dVar2 != null ? dVar2.getUserContext() : null).a());
        }
        if (f0VarS != null && f0VarS.c()) {
            if (f0VarS.a() != null) {
                f(dVar, f0VarS.a().toString(), aHETemplateItem.name);
            } else {
                f(dVar, "renderTemplate : ahe has error", aHETemplateItem.name);
            }
            i();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "631636238")) {
            iSurgeon2.surgeon$dispatch("631636238", new Object[]{this});
            return;
        }
        AncAHEView$getView$frameLayout$1 ancAHEView$getView$frameLayout$1 = this.f6965b;
        if (ancAHEView$getView$frameLayout$1 == null) {
            return;
        }
        ancAHEView$getView$frameLayout$1.setVisibility(0);
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "572685517")) {
            iSurgeon.surgeon$dispatch("572685517", new Object[]{this});
            return;
        }
        AncAHEView$getView$frameLayout$1 ancAHEView$getView$frameLayout$1 = this.f6965b;
        if (ancAHEView$getView$frameLayout$1 == null) {
            return;
        }
        ancAHEView$getView$frameLayout$1.setVisibility(8);
    }

    public final void j(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2084408784")) {
            iSurgeon.surgeon$dispatch("2084408784", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        this.f6969f = z10;
        AncAHEView$getView$frameLayout$1 ancAHEView$getView$frameLayout$1 = this.f6965b;
        if (ancAHEView$getView$frameLayout$1 != null) {
            ancAHEView$getView$frameLayout$1.invalidate();
        }
    }
}
