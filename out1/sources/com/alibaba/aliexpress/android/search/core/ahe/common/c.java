package com.alibaba.aliexpress.android.search.core.ahe.common;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.android.search.core.ahe.CommonAHEModsBean;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends c9.b<w8.b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f6823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public FrameLayout f6824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public AHERootView f6825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public x0 f6826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public w8.b f6827e;

    public c(@NotNull Context context, @NotNull ViewGroup viewGroup) {
        this.f6823a = context;
    }

    public static boolean e(View view, MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-621024817")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-621024817", new Object[]{view, motionEvent})).booleanValue();
        }
        return motionEvent.getAction() == 0;
    }

    @Override // c9.b
    public final void d(w9.a aVar) {
        AHETemplateItem aHETemplateItemH;
        AHEngine aHEngineH;
        AHEngine aHEngineH2;
        w8.b bVar = (w8.b) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1081097188")) {
            iSurgeon.surgeon$dispatch("-1081097188", new Object[]{this, bVar});
            return;
        }
        CommonAHEModsBean commonAHEModsBeanN0 = bVar.N0();
        if (commonAHEModsBeanN0 == null) {
            return;
        }
        this.f6827e = bVar;
        final JSONObject data = commonAHEModsBeanN0.getData();
        x0 aHEEngine = bVar.getAHEEngine() != null ? bVar.getAHEEngine() : k8.b.f14397a.c();
        this.f6826d = aHEEngine;
        if (aHEEngine == null) {
            i();
            return;
        }
        AHETemplateItem aHETemplateItemL = null;
        if (commonAHEModsBeanN0.getTemplateName() == null || commonAHEModsBeanN0.getTemplateUrl() == null || commonAHEModsBeanN0.getTemplateVersion() == null) {
            v8.b bVar2 = v8.b.f16656a;
            x0 x0Var = this.f6826d;
            CommonAHEModsBean commonAHEModsBeanN1 = bVar.N0();
            aHETemplateItemH = bVar2.h(x0Var, commonAHEModsBeanN1 != null ? commonAHEModsBeanN1.getTemplateName() : null, bVar.getSearchResult());
        } else {
            aHETemplateItemH = new AHETemplateItem();
            aHETemplateItemH.name = commonAHEModsBeanN0.getTemplateName();
            aHETemplateItemH.templateUrl = commonAHEModsBeanN0.getTemplateUrl();
            String templateVersion = commonAHEModsBeanN0.getTemplateVersion();
            aHETemplateItemH.version = templateVersion != null ? Long.parseLong(templateVersion) : 0L;
        }
        if (aHETemplateItemH == null) {
            i();
            return;
        }
        x0 x0Var2 = this.f6826d;
        AHETemplateItem aHETemplateItemM = (x0Var2 == null || (aHEngineH2 = x0Var2.h()) == null) ? null : aHEngineH2.m(aHETemplateItemH);
        if (aHETemplateItemM == null) {
            x0 x0Var3 = this.f6826d;
            if (x0Var3 != null && (aHEngineH = x0Var3.h()) != null) {
                aHETemplateItemL = aHEngineH.l(aHETemplateItemH);
            }
            aHETemplateItemM = aHETemplateItemL;
        }
        if (aHETemplateItemM == null) {
            com.alibaba.aliexpress.android.search.core.header.ahe.a aVar2 = com.alibaba.aliexpress.android.search.core.header.ahe.a.f6975a;
            x0 x0Var4 = this.f6826d;
            i.c(x0Var4);
            aVar2.b(x0Var4, aHETemplateItemH, new l<AHETemplateItem, kotlin.l>() { // from class: com.alibaba.aliexpress.android.search.core.ahe.common.CommonAHEView$bindData$1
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
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-850068314")) {
                        iSurgeon2.surgeon$dispatch("-850068314", new Object[]{this, aHETemplateItem});
                        return;
                    }
                    JSONObject jSONObject = data;
                    if (jSONObject == null || aHETemplateItem == null) {
                        this.i();
                    } else {
                        this.g(aHETemplateItem, jSONObject);
                    }
                }
            });
        }
        if (data == null || aHETemplateItemM == null) {
            i();
        } else {
            g(aHETemplateItemM, data);
        }
    }

    public final void f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-552313432")) {
            iSurgeon.surgeon$dispatch("-552313432", new Object[]{this, str});
            return;
        }
        HashMap map = new HashMap();
        if (str != null) {
            map.put(AHESnapshotModel.KEY_ERROR_MSG, str);
        }
        ke.i.t("AHEModsWidget", "AHERenderError", map);
    }

    public final void g(AHETemplateItem aHETemplateItem, JSONObject jSONObject) {
        AHEngine aHEngineH;
        AHEngine aHEngineH2;
        FrameLayout frameLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-748800683")) {
            iSurgeon.surgeon$dispatch("-748800683", new Object[]{this, aHETemplateItem, jSONObject});
            return;
        }
        if (this.f6825c != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "246975349")) {
                iSurgeon2.surgeon$dispatch("246975349", new Object[]{this, jSONObject});
                return;
            }
            h(jSONObject);
            x0 x0Var = this.f6826d;
            if (x0Var == null || (aHEngineH = x0Var.h()) == null) {
                return;
            }
            aHEngineH.F(this.f6825c);
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1019134516")) {
            iSurgeon3.surgeon$dispatch("1019134516", new Object[]{this, jSONObject, aHETemplateItem});
            return;
        }
        x0 x0Var2 = this.f6826d;
        f0<AHERootView> f0VarK = x0Var2 != null ? x0Var2.k(this.f6823a, aHETemplateItem) : null;
        if (f0VarK == null || !f0VarK.c()) {
            if ((f0VarK != null ? f0VarK.f5124a : null) != null) {
                AHERootView aHERootView = this.f6825c;
                if (aHERootView != null && (frameLayout = this.f6824b) != null) {
                    frameLayout.removeView(aHERootView);
                }
                this.f6825c = f0VarK.f5124a;
                h(jSONObject);
                x0 x0Var3 = this.f6826d;
                if (x0Var3 != null && (aHEngineH2 = x0Var3.h()) != null) {
                    aHEngineH2.F(this.f6825c);
                }
                FrameLayout frameLayout2 = this.f6824b;
                if (frameLayout2 != null) {
                    frameLayout2.addView(this.f6825c);
                    return;
                }
                return;
            }
        }
        if ((f0VarK != null ? f0VarK.a() : null) != null) {
            f(f0VarK.a().toString());
        }
        i();
    }

    @NotNull
    public final View getView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "235385463")) {
            return (View) iSurgeon.surgeon$dispatch("235385463", new Object[]{this});
        }
        if (this.f6824b == null) {
            FrameLayout frameLayout = new FrameLayout(this.f6823a);
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            this.f6824b = frameLayout;
            frameLayout.setOnTouchListener(new b());
        }
        FrameLayout frameLayout2 = this.f6824b;
        i.c(frameLayout2);
        return frameLayout2;
    }

    public final void h(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "254033478")) {
            iSurgeon.surgeon$dispatch("254033478", new Object[]{this, jSONObject});
            return;
        }
        AHERootView aHERootView = this.f6825c;
        if (aHERootView != null) {
            aHERootView.setTag(2131365169, this);
        }
        x0 x0Var = this.f6826d;
        f0<AHERootView> f0VarS = null;
        if (x0Var != null) {
            AHERootView aHERootView2 = this.f6825c;
            AHERenderOptions.a aVar = new AHERenderOptions.a();
            w8.b bVar = this.f6827e;
            f0VarS = x0Var.s(this.f6823a, jSONObject, aHERootView2, 0, aVar.j(bVar != null ? bVar.getUserContext() : null).a());
        }
        if (f0VarS != null && f0VarS.c()) {
            if (f0VarS.a() != null) {
                f(f0VarS.a().toString());
            }
            i();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "914296381")) {
            iSurgeon2.surgeon$dispatch("914296381", new Object[]{this});
            return;
        }
        FrameLayout frameLayout = this.f6824b;
        if (frameLayout == null) {
            return;
        }
        frameLayout.setVisibility(0);
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-746411332")) {
            iSurgeon.surgeon$dispatch("-746411332", new Object[]{this});
            return;
        }
        FrameLayout frameLayout = this.f6824b;
        if (frameLayout == null) {
            return;
        }
        frameLayout.setVisibility(8);
    }
}
