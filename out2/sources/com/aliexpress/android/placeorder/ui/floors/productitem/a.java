package com.aliexpress.android.placeorder.ui.floors.productitem;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.productitem.Product;
import com.aliexpress.android.placeorder.types.productitem.ProductPriceContainer;
import com.aliexpress.android.placeorder.types.productitem.Quantity;
import com.aliexpress.android.placeorder.types.productitem.Sku;
import com.aliexpress.android.placeorder.types.productitem.TagContainer;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Product a;

    @NotNull
    public final String b;

    @Nullable
    public final String c;

    @Nullable
    public final ProductPriceContainer d;

    @Nullable
    public final String e;

    @Nullable
    public final String f;

    @Nullable
    public final TagContainer g;

    @Nullable
    public final TagContainer h;

    @Nullable
    public final TagContainer i;
    public final int j;
    public final int k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public boolean o;
    public final boolean p;

    @Nullable
    public final Sku q;

    @Nullable
    public final JSONObject r;

    /* JADX INFO: renamed from: com.aliexpress.android.placeorder.ui.floors.productitem.a$a, reason: collision with other inner class name */
    public interface InterfaceC0077a {
        void a(@NotNull a aVar, int i, int i2);
    }

    public a(@NotNull Product product) {
        int iIntValue;
        int iIntValue2;
        kotlin.jvm.internal.i.f(product, "pd");
        this.a = product;
        Quantity quantity = product.quantity;
        this.b = String.valueOf(quantity != null ? quantity.current : 1);
        this.c = product.img;
        this.d = product.prices;
        this.e = product.title;
        Quantity quantity2 = product.quantity;
        this.f = quantity2 != null ? quantity2.limitTip : null;
        this.g = product.iconTagContainer;
        this.h = product.textTagContainer;
        this.i = product.expressTextTags;
        Integer num = quantity2 != null ? quantity2.max : null;
        if (num == null) {
            iIntValue = quantity2 != null ? quantity2.current : 1;
        } else {
            iIntValue = num.intValue();
        }
        this.j = iIntValue;
        Quantity quantity3 = product.quantity;
        Integer num2 = quantity3 != null ? quantity3.min : null;
        if (num2 == null) {
            iIntValue2 = quantity3 != null ? quantity3.current : 1;
        } else {
            iIntValue2 = num2.intValue();
        }
        this.k = iIntValue2;
        Quantity quantity4 = product.quantity;
        boolean z = quantity4 != null ? quantity4.editable : true;
        this.l = z;
        this.m = quantity4 != null ? quantity4.disableDelete : true;
        this.n = z;
        this.o = z;
        this.p = product.hidden;
        this.q = product.sku;
        this.r = product.actionItemInfo;
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "337982062") ? (JSONObject) iSurgeon.surgeon$dispatch("337982062", new Object[]{this}) : this.r;
    }

    @Nullable
    public final TagContainer b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-56623429") ? (TagContainer) iSurgeon.surgeon$dispatch("-56623429", new Object[]{this}) : this.i;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1114253945") ? ((Boolean) iSurgeon.surgeon$dispatch("-1114253945", new Object[]{this})).booleanValue() : this.p;
    }

    @Nullable
    public final TagContainer d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "825098101") ? (TagContainer) iSurgeon.surgeon$dispatch("825098101", new Object[]{this}) : this.g;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "694107519") ? (String) iSurgeon.surgeon$dispatch("694107519", new Object[]{this}) : this.c;
    }

    @Nullable
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "87137715") ? (String) iSurgeon.surgeon$dispatch("87137715", new Object[]{this}) : this.f;
    }

    @Nullable
    public final ProductPriceContainer g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1839940375") ? (ProductPriceContainer) iSurgeon.surgeon$dispatch("-1839940375", new Object[]{this}) : this.d;
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-385579875")) {
            return (String) iSurgeon.surgeon$dispatch("-385579875", new Object[]{this});
        }
        Quantity quantity = this.a.quantity;
        String str = quantity != null ? quantity.maxLimitToastTip : null;
        return str == null ? InitSecurityBridge.BLANK_STRING : str;
    }

    public final int i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1891735937")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1891735937", new Object[]{this})).intValue();
        }
        Quantity quantity = this.a.quantity;
        if (quantity != null) {
            return quantity.current;
        }
        return 1;
    }

    public final int j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1408102730") ? ((Integer) iSurgeon.surgeon$dispatch("-1408102730", new Object[]{this})).intValue() : this.j;
    }

    public final int k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1401012472") ? ((Integer) iSurgeon.surgeon$dispatch("-1401012472", new Object[]{this})).intValue() : this.k;
    }

    @NotNull
    public final String l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1820312983") ? (String) iSurgeon.surgeon$dispatch("-1820312983", new Object[]{this}) : this.b;
    }

    @Nullable
    public final Sku m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1435560912") ? (Sku) iSurgeon.surgeon$dispatch("-1435560912", new Object[]{this}) : this.q;
    }

    @Nullable
    public final TagContainer n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2134081577") ? (TagContainer) iSurgeon.surgeon$dispatch("2134081577", new Object[]{this}) : this.h;
    }

    @Nullable
    public final String o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-822388709") ? (String) iSurgeon.surgeon$dispatch("-822388709", new Object[]{this}) : this.e;
    }

    public final boolean p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1716570786") ? ((Boolean) iSurgeon.surgeon$dispatch("-1716570786", new Object[]{this})).booleanValue() : this.m;
    }

    public final boolean q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2049873437") ? ((Boolean) iSurgeon.surgeon$dispatch("2049873437", new Object[]{this})).booleanValue() : this.l;
    }

    public final boolean r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-654000771") ? ((Boolean) iSurgeon.surgeon$dispatch("-654000771", new Object[]{this})).booleanValue() : this.o;
    }

    public final boolean s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "721553443") ? ((Boolean) iSurgeon.surgeon$dispatch("721553443", new Object[]{this})).booleanValue() : this.n;
    }

    public final void t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1690404001")) {
            iSurgeon.surgeon$dispatch("-1690404001", new Object[]{this, Boolean.FALSE});
        } else {
            this.o = false;
        }
    }
}
