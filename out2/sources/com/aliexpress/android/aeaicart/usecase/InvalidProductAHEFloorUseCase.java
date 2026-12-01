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
public final class InvalidProductAHEFloorUseCase extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent b;

    @NotNull
    public final InvalidProductAHEFloorUseCase$navigator$1 c;

    @NotNull
    public final InvalidProductAHEFloorUseCase$dialogFactory$1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.aliexpress.android.aeaicart.usecase.InvalidProductAHEFloorUseCase$dialogFactory$1] */
    public InvalidProductAHEFloorUseCase(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull lu.b bVar) {
        super(bVar);
        kotlin.jvm.internal.i.f(iGalaxyComponent, "component");
        this.b = iGalaxyComponent;
        this.c = InvalidProductAHEFloorUseCase$navigator$1.INSTANCE;
        this.d = new kv1.q<Context, String, kv1.a<? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.InvalidProductAHEFloorUseCase$dialogFactory$1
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
                if (InstrumentAPI.support(iSurgeon, "1858617374")) {
                    iSurgeon.surgeon$dispatch("1858617374", new Object[]{this, context, str, aVar});
                    return;
                }
                kotlin.jvm.internal.i.f(context, "ctx");
                kotlin.jvm.internal.i.f(aVar, "onConfirm");
                InvalidProductAHEFloorUseCase.b(this.this$0, context, str, aVar);
            }
        };
    }

    public static final void b(InvalidProductAHEFloorUseCase invalidProductAHEFloorUseCase, Context context, String str, kv1.a aVar) {
        invalidProductAHEFloorUseCase.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "918848407")) {
            iSurgeon.surgeon$dispatch("918848407", new Object[]{invalidProductAHEFloorUseCase, context, str, aVar});
            return;
        }
        try {
            ou.f fVarK = ou.f.k(new ou.c(context).o(str), null);
            fVarK.i(false).l(kotlin.collections.r.g(new ou.f.a[]{new ou.f.a("No", null, 6), new ou.f.a("Yes", null, 6)}), new v(fVarK, aVar)).p();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void c(@NotNull String str, @Nullable JSONObject jSONObject, @Nullable Context context, @Nullable ke.f fVar) {
        final String string;
        String string2;
        PageConfig pageConfigG;
        JSONObject buttons;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1215221299")) {
            iSurgeon.surgeon$dispatch("1215221299", new Object[]{this, str, jSONObject, context, fVar});
            return;
        }
        if (str.equals("removeItem")) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1740371116")) {
                iSurgeon2.surgeon$dispatch("-1740371116", new Object[]{this, jSONObject, context, fVar});
                return;
            }
            if (context == null) {
                return;
            }
            wu.d.j(wu.d.a, fVar, "Click_delete", i0.k(new Pair[]{new Pair("type", "2")}), null, 24);
            if (jSONObject == null || (string2 = jSONObject.getString("tipsText")) == null) {
                lu.b bVarA = a();
                string2 = (bVarA == null || (pageConfigG = bVarA.g()) == null || (buttons = pageConfigG.getButtons()) == null || (jSONObject2 = buttons.getJSONObject("remove")) == null) ? null : jSONObject2.getString("tipsText");
            }
            string = jSONObject != null ? jSONObject.getString("cartId") : null;
            invoke(context, string2, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.InvalidProductAHEFloorUseCase$handleRemoveItem$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m138invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m138invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1412064194")) {
                        iSurgeon3.surgeon$dispatch("1412064194", new Object[]{this});
                        return;
                    }
                    this.this$0.b.writeFields("operationType", "DELETE");
                    lu.b bVarA2 = this.this$0.a();
                    if (bVarA2 == null) {
                        return;
                    }
                    bVarA2.c().a("async", i0.k(new Pair[]{new Pair("action", "remove"), new Pair("cartId", string), new Pair("asyncObject", this.this$0.b)}));
                }
            });
            return;
        }
        if (str.equals("findSimilar")) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1845481201")) {
                iSurgeon3.surgeon$dispatch("1845481201", new Object[]{this, jSONObject, context, fVar});
                return;
            }
            if (context == null) {
                return;
            }
            string = jSONObject != null ? jSONObject.getString("actionUrl") : null;
            if (string == null || string.length() == 0) {
                return;
            }
            wu.d.j(wu.d.a, fVar, "Click_find_similiar", i0.k(new Pair[]{new Pair("item_id", jSONObject.getString("itemId")), new Pair("sku_id", jSONObject.getString("skuId")), new Pair("expired_type", jSONObject.getString("invalidType")), new Pair("is_expired", "1")}), null, 24);
            this.c.invoke(context, string);
        }
    }
}
