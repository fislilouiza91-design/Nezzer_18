package com.aliexpress.android.order.ui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListPopupWindow;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.types.OrderBottomActionButtonModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final j a = new j();

    public static final class a extends ArrayAdapter<String> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final List<OrderBottomActionButtonModel> a;

        public a(@NotNull Context context, @NotNull List<OrderBottomActionButtonModel> list) {
            kotlin.jvm.internal.i.f(list, "items");
            List<OrderBottomActionButtonModel> list2 = list;
            ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list2));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                String text = ((OrderBottomActionButtonModel) it.next()).getText();
                if (text == null) {
                    text = InitSecurityBridge.BLANK_STRING;
                }
                arrayList.add(text);
            }
            super(context, 2131558628, 2131362060, arrayList);
            this.a = list;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public final boolean areAllItemsEnabled() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1504755983")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1504755983", new Object[]{this})).booleanValue();
            }
            return false;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        @NotNull
        public final View getView(int i, @Nullable View view, @NotNull ViewGroup viewGroup) {
            CharSequence charSequenceA;
            String text;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1563116732")) {
                return (View) iSurgeon.surgeon$dispatch("-1563116732", new Object[]{this, Integer.valueOf(i), view, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            View view2 = super.getView(i, view, viewGroup);
            TextView textView = (TextView) view2.findViewById(2131362060);
            if (textView != null) {
                OrderBottomActionButtonModel orderBottomActionButtonModel = (OrderBottomActionButtonModel) kotlin.collections.y.J(i, this.a);
                if (orderBottomActionButtonModel == null || (text = orderBottomActionButtonModel.getText()) == null || (charSequenceA = com.aliexpress.htmlspannable.a.a(textView, text)) == null) {
                    charSequenceA = InitSecurityBridge.BLANK_STRING;
                }
                textView.setText(charSequenceA);
            }
            return view2;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public final boolean isEnabled(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "466888783")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("466888783", new Object[]{this, Integer.valueOf(i)})).booleanValue();
            }
            OrderBottomActionButtonModel orderBottomActionButtonModel = (OrderBottomActionButtonModel) kotlin.collections.y.J(i, this.a);
            return !(orderBottomActionButtonModel != null ? kotlin.jvm.internal.i.a(orderBottomActionButtonModel.getDisable(), Boolean.TRUE) : false);
        }
    }

    public static void a(ListPopupWindow listPopupWindow, com.aliexpress.android.order.viewmodel.j jVar, List list, AdapterView adapterView, View view, int i, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1719170374")) {
            iSurgeon.surgeon$dispatch("1719170374", new Object[]{listPopupWindow, jVar, list, adapterView, view, Integer.valueOf(i), Long.valueOf(j)});
            return;
        }
        kotlin.jvm.internal.i.f(jVar, "$vm");
        kotlin.jvm.internal.i.f(list, "$foldedBtns");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1799155928")) {
            iSurgeon2.surgeon$dispatch("1799155928", new Object[]{a, listPopupWindow, jVar, list, Integer.valueOf(i)});
            return;
        }
        OrderBottomActionButtonModel orderBottomActionButtonModel = (OrderBottomActionButtonModel) kotlin.collections.y.J(i, list);
        if (orderBottomActionButtonModel == null || kotlin.jvm.internal.i.a(orderBottomActionButtonModel.getDisable(), Boolean.TRUE)) {
            return;
        }
        jVar.Z0(orderBottomActionButtonModel);
        listPopupWindow.dismiss();
    }

    @NotNull
    public final void b(@NotNull Context context, @NotNull View view, @NotNull final com.aliexpress.android.order.viewmodel.j jVar, @NotNull final List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "870203823")) {
            return;
        }
        kotlin.jvm.internal.i.f(view, "anchor");
        kotlin.jvm.internal.i.f(jVar, "vm");
        kotlin.jvm.internal.i.f(list, "foldedBtns");
        final ListPopupWindow listPopupWindow = new ListPopupWindow(context);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1608655376")) {
            iSurgeon2.surgeon$dispatch("-1608655376", new Object[]{this, listPopupWindow, context, view});
        } else {
            listPopupWindow.setContentWidth(c(180, context));
            listPopupWindow.setVerticalOffset(c(-8, context));
            listPopupWindow.setDropDownGravity(48);
            listPopupWindow.setAnchorView(view);
            listPopupWindow.setModal(true);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1763855963")) {
            iSurgeon3.surgeon$dispatch("-1763855963", new Object[]{this, listPopupWindow, context});
        } else {
            Drawable drawable = AppCompatResources.getDrawable(context, 2131230903);
            if (drawable != null) {
                listPopupWindow.setBackgroundDrawable(drawable);
            }
        }
        listPopupWindow.setAdapter(new a(context, list));
        listPopupWindow.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.aliexpress.android.order.ui.widget.i
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view2, int i, long j) {
                j.a(listPopupWindow, jVar, list, adapterView, view2, i, j);
            }
        });
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1330759127")) {
            iSurgeon4.surgeon$dispatch("-1330759127", new Object[]{this, listPopupWindow, jVar});
        } else {
            listPopupWindow.show();
            jVar.d1();
        }
    }

    public final int c(int i, @NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2075141770") ? ((Integer) iSurgeon.surgeon$dispatch("-2075141770", new Object[]{this, context, Integer.valueOf(i)})).intValue() : (int) (i * context.getResources().getDisplayMetrics().density);
    }
}
