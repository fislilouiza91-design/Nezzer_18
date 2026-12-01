package com.aliexpress.android.placeorder.ui.floors.productitem;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.r0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.productitem.GroupDetail;
import com.aliexpress.android.placeorder.types.productitem.Product;
import com.aliexpress.android.placeorder.types.productitem.Quantity;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.y;
import kotlin.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0016\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u00132\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/floors/productitem/AHEPoClickGroupInfoEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "()V", "Lcom/aliexpress/android/placeorder/ui/floors/productitem/ProductItemListViewModelWithAHE;", "viewModel", "Lcom/alibaba/fastjson/JSONObject;", "json", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "handleWillDelete", "(Lcom/aliexpress/android/placeorder/ui/floors/productitem/ProductItemListViewModelWithAHE;Lcom/alibaba/fastjson/JSONObject;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "handleUpdateQuantity", "(Lcom/aliexpress/android/placeorder/ui/floors/productitem/ProductItemListViewModelWithAHE;Lcom/alibaba/fastjson/JSONObject;)V", "handleViewMore", "(Lcom/aliexpress/android/placeorder/ui/floors/productitem/ProductItemListViewModelWithAHE;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Companion", "a", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AHEPoClickGroupInfoEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_KEY = 2030433056248125806L;

    private final void handleUpdateQuantity(ProductItemListViewModelWithAHE viewModel, JSONObject json) {
        Quantity quantity;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-342516392")) {
            iSurgeon.surgeon$dispatch("-342516392", new Object[]{this, viewModel, json});
            return;
        }
        Integer integer = json != null ? json.getInteger("index") : null;
        if (integer == null) {
            return;
        }
        int iIntValue = integer.intValue();
        int intValue = json.getIntValue("quantity");
        com.aliexpress.android.placeorder.viewmodel.g gVarT0 = viewModel.T0();
        ke.f fVarE = gVarT0 != null ? gVarT0.e() : null;
        if (fVarE != null) {
            Product product = (Product) y.J(iIntValue, viewModel.f1());
            Integer numValueOf = (product == null || (quantity = product.quantity) == null) ? null : Integer.valueOf(quantity.current);
            if (numValueOf != null && intValue != numValueOf.intValue()) {
                String str = intValue < numValueOf.intValue() ? "QuantityMinus" : "QuantityPlus";
                ke.i.E(fVarE.getPage(), str, ke.i.j(fVarE, "placeorder", str, (String) null), (Map) null);
            }
        }
        viewModel.h1(iIntValue, intValue);
    }

    private final void handleViewMore(ProductItemListViewModelWithAHE viewModel, AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "998972810")) {
            iSurgeon.surgeon$dispatch("998972810", new Object[]{this, viewModel, runtimeContext});
            return;
        }
        AHERootView aHERootViewT = runtimeContext != null ? runtimeContext.T() : null;
        if (aHERootViewT == null) {
            return;
        }
        Context context = aHERootViewT.getContext();
        kotlin.jvm.internal.i.e(context, "rootView.context");
        viewModel.d1(context);
    }

    private final void handleWillDelete(final ProductItemListViewModelWithAHE viewModel, JSONObject json, AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-544033829")) {
            iSurgeon.surgeon$dispatch("-544033829", new Object[]{this, viewModel, json, runtimeContext});
            return;
        }
        Integer integer = json != null ? json.getInteger("index") : null;
        if (integer == null) {
            return;
        }
        final int iIntValue = integer.intValue();
        AHERootView aHERootViewT = runtimeContext != null ? runtimeContext.T() : null;
        if (aHERootViewT == null) {
            return;
        }
        Context context = aHERootViewT.getContext();
        Context context2 = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        if (context2 == null) {
            return;
        }
        GroupDetail groupDetailE1 = viewModel.e1();
        d90.c.a.a(context2, groupDetailE1 != null ? groupDetailE1.deleteDialogTitle : null, groupDetailE1 != null ? groupDetailE1.deleteDialogContent : null, groupDetailE1 != null ? groupDetailE1.deleteConfirmText : null, groupDetailE1 != null ? groupDetailE1.deleteCancelText : null, new kv1.a<l>() { // from class: com.aliexpress.android.placeorder.ui.floors.productitem.AHEPoClickGroupInfoEventHandler.handleWillDelete.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m881invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m881invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "481917462")) {
                    iSurgeon2.surgeon$dispatch("481917462", new Object[]{this});
                    return;
                }
                viewModel.h1(iIntValue, 0);
                com.aliexpress.android.placeorder.viewmodel.g gVarT0 = viewModel.T0();
                ke.f fVarE = gVarT0 != null ? gVarT0.e() : null;
                if (fVarE != null) {
                    ke.i.E(fVarE.getPage(), "QuantityMinus", ke.i.j(fVarE, "placeorder", "QuantityMinus", (String) null), (Map) null);
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0050  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void handleEvent(@Nullable p4.c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1524188912")) {
            iSurgeon.surgeon$dispatch("1524188912", new Object[]{this, event, args, runtimeContext});
        }
        JSONObject jSONObject = null;
        r0 r0VarA0 = runtimeContext != null ? runtimeContext.a0() : null;
        g80.a aVar = r0VarA0 instanceof g80.a ? (g80.a) r0VarA0 : null;
        if (aVar == null) {
            return;
        }
        com.aliexpress.android.placeorder.viewmodel.i iVarA = aVar.a();
        ProductItemListViewModelWithAHE productItemListViewModelWithAHE = iVarA instanceof ProductItemListViewModelWithAHE ? (ProductItemListViewModelWithAHE) iVarA : null;
        if (productItemListViewModelWithAHE == null) {
            return;
        }
        if (args == null || args.length == 0) {
            str = null;
        } else {
            Object obj = args[0];
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
        }
        if (args != null && args.length > 1) {
            Object obj2 = args[1];
            if (obj2 instanceof JSONObject) {
                jSONObject = (JSONObject) obj2;
            }
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -1521507596:
                    if (str.equals("didAppear")) {
                        productItemListViewModelWithAHE.g1();
                        break;
                    }
                    break;
                case -414832524:
                    if (str.equals("updateQuantity")) {
                        handleUpdateQuantity(productItemListViewModelWithAHE, jSONObject);
                        break;
                    }
                    break;
                case -64979939:
                    if (str.equals("willDelete")) {
                        handleWillDelete(productItemListViewModelWithAHE, jSONObject, runtimeContext);
                        break;
                    }
                    break;
                case 1195642778:
                    if (str.equals("viewMore")) {
                        handleViewMore(productItemListViewModelWithAHE, runtimeContext);
                        break;
                    }
                    break;
            }
        }
    }
}
