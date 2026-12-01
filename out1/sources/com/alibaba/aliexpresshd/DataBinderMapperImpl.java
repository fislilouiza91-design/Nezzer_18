package com.alibaba.aliexpresshd;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.coroutines.ViewDataBinding;
import androidx.coroutines.e;
import androidx.coroutines.f;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpress.android.search.core.p4p.ProductTag;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DataBinderMapperImpl extends e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP = new SparseIntArray(0);

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SparseArray<String> f8125a;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(17);
            f8125a = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "checked");
            sparseArray.put(2, AHEScrollableLayout.MSG_PROPERTY_data);
            sparseArray.put(3, "emptyText");
            sparseArray.put(4, "height");
            sparseArray.put(5, "highlight");
            sparseArray.put(6, ProductTag.TAG_IMAGE);
            sparseArray.put(7, "item");
            sparseArray.put(8, "refundAndReturn");
            sparseArray.put(9, "refundOnly");
            sparseArray.put(10, "retry");
            sparseArray.put(11, "text");
            sparseArray.put(12, "type");
            sparseArray.put(13, "url");
            sparseArray.put(14, "visibility");
            sparseArray.put(15, "vm");
            sparseArray.put(16, "width");
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final HashMap<String, Integer> f8126a = new HashMap<>(0);
    }

    @Override // androidx.coroutines.e
    public List<e> collectDependencies() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1723790658")) {
            return (List) iSurgeon.surgeon$dispatch("-1723790658", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList(10);
        arrayList.add(new androidx.coroutines.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.aliexpress.android.aesearch.DataBinderMapperImpl());
        arrayList.add(new com.aliexpress.module.account.DataBinderMapperImpl());
        arrayList.add(new com.aliexpress.module.detail.DataBinderMapperImpl());
        arrayList.add(new com.aliexpress.module.dispute.DataBinderMapperImpl());
        arrayList.add(new com.aliexpress.module.global.payment.DataBinderMapperImpl());
        arrayList.add(new com.aliexpress.module.placeorder.biz.DataBinderMapperImpl());
        arrayList.add(new com.aliexpress.module.placeorder.engine.DataBinderMapperImpl());
        arrayList.add(new com.aliexpress.module.wish.DataBinderMapperImpl());
        arrayList.add(new com.aliexpress.questionnaire.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.coroutines.e
    public String convertBrIdToString(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1705755023") ? (String) iSurgeon.surgeon$dispatch("1705755023", new Object[]{this, Integer.valueOf(i10)}) : a.f8125a.get(i10);
    }

    @Override // androidx.coroutines.e
    public ViewDataBinding getDataBinder(f fVar, View view, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1481518725")) {
            return (ViewDataBinding) iSurgeon.surgeon$dispatch("1481518725", new Object[]{this, fVar, view, Integer.valueOf(i10)});
        }
        if (INTERNAL_LAYOUT_ID_LOOKUP.get(i10) <= 0 || view.getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.coroutines.e
    public int getLayoutId(String str) {
        Integer num;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-695294466")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-695294466", new Object[]{this, str})).intValue();
        }
        if (str == null || (num = b.f8126a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.coroutines.e
    public ViewDataBinding getDataBinder(f fVar, View[] viewArr, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "101352918")) {
            return (ViewDataBinding) iSurgeon.surgeon$dispatch("101352918", new Object[]{this, fVar, viewArr, Integer.valueOf(i10)});
        }
        if (viewArr == null || viewArr.length == 0 || INTERNAL_LAYOUT_ID_LOOKUP.get(i10) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}
