package com.aliexpress.android.order.ui.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.ui.toolbar.OrderListToolbarManager$bindFilterClick$2$1;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h extends PopupWindow {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public OrderListToolbarManager$bindFilterClick$2$1 a;

    public static void a(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "100486383")) {
            iSurgeon.surgeon$dispatch("100486383", new Object[]{view});
        } else {
            view.setVisibility(0);
        }
    }

    public static void b(h hVar, TextView textView, Drawable drawable, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1667312269")) {
            iSurgeon.surgeon$dispatch("1667312269", new Object[]{hVar, textView, drawable, view});
            return;
        }
        kotlin.jvm.internal.i.f(hVar, "this$0");
        OrderListToolbarManager$bindFilterClick$2$1 orderListToolbarManager$bindFilterClick$2$1 = hVar.a;
        if (orderListToolbarManager$bindFilterClick$2$1 != null) {
            Object tag = view.getTag();
            orderListToolbarManager$bindFilterClick$2$1.invoke(tag != null ? tag.toString() : null);
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
        hVar.dismiss();
    }

    public static void c(h hVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2065303131")) {
            iSurgeon.surgeon$dispatch("-2065303131", new Object[]{hVar, view});
        } else {
            kotlin.jvm.internal.i.f(hVar, "this$0");
            hVar.dismiss();
        }
    }

    public static boolean d(View view, View view2, MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "274888443") ? ((Boolean) iSurgeon.surgeon$dispatch("274888443", new Object[]{view, view2, motionEvent})).booleanValue() : view.dispatchTouchEvent(motionEvent);
    }

    public final void e(@NotNull Context context, @NotNull final View view, @Nullable List<x70.n> list, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-38976813")) {
            iSurgeon.surgeon$dispatch("-38976813", new Object[]{this, context, view, list, str});
            return;
        }
        Object systemService = context.getSystemService("layout_inflater");
        kotlin.jvm.internal.i.d(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewInflate = ((LayoutInflater) systemService).inflate(2131558626, new LinearLayout(context));
        setContentView(viewInflate);
        kotlin.jvm.internal.i.e(viewInflate, "contentView");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1679223964")) {
            iSurgeon2.surgeon$dispatch("1679223964", new Object[]{this, view, viewInflate, list, str});
            return;
        }
        int height = view.getHeight();
        View viewFindViewById = viewInflate.findViewById(2131362069);
        viewFindViewById.getLayoutParams().height = height;
        viewFindViewById.setOnTouchListener(new View.OnTouchListener() { // from class: com.aliexpress.android.order.ui.widget.f
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return h.d(view, view2, motionEvent);
            }
        });
        final Drawable drawable = AppCompatResources.getDrawable(viewInflate.getContext(), 2131230900);
        int i = (int) (42 * com.alibaba.felin.core.popup.a.c(viewInflate).density);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(2131362016);
        if (list != null) {
            for (x70.n nVar : list) {
                final TextView textView = new TextView(linearLayout.getContext());
                textView.setTextSize(12.0f);
                textView.setGravity(16);
                textView.setTextColor(Color.parseColor(CssStyle.DEFAULT_TEXT_COLOR));
                textView.setText(nVar != null ? nVar.c() : null);
                textView.setTag(nVar != null ? nVar.a() : null);
                if (kotlin.jvm.internal.i.a(nVar != null ? nVar.a() : null, str) || (nVar != null && nVar.b())) {
                    textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
                }
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.order.ui.widget.g
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        h.b(this.a, textView, drawable, view2);
                    }
                });
                linearLayout.addView(textView, new LinearLayout.LayoutParams(-1, i));
                View view2 = new View(linearLayout.getContext());
                view2.setBackgroundColor(Color.parseColor("#E5E5E5"));
                linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
            }
        }
        View viewFindViewById2 = viewInflate.findViewById(2131362070);
        viewFindViewById2.postDelayed(new a9.e(viewFindViewById2, 3), 220L);
        viewFindViewById2.setOnClickListener(new com.alibaba.aliexpress.android.search.recommend.f(this, 1));
    }

    public final void f(@NotNull OrderListToolbarManager$bindFilterClick$2$1 orderListToolbarManager$bindFilterClick$2$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1233804290")) {
            iSurgeon.surgeon$dispatch("1233804290", new Object[]{this, orderListToolbarManager$bindFilterClick$2$1});
        } else {
            this.a = orderListToolbarManager$bindFilterClick$2$1;
        }
    }
}
