package com.aliexpress.w.library.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e<T extends RecyclerView.ViewHolder> extends PopupWindow {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View a;

    public e(@NotNull Context context, @NotNull RecyclerView.Adapter<T> adapter) {
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(adapter, "adapter");
        View viewInflate = LayoutInflater.from(context).inflate(2131560036, (ViewGroup) null, false);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(2131366150);
        kotlin.jvm.internal.i.e(recyclerViewFindViewById, "contentView.findViewById(R.id.rv_filter)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        View viewFindViewById = viewInflate.findViewById(2131368409);
        kotlin.jvm.internal.i.e(viewFindViewById, "contentView.findViewById(R.id.view_place_holder)");
        this.a = viewFindViewById;
        viewFindViewById.setOnClickListener(new com.aliexpress.anc.recyclerview.a(this, 3));
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        recyclerView.setAdapter(adapter);
        setOutsideTouchable(true);
        setFocusable(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
        setContentView(viewInflate);
        setFocusable(true);
    }

    public static void a(e eVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1115869551")) {
            iSurgeon.surgeon$dispatch("-1115869551", new Object[]{eVar, view});
        } else {
            kotlin.jvm.internal.i.f(eVar, "this$0");
            eVar.dismiss();
        }
    }

    @Override // android.widget.PopupWindow
    public final void showAsDropDown(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "285323118")) {
            iSurgeon.surgeon$dispatch("285323118", new Object[]{this, view});
            return;
        }
        if (Build.VERSION.SDK_INT == 24) {
            Rect rect = new Rect();
            if (view != null) {
                view.getGlobalVisibleRect(rect);
            }
            kotlin.jvm.internal.i.c(view);
            int i = view.getResources().getDisplayMetrics().heightPixels - rect.bottom;
            if (i > 0) {
                setHeight(i);
            }
        }
        super.showAsDropDown(view);
    }
}
