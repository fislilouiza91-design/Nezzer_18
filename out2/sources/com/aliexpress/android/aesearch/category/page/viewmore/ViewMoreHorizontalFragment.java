package com.aliexpress.android.aesearch.category.page.viewmore;

import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.page.CategoryFragment;
import com.aliexpress.android.aesearch.category.page.a;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/aesearch/category/page/viewmore/ViewMoreHorizontalFragment;", "Lcom/aliexpress/android/aesearch/category/page/CategoryFragment;", "<init>", "()V", "harness-ae-category_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ViewMoreHorizontalFragment extends CategoryFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.aesearch.category.page.CategoryFragment
    @NotNull
    public final a H2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1958015051") ? (a) iSurgeon.surgeon$dispatch("-1958015051", new Object[]{this}) : new ex.a(0);
    }

    @Override // com.aliexpress.android.aesearch.category.page.CategoryFragment
    @NotNull
    public final Map<String, String> J2() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1830973560")) {
            return (Map) iSurgeon.surgeon$dispatch("-1830973560", new Object[]{this});
        }
        Bundle arguments = getArguments();
        if (arguments == null) {
            return i0.e();
        }
        Set<String> setKeySet = arguments.keySet();
        i.e(setKeySet, "args.keySet()");
        ArrayList arrayList = new ArrayList();
        for (String str : setKeySet) {
            Pair pair = null;
            if (!i.a(str, "selectedTab") && (string = arguments.getString(str)) != null) {
                pair = new Pair(str, string);
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return i0.p(arrayList);
    }

    @Override // com.aliexpress.android.aesearch.category.page.CategoryFragment
    @NotNull
    public final String K2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2027955633")) {
            return (String) iSurgeon.surgeon$dispatch("2027955633", new Object[]{this});
        }
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("themeTab") : null;
        return string == null ? super.K2() : string;
    }

    @Override // com.aliexpress.android.aesearch.category.page.CategoryFragment
    @Nullable
    public final String L2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "682984043")) {
            return (String) iSurgeon.surgeon$dispatch("682984043", new Object[]{this});
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("themeTab");
        }
        return null;
    }

    @Override // com.aliexpress.android.aesearch.category.page.CategoryFragment
    public final boolean M2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-122781898")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-122781898", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.android.aesearch.category.page.CategoryFragment
    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1577785472") ? (String) iSurgeon.surgeon$dispatch("1577785472", new Object[]{this}) : "Page_Category_ViewMore";
    }

    @Override // com.aliexpress.android.aesearch.category.page.CategoryFragment
    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "818783960") ? (String) iSurgeon.surgeon$dispatch("818783960", new Object[]{this}) : "catelrp";
    }
}
