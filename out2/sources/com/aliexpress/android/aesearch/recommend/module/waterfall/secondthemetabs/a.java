package com.aliexpress.android.aesearch.recommend.module.waterfall.secondthemetabs;

import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.g;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends RecyclerView.Adapter<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final int e = Color.parseColor("#191919");
    public static final int f = Color.parseColor("#F00633");

    @NotNull
    public final SecondThemeTabBarView$adapter$1 a;

    @NotNull
    public List<cz.a> b = EmptyList.INSTANCE;

    @NotNull
    public final LinkedHashSet c = new LinkedHashSet();

    @Nullable
    public SecondThemeTabBarView.AnonymousClass1 d;

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.module.waterfall.secondthemetabs.a$a, reason: collision with other inner class name */
    public static final class C0043a extends RecyclerView.ItemDecoration {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a;

        public C0043a(int i) {
            this.a = i;
        }

        public final void getItemOffsets(@NotNull Rect rect, @NotNull View view, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.State state) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-175637157")) {
                iSurgeon.surgeon$dispatch("-175637157", new Object[]{this, rect, view, recyclerView, state});
                return;
            }
            i.f(rect, "outRect");
            i.f(view, "view");
            i.f(recyclerView, "parent");
            i.f(state, "state");
            if (recyclerView.getChildAdapterPosition(view) > 0) {
                int layoutDirection = recyclerView.getLayoutDirection();
                int i = this.a;
                if (layoutDirection == 1) {
                    rect.right = i;
                } else {
                    rect.left = i;
                }
            }
        }
    }

    public final class b extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final iy.a a;

        public b(@NotNull a aVar, View view) {
            super(view);
            this.a = new iy.a(view);
            view.setOnClickListener(new g(this, aVar, 1));
        }

        public static void S(b bVar, a aVar, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-900393487")) {
                iSurgeon.surgeon$dispatch("-900393487", new Object[]{bVar, aVar, view});
                return;
            }
            i.f(bVar, "this$0");
            int bindingAdapterPosition = bVar.getBindingAdapterPosition();
            if (bindingAdapterPosition != -1) {
                a.p(aVar, bindingAdapterPosition);
            }
        }

        public final void T(@NotNull cz.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-736348064")) {
                iSurgeon.surgeon$dispatch("-736348064", new Object[]{this, aVar});
                return;
            }
            i.f(aVar, AHEWrapperView.DATA);
            String strE = aVar.e();
            iy.a aVar2 = this.a;
            aVar2.q(2131366282, strE);
            TextView textView = (TextView) aVar2.b(2131366282);
            if (textView == null) {
                return;
            }
            if (aVar.d()) {
                textView.setBackgroundResource(2131231363);
                textView.setTextColor(a.f);
                textView.setTypeface(Typeface.DEFAULT_BOLD);
            } else {
                textView.setBackgroundResource(2131231362);
                textView.setTextColor(a.e);
                textView.setTypeface(Typeface.DEFAULT);
            }
        }
    }

    public a(@NotNull SecondThemeTabBarView$adapter$1 secondThemeTabBarView$adapter$1) {
        this.a = secondThemeTabBarView$adapter$1;
    }

    public static final void p(a aVar, int i) {
        ArrayList arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1463283662")) {
            iSurgeon.surgeon$dispatch("1463283662", new Object[]{aVar, Integer.valueOf(i)});
            return;
        }
        cz.a aVar2 = (cz.a) y.J(i, aVar.b);
        if (aVar2 == null || !aVar2.d()) {
            List<cz.a> list = aVar.b;
            ArrayList arrayList2 = new ArrayList(s.m(list));
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    r.l();
                    throw null;
                }
                arrayList2.add(cz.a.a((cz.a) obj, i2 == i));
                i2 = i3;
            }
            arrayList = arrayList2;
        } else {
            List<cz.a> list2 = aVar.b;
            arrayList = new ArrayList(s.m(list2));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(cz.a.a((cz.a) it.next(), false));
            }
        }
        aVar.b = arrayList;
        aVar.notifyDataSetChanged();
        aVar.a.invoke(Integer.valueOf(i));
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1969150") ? ((Integer) iSurgeon.surgeon$dispatch("-1969150", new Object[]{this})).intValue() : this.b.size();
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        SecondThemeTabBarView.AnonymousClass1 anonymousClass1;
        b bVar = (b) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "125872432")) {
            iSurgeon.surgeon$dispatch("125872432", new Object[]{this, bVar, Integer.valueOf(i)});
            return;
        }
        i.f(bVar, "holder");
        cz.a aVar = this.b.get(i);
        bVar.T(aVar);
        if (!this.c.add(aVar.c()) || (anonymousClass1 = this.d) == null) {
            return;
        }
        anonymousClass1.invoke(aVar, Integer.valueOf(i));
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-838698106")) {
            return (b) iSurgeon.surgeon$dispatch("-838698106", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        View viewB = c8.a.b(2131560592, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "view");
        return new b(this, viewB);
    }

    public final void q(@Nullable SecondThemeTabBarView.AnonymousClass1 anonymousClass1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-894920414")) {
            iSurgeon.surgeon$dispatch("-894920414", new Object[]{this, anonymousClass1});
        } else {
            this.d = anonymousClass1;
        }
    }

    public final void submitList(@NotNull List<cz.a> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1925768400")) {
            iSurgeon.surgeon$dispatch("-1925768400", new Object[]{this, list});
        } else {
            this.b = list;
            notifyDataSetChanged();
        }
    }
}
