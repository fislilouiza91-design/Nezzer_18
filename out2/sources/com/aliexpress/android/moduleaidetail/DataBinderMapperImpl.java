package com.aliexpress.android.moduleaidetail;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.databinding.f;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import g50.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class DataBinderMapperImpl extends e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_MAIDETAILFRAGMENTINSTALLMENTPLAN = 1;
    private static final int LAYOUT_MAIDETAILINSTALLMENTPOPITEM = 2;

    public static class a {
        public static final SparseArray<String> a;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(2);
            a = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "vm");
        }
    }

    public static class b {
        public static final HashMap<String, Integer> a;

        static {
            HashMap<String, Integer> map = new HashMap<>(2);
            a = map;
            androidx.recyclerview.widget.a.b(2131559755, 2131559756, "layout/m_aidetail_fragment_installment_plan_0", "layout/m_aidetail_installment_pop_item_0", map);
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(2);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(2131559755, 1);
        sparseIntArray.put(2131559756, 2);
    }

    public List<e> collectDependencies() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-492081148")) {
            return (List) iSurgeon.surgeon$dispatch("-492081148", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        return arrayList;
    }

    public String convertBrIdToString(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-636809591") ? (String) iSurgeon.surgeon$dispatch("-636809591", new Object[]{this, Integer.valueOf(i)}) : a.a.get(i);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public ViewDataBinding getDataBinder(f fVar, View view, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-714931073")) {
            return (ViewDataBinding) iSurgeon.surgeon$dispatch("-714931073", new Object[]{this, fVar, view, Integer.valueOf(i)});
        }
        int i2 = INTERNAL_LAYOUT_ID_LOOKUP.get(i);
        if (i2 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            if (i2 == 1) {
                if ("layout/m_aidetail_fragment_installment_plan_0".equals(tag)) {
                    return new g50.b(fVar, view);
                }
                throw new IllegalArgumentException(com.alibaba.fastjson.serializer.a.c(tag, "The tag for m_aidetail_fragment_installment_plan is invalid. Received: "));
            }
            if (i2 == 2) {
                if (!"layout/m_aidetail_installment_pop_item_0".equals(tag)) {
                    throw new IllegalArgumentException(com.alibaba.fastjson.serializer.a.c(tag, "The tag for m_aidetail_installment_pop_item is invalid. Received: "));
                }
                Object[] objArrH = ViewDataBinding.h(fVar, view, 6, (ViewDataBinding.e) null, (SparseIntArray) null);
                d dVar = new d(fVar, view, (AppCompatTextView) objArrH[4], (AppCompatTextView) objArrH[2], (AppCompatTextView) objArrH[5], (AppCompatTextView) objArrH[3], (AppCompatTextView) objArrH[1]);
                dVar.y = -1L;
                dVar.s.setTag(null);
                dVar.t.setTag(null);
                dVar.u.setTag(null);
                ((LinearLayout) objArrH[0]).setTag(null);
                dVar.v.setTag(null);
                dVar.w.setTag(null);
                view.setTag(2131363043, dVar);
                dVar.f();
                return dVar;
            }
        }
        return null;
    }

    public int getLayoutId(String str) {
        Integer num;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-731935496")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-731935496", new Object[]{this, str})).intValue();
        }
        if (str == null || (num = b.a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public ViewDataBinding getDataBinder(f fVar, View[] viewArr, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "730885916")) {
            return (ViewDataBinding) iSurgeon.surgeon$dispatch("730885916", new Object[]{this, fVar, viewArr, Integer.valueOf(i)});
        }
        if (viewArr == null || viewArr.length == 0 || INTERNAL_LAYOUT_ID_LOOKUP.get(i) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}
