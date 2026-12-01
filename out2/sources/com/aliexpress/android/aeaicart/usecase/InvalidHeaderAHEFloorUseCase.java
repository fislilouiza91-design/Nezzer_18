package com.aliexpress.android.aeaicart.usecase;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.viewmodel.parser.PageConfig;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class InvalidHeaderAHEFloorUseCase extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent b;

    @NotNull
    public final InvalidHeaderAHEFloorUseCase$dialogFactory$1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.aliexpress.android.aeaicart.usecase.InvalidHeaderAHEFloorUseCase$dialogFactory$1] */
    public InvalidHeaderAHEFloorUseCase(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull lu.b bVar) {
        super(bVar);
        kotlin.jvm.internal.i.f(iGalaxyComponent, "component");
        this.b = iGalaxyComponent;
        this.c = new kv1.q<Context, String, kv1.a<? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.InvalidHeaderAHEFloorUseCase$dialogFactory$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(3);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((Context) obj, (String) obj2, (kv1.a<kotlin.l>) obj3);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull Context context, @Nullable String str, @NotNull kv1.a<kotlin.l> aVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-792424920")) {
                    iSurgeon.surgeon$dispatch("-792424920", new Object[]{this, context, str, aVar});
                    return;
                }
                kotlin.jvm.internal.i.f(context, "ctx");
                kotlin.jvm.internal.i.f(aVar, "onConfirm");
                InvalidHeaderAHEFloorUseCase.b(this.this$0, context, str, aVar);
            }
        };
    }

    public static final void b(InvalidHeaderAHEFloorUseCase invalidHeaderAHEFloorUseCase, Context context, String str, kv1.a aVar) {
        invalidHeaderAHEFloorUseCase.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "202160619")) {
            iSurgeon.surgeon$dispatch("202160619", new Object[]{invalidHeaderAHEFloorUseCase, context, str, aVar});
            return;
        }
        try {
            ou.f fVarK = ou.f.k(new ou.c(context).o(str), null);
            fVarK.i(false).l(kotlin.collections.r.g(new ou.f.a[]{new ou.f.a("No", null, 6), new ou.f.a("Yes", null, 6)}), new u(fVarK, aVar)).p();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void c(@NotNull String str, @Nullable JSONObject jSONObject, @Nullable Context context, @Nullable ke.f fVar) {
        String string;
        PageConfig pageConfigG;
        JSONObject buttons;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1131044669")) {
            iSurgeon.surgeon$dispatch("1131044669", new Object[]{this, str, jSONObject, context, fVar});
            return;
        }
        if (str.equals("removeAll")) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "854837618")) {
                iSurgeon2.surgeon$dispatch("854837618", new Object[]{this, jSONObject, context, fVar});
                return;
            }
            if (context == null) {
                return;
            }
            wu.d.j(wu.d.a, fVar, "Click_delete", i0.k(new Pair[]{new Pair("type", "3")}), null, 24);
            if (jSONObject == null || (string = jSONObject.getString("tipsText")) == null) {
                lu.b bVarA = a();
                string = (bVarA == null || (pageConfigG = bVarA.g()) == null || (buttons = pageConfigG.getButtons()) == null || (jSONObject2 = buttons.getJSONObject("remove")) == null) ? null : jSONObject2.getString("tipsText");
                if (string == null) {
                    string = context.getString(2131888181);
                }
            }
            invoke(context, string, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.InvalidHeaderAHEFloorUseCase$handleRemoveAll$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m137invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m137invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1997474174")) {
                        iSurgeon3.surgeon$dispatch("1997474174", new Object[]{this});
                        return;
                    }
                    this.this$0.b.writeFields("operationType", "DELETE");
                    lu.b bVarA2 = this.this$0.a();
                    if (bVarA2 == null) {
                        return;
                    }
                    bVarA2.c().a("async", i0.k(new Pair[]{new Pair("action", "remove_all"), new Pair("asyncObject", this.this$0.b)}));
                }
            });
        }
    }
}
