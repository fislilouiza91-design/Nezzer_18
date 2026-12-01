package com.aliexpress.android.aeaicart.usecase;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.CartPriceReductionDialog;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ProductAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ke.f a;
    public final /* synthetic */ LinkedHashMap b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ JSONObject d;
    public final /* synthetic */ ProductAHEFloorUseCase e;
    public final /* synthetic */ CartPriceReductionDialog f;

    public ProductAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1(ke.f fVar, LinkedHashMap linkedHashMap, Context context, JSONObject jSONObject, ProductAHEFloorUseCase productAHEFloorUseCase, CartPriceReductionDialog cartPriceReductionDialog) {
        this.a = fVar;
        this.b = linkedHashMap;
        this.c = context;
        this.d = jSONObject;
        this.e = productAHEFloorUseCase;
        this.f = cartPriceReductionDialog;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [com.aliexpress.android.aeaicart.usecase.ProductAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1$onConfirm$1] */
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1226970041")) {
            iSurgeon.surgeon$dispatch("1226970041", new Object[]{this});
            return;
        }
        wu.d.j(wu.d.a, this.a, "Click_sameItems_replace", this.b, "sameItem", 16);
        Context context = this.c;
        final ou.b bVar = new ou.b(context, context.getString(2131888176));
        bVar.show();
        String string = this.d.getString("addItems");
        final CartPriceReductionDialog cartPriceReductionDialog = this.f;
        ProductAHEFloorUseCase.c(this.e, string, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.ProductAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1$onConfirm$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m139invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m139invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1020767090")) {
                    iSurgeon2.surgeon$dispatch("-1020767090", new Object[]{this});
                } else {
                    bVar.dismiss();
                    cartPriceReductionDialog.dismissAllowingStateLoss();
                }
            }
        });
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-671862628")) {
            iSurgeon.surgeon$dispatch("-671862628", new Object[]{this});
        } else {
            wu.d.j(wu.d.a, this.a, "Click_sameItems_close", this.b, "sameItem", 16);
        }
    }
}
