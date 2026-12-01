package com.aliexpress.android.aesearch.category.module.content.floor.item;

import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.g0;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.jscore.sdk.util.ScreenUtil;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder;
import com.aliexpress.android.aesearch.common.floor.product.d;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wt.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/aesearch/category/module/content/floor/item/CategoryItemAHEFloorHolder;", "Lcom/aliexpress/android/aesearch/common/floor/product/ItemAHEFloorHolder;", "harness-ae-category_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class CategoryItemAHEFloorHolder extends ItemAHEFloorHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder
    public final void U(float f, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "212063751")) {
            iSurgeon.surgeon$dispatch("212063751", new Object[]{this, Integer.valueOf(i), Float.valueOf(f)});
            return;
        }
        ViewGroup.LayoutParams layoutParams = b0().getLayoutParams();
        layoutParams.height = -2;
        b0().setLayoutParams(layoutParams);
    }

    @Override // com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder
    public final int X(@NotNull Context context, @Nullable RecyclerView recyclerView, @NotNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1359294894")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1359294894", new Object[]{this, context, recyclerView, dVar})).intValue();
        }
        i.f(dVar, "viewModel");
        f.a aVar = f.a;
        int iA = g0.a(aVar.a(context, 6.0f), 3, (ScreenUtil.getScreenWidth(context) * 564) / 750, 2);
        return iA > 0 ? iA : aVar.a(context, 132.0f);
    }

    @Override // com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder
    public final void Z(@NotNull d dVar, @NotNull JSONObject jSONObject, @NotNull JSONObject jSONObject2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "880657155")) {
            iSurgeon.surgeon$dispatch("880657155", new Object[]{this, dVar, jSONObject, jSONObject2});
            return;
        }
        i.f(dVar, "viewModel");
        jSONObject.put("spmB", "categorymp");
        jSONObject.put("pageName", "Page_Category_MainPage");
    }
}
