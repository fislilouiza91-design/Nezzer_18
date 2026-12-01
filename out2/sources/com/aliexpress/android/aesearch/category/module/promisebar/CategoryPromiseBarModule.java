package com.aliexpress.android.aesearch.category.module.promisebar;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.z0;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import hx.j;
import hx.n;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xw.e;
import xw.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CategoryPromiseBarModule extends ey.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public CategoryPromiseBarView c;

    @Override // ey.b
    public final void d(@NotNull ey.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1184567886")) {
            iSurgeon.surgeon$dispatch("1184567886", new Object[]{this, cVar});
            return;
        }
        ViewGroup viewGroup = (ViewGroup) new iy.a(cVar.d()).b(2131362674);
        if (viewGroup == null) {
            return;
        }
        final x0 x0VarA = cVar.a();
        final c cVar2 = (c) new z0(cVar.c()).a(c.class);
        Context context = cVar.d().getContext();
        i.e(context, "context.rootView.context");
        CategoryPromiseBarView categoryPromiseBarView = new CategoryPromiseBarView(context);
        viewGroup.removeAllViews();
        viewGroup.addView(categoryPromiseBarView, new ViewGroup.LayoutParams(-1, -2));
        viewGroup.setVisibility(0);
        this.c = categoryPromiseBarView;
        l("category_tabs_ready", new l<h, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.promisebar.CategoryPromiseBarModule$onCreate$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((h) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable h hVar) {
                n nVarA;
                hx.b bVarB;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "865615560")) {
                    iSurgeon2.surgeon$dispatch("865615560", new Object[]{this, hVar});
                    return;
                }
                j jVarN0 = cVar2.N0((hVar == null || (nVarA = hVar.a()) == null || (bVarB = nVarA.b()) == null) ? null : bVarB.g());
                CategoryPromiseBarView categoryPromiseBarView2 = this.c;
                if (categoryPromiseBarView2 != null) {
                    categoryPromiseBarView2.render(jVarN0, x0VarA, "Page_Category_MainPage", "a1z65.categorymp.");
                }
            }
        });
        l("category_promise_update", new l<e, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.promisebar.CategoryPromiseBarModule$onCreate$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((e) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable e eVar) {
                JSONObject jSONObjectA;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-547006328")) {
                    iSurgeon2.surgeon$dispatch("-547006328", new Object[]{this, eVar});
                    return;
                }
                if (eVar == null || (jSONObjectA = eVar.a()) == null) {
                    return;
                }
                CategoryPromiseBarModule categoryPromiseBarModule = this.this$0;
                c cVar3 = cVar2;
                x0 x0Var = x0VarA;
                CategoryPromiseBarView categoryPromiseBarView2 = categoryPromiseBarModule.c;
                if (categoryPromiseBarView2 != null) {
                    categoryPromiseBarView2.render(cVar3.N0(jSONObjectA), x0Var, "Page_Category_MainPage", "a1z65.categorymp.");
                }
            }
        });
    }

    @Override // ey.b
    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "697407325")) {
            iSurgeon.surgeon$dispatch("697407325", new Object[]{this});
            return;
        }
        CategoryPromiseBarView categoryPromiseBarView = this.c;
        if (categoryPromiseBarView != null) {
            categoryPromiseBarView.release();
        }
        this.c = null;
    }
}
