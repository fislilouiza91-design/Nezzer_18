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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ke.f f17185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f17186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f17187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f17188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ProductAHEFloorUseCase f17189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CartPriceReductionDialog f17190f;

    public ProductAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1(ke.f fVar, LinkedHashMap linkedHashMap, Context context, JSONObject jSONObject, ProductAHEFloorUseCase productAHEFloorUseCase, CartPriceReductionDialog cartPriceReductionDialog) {
        this.f17185a = fVar;
        this.f17186b = linkedHashMap;
        this.f17187c = context;
        this.f17188d = jSONObject;
        this.f17189e = productAHEFloorUseCase;
        this.f17190f = cartPriceReductionDialog;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [com.aliexpress.android.aeaicart.usecase.ProductAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1$onConfirm$1] */
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1226970041")) {
            iSurgeon.surgeon$dispatch("1226970041", new Object[]{this});
            return;
        }
        wu.d.j(wu.d.f72496a, this.f17185a, "Click_sameItems_replace", this.f17186b, "sameItem", 16);
        Context context = this.f17187c;
        final ou.b bVar = new ou.b(context, context.getString(2131888176));
        bVar.show();
        String string = this.f17188d.getString("addItems");
        final CartPriceReductionDialog cartPriceReductionDialog = this.f17190f;
        ProductAHEFloorUseCase.c(this.f17189e, string, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.ProductAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1$onConfirm$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kv1.a
            public /* bridge */ /* synthetic */ kotlin.l invoke() {
                invoke2();
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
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
            wu.d.j(wu.d.f72496a, this.f17185a, "Click_sameItems_close", this.f17186b, "sameItem", 16);
        }
    }
}
