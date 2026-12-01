package com.aliexpress.android.aesearch.srp.share;

import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.waterfall.product.SrpItemAHEFloorHolder;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.text.t;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/share/SearchListItemHolder;", "Lcom/aliexpress/android/aesearch/srp/module/waterfall/product/SrpItemAHEFloorHolder;", "a", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SearchListItemHolder extends SrpItemAHEFloorHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a o = new a();

    @NotNull
    public final String k;

    @NotNull
    public final String l;

    @NotNull
    public final String m;

    @NotNull
    public final SearchListCoordinator$buildItemDelegate$delegate$1 n;

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.srp.share.SearchListItemHolder$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {InitSecurityBridge.BLANK_STRING, "it", "Lkotlin/l;", "invoke", "(I)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public final class AnonymousClass1 extends Lambda implements l<Integer, kotlin.l> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        public final void invoke(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1789033591")) {
                iSurgeon.surgeon$dispatch("-1789033591", new Object[]{this, Integer.valueOf(i)});
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Number) obj).intValue());
            return kotlin.l.a;
        }
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-332888951")) {
                iSurgeon.surgeon$dispatch("-332888951", new Object[]{this, jSONObject, str, str2, str3});
                return;
            }
            kotlin.jvm.internal.i.f(str, "spmB");
            kotlin.jvm.internal.i.f(str2, "pageName");
            kotlin.jvm.internal.i.f(str3, "scene");
            if (str.length() > 0) {
                jSONObject.put("spmB", str);
            }
            if (str2.length() > 0) {
                if (!t.t(str2, "Page_", false)) {
                    str2 = "Page_".concat(str2);
                }
                jSONObject.put("pageName", str2);
            }
            if (str3.length() > 0) {
                jSONObject.put("srcSence", str3);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchListItemHolder(@NotNull FrameLayout frameLayout, @Nullable x0 x0Var, @Nullable RecyclerView recyclerView, @NotNull com.aliexpress.android.aesearch.common.floor.product.a aVar, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull SearchListCoordinator$buildItemDelegate$delegate$1 searchListCoordinator$buildItemDelegate$delegate$1) {
        super(frameLayout, x0Var, recyclerView, aVar);
        kotlin.jvm.internal.i.f(aVar, "callbacks");
        kotlin.jvm.internal.i.f(str, "spmB");
        kotlin.jvm.internal.i.f(str2, "pageName");
        kotlin.jvm.internal.i.f(str3, "scene");
        kotlin.jvm.internal.i.f(searchListCoordinator$buildItemDelegate$delegate$1, "onCardRendered");
        this.k = str;
        this.l = str2;
        this.m = str3;
        this.n = searchListCoordinator$buildItemDelegate$delegate$1;
    }

    @Override // com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder
    public final void Z(@NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar, @NotNull JSONObject jSONObject, @NotNull JSONObject jSONObject2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1890178791")) {
            iSurgeon.surgeon$dispatch("1890178791", new Object[]{this, dVar, jSONObject, jSONObject2});
            return;
        }
        kotlin.jvm.internal.i.f(dVar, "viewModel");
        super.Z(dVar, jSONObject, jSONObject2);
        o.a(this.k, this.l, this.m, jSONObject);
    }

    @Override // com.aliexpress.android.aesearch.srp.module.waterfall.product.SrpItemAHEFloorHolder, com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder
    public final void k0(@NotNull JSONObject jSONObject, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1905587800")) {
            iSurgeon.surgeon$dispatch("1905587800", new Object[]{this, dVar, jSONObject});
            return;
        }
        kotlin.jvm.internal.i.f(dVar, "viewModel");
        kotlin.jvm.internal.i.f(jSONObject, "initData");
        super.k0(jSONObject, dVar);
        invoke(Integer.valueOf(dVar.f1()));
    }
}
