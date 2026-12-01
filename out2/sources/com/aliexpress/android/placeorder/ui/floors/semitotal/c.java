package com.aliexpress.android.placeorder.ui.floors.semitotal;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.ordertotal.ContentData;
import com.aliexpress.android.placeorder.types.ordertotal.DialogData;
import com.aliexpress.android.placeorder.types.ordertotal.DialogRow;
import com.aliexpress.android.placeorder.types.ordertotal.TitleData;
import com.aliexpress.android.placeorder.usecase.half.AnchorDecision;
import com.taobao.tao.log.TLog;
import java.util.List;
import kotlin.Result;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @Nullable
    public o80.e b;

    @Nullable
    public View c;

    @NotNull
    public final a d = new a();

    public static final class a implements View.OnAttachStateChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "366713342")) {
                iSurgeon.surgeon$dispatch("366713342", new Object[]{this, view});
            } else {
                kotlin.jvm.internal.i.f(view, "v");
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "347707131")) {
                iSurgeon.surgeon$dispatch("347707131", new Object[]{this, view});
                return;
            }
            kotlin.jvm.internal.i.f(view, "v");
            c cVar = c.this;
            if (com.aliexpress.android.placeorder.usecase.half.b.g(view == cVar.c, cVar.b != null)) {
                cVar.e();
            }
        }
    }

    public c(@NotNull Context context) {
        this.a = context;
    }

    public static void a(c cVar, DialogData dialogData, View view, View view2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1856742693")) {
            iSurgeon.surgeon$dispatch("1856742693", new Object[]{cVar, dialogData, view, view2});
            return;
        }
        kotlin.jvm.internal.i.f(cVar, "this$0");
        kotlin.jvm.internal.i.f(view, "$anchor");
        try {
            cVar.g(dialogData, view, view2);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static void b(c cVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1783215714")) {
            iSurgeon.surgeon$dispatch("1783215714", new Object[]{cVar, view});
        } else {
            kotlin.jvm.internal.i.f(cVar, "this$0");
            cVar.e();
        }
    }

    public final void c(TextView textView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1609816189")) {
            iSurgeon.surgeon$dispatch("-1609816189", new Object[]{this, textView, str});
        } else if (str == null || w.E(str)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(str);
        }
    }

    public final void d(View view, DialogRow dialogRow) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1850651847")) {
            iSurgeon.surgeon$dispatch("-1850651847", new Object[]{this, view, dialogRow});
            return;
        }
        TextView textView = (TextView) view.findViewById(2131367509);
        TextView textView2 = (TextView) view.findViewById(2131367504);
        textView.setText(com.aliexpress.android.placeorder.usecase.half.b.e(dialogRow));
        textView2.setText(com.aliexpress.android.placeorder.usecase.half.b.d(dialogRow));
        TitleData titleData = dialogRow.title;
        e.b(textView, com.aliexpress.android.placeorder.usecase.half.b.f(titleData != null ? titleData.style : null));
        ContentData contentData = dialogRow.content;
        e.b(textView2, com.aliexpress.android.placeorder.usecase.half.b.f(contentData != null ? contentData.style : null));
    }

    public final void e() {
        l lVar;
        l lVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1765452589")) {
            iSurgeon.surgeon$dispatch("-1765452589", new Object[]{this});
            return;
        }
        try {
            View view = this.c;
            if (view != null) {
                view.removeOnAttachStateChangeListener(this.d);
                lVar2 = l.a;
            } else {
                lVar2 = null;
            }
            Result.constructor-impl(lVar2);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        this.c = null;
        try {
            o80.e eVar = this.b;
            if (eVar != null) {
                eVar.e();
                lVar = l.a;
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
        this.b = null;
    }

    public final void f(@NotNull final DialogData dialogData, @NotNull final View view) {
        Object obj;
        final View view2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1101881409")) {
            ((Boolean) iSurgeon.surgeon$dispatch("1101881409", new Object[]{this, dialogData, view})).getClass();
            return;
        }
        kotlin.jvm.internal.i.f(view, "anchor");
        Context context = this.a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "185428588")) {
            view2 = (View) iSurgeon2.surgeon$dispatch("185428588", new Object[]{this, dialogData});
        } else {
            try {
                View viewInflate = LayoutInflater.from(context).inflate(2131559111, (ViewGroup) null);
                View viewFindViewById = viewInflate.findViewById(2131368062);
                kotlin.jvm.internal.i.e(viewFindViewById, "contentView.findViewById(R.id.tv_title)");
                c((TextView) viewFindViewById, dialogData.title);
                View viewFindViewById2 = viewInflate.findViewById(2131368059);
                kotlin.jvm.internal.i.e(viewFindViewById2, "contentView.findViewById(R.id.tv_tips)");
                c((TextView) viewFindViewById2, dialogData.tip);
                LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(2131364727);
                List<DialogRow> list = dialogData.content;
                List<DialogRow> list2 = list;
                if (list2 == null || list2.isEmpty()) {
                    linearLayout.setVisibility(8);
                } else {
                    linearLayout.setVisibility(0);
                    for (DialogRow dialogRow : list) {
                        View viewInflate2 = LayoutInflater.from(context).inflate(2131559595, (ViewGroup) linearLayout, false);
                        kotlin.jvm.internal.i.e(viewInflate2, "rowView");
                        kotlin.jvm.internal.i.e(dialogRow, "row");
                        d(viewInflate2, dialogRow);
                        linearLayout.addView(viewInflate2);
                    }
                }
                obj = Result.constructor-impl(viewInflate);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            view2 = (View) (Result.isFailure-impl(obj) ? null : obj);
        }
        if (view2 == null) {
            return;
        }
        view.post(new Runnable() { // from class: com.aliexpress.android.placeorder.ui.floors.semitotal.a
            @Override // java.lang.Runnable
            public final void run() {
                View view3 = view2;
                c.a(this.a, dialogData, view, view3);
            }
        });
    }

    public final void g(DialogData dialogData, View view, View view2) {
        Object obj;
        int iIntValue;
        l lVar;
        a aVar = this.d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1170518537")) {
            iSurgeon.surgeon$dispatch("1170518537", new Object[]{this, dialogData, view, view2});
            return;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        boolean zIsAttachedToWindow = view.isAttachedToWindow();
        int i = iArr[1];
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1957347144");
        Context context = this.a;
        if (zSupport) {
            iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("1957347144", new Object[]{this})).intValue();
        } else {
            try {
                int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
                obj = Result.constructor-impl(Integer.valueOf(identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = 0;
            }
            iIntValue = ((Number) obj).intValue();
        }
        if (com.aliexpress.android.placeorder.usecase.half.b.a(i, iIntValue, zIsAttachedToWindow) != AnchorDecision.SHOW) {
            try {
                TLog.logw("placeOrder", "SemiConsistencyDialog", "skip: attached=" + view.isAttachedToWindow() + " top=" + iArr[1]);
                Result.constructor-impl(l.a);
                return;
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
                return;
            }
        }
        o80.e eVar = new o80.e(context, view);
        view2.findViewById(2131364161).setOnClickListener(new b(this, 0));
        eVar.g(view2);
        eVar.h();
        this.b = eVar;
        View rootView = view.getRootView();
        View view3 = this.c;
        if (com.aliexpress.android.placeorder.usecase.half.b.h(view3 != null, view3 != rootView)) {
            try {
                View view4 = this.c;
                if (view4 != null) {
                    view4.removeOnAttachStateChangeListener(aVar);
                    lVar = l.a;
                } else {
                    lVar = null;
                }
                Result.constructor-impl(lVar);
            } catch (Throwable th3) {
                Result.constructor-impl(kotlin.g.a(th3));
            }
            try {
                rootView.addOnAttachStateChangeListener(aVar);
                Result.constructor-impl(l.a);
            } catch (Throwable th4) {
                Result.constructor-impl(kotlin.g.a(th4));
            }
            this.c = rootView;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "756914259")) {
            iSurgeon3.surgeon$dispatch("756914259", new Object[]{this, dialogData});
            return;
        }
        String strC = com.aliexpress.android.placeorder.usecase.half.b.c(dialogData);
        if (strC == null) {
            return;
        }
        try {
            ke.i.f("Page_PlaceOrder", strC, com.aliexpress.android.placeorder.usecase.half.b.b(dialogData));
            Result.constructor-impl(l.a);
        } catch (Throwable th5) {
            Result.constructor-impl(kotlin.g.a(th5));
        }
    }
}
