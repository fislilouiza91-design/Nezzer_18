package com.aliexpress.app;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.databinding.f;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class DataBinderMapperImpl extends e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP = new SparseIntArray(0);

    public static class a {
        public static final SparseArray<String> a;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(11);
            a = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "height");
            sparseArray.put(2, "refundAndReturn");
            sparseArray.put(3, "refundOnly");
            sparseArray.put(4, "retry");
            sparseArray.put(5, AEDetailRichTextBannerItem.TYPE_TEXT);
            sparseArray.put(6, "type");
            sparseArray.put(7, DialogData.ActionBtn.ACTION_URL);
            sparseArray.put(8, "visibility");
            sparseArray.put(9, "vm");
            sparseArray.put(10, "width");
        }
    }

    public static class b {
        public static final HashMap<String, Integer> a = new HashMap<>(0);
    }

    public List<e> collectDependencies() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1573876579")) {
            return (List) iSurgeon.surgeon$dispatch("1573876579", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList(14);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.alibaba.aliexpresshd.DataBinderMapperImpl());
        arrayList.add(new com.aliexpress.android.aeaicart.DataBinderMapperImpl());
        arrayList.add(new com.aliexpress.android.aesearch.DataBinderMapperImpl());
        arrayList.add(new com.aliexpress.android.moduleaidetail.DataBinderMapperImpl());
        arrayList.add(new com.aliexpress.android.order.DataBinderMapperImpl());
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

    public String convertBrIdToString(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-571516214") ? (String) iSurgeon.surgeon$dispatch("-571516214", new Object[]{this, Integer.valueOf(i)}) : a.a.get(i);
    }

    public ViewDataBinding getDataBinder(f fVar, View view, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2059178176")) {
            return (ViewDataBinding) iSurgeon.surgeon$dispatch("-2059178176", new Object[]{this, fVar, view, Integer.valueOf(i)});
        }
        if (INTERNAL_LAYOUT_ID_LOOKUP.get(i) <= 0 || view.getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    public int getLayoutId(String str) {
        Integer num;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-212817351")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-212817351", new Object[]{this, str})).intValue();
        }
        if (str == null || (num = b.a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public ViewDataBinding getDataBinder(f fVar, View[] viewArr, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2008898683")) {
            return (ViewDataBinding) iSurgeon.surgeon$dispatch("2008898683", new Object[]{this, fVar, viewArr, Integer.valueOf(i)});
        }
        if (viewArr == null || viewArr.length == 0 || INTERNAL_LAYOUT_ID_LOOKUP.get(i) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}
