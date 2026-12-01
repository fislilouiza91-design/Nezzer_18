package com.aliexpress.module.cart.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@SourceDebugExtension({"SMAP\nVerticalItemsDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VerticalItemsDialog.kt\ncom/aliexpress/module/cart/widget/VerticalItemsDialog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n1864#2,2:181\n1866#2:184\n1#3:183\n*S KotlinDebug\n*F\n+ 1 VerticalItemsDialog.kt\ncom/aliexpress/module/cart/widget/VerticalItemsDialog\n*L\n100#1:181,2\n100#1:184\n*E\n"})
public class r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f29724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public List<a> f29725b = EmptyList.INSTANCE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final View f29726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public b f29727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final TransactionCommonDialog f29728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public be1.i f29729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final TextView f29730g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final EditText f29731h;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f29732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f29733b;

        public a(String str, String str2, int i12) {
            str2 = (i12 & 2) != 0 ? "#fd384f" : str2;
            this.f29732a = str;
            this.f29733b = str2;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1335713633") ? (String) iSurgeon.surgeon$dispatch("1335713633", new Object[]{this}) : this.f29733b;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-23123800") ? (String) iSurgeon.surgeon$dispatch("-23123800", new Object[]{this}) : this.f29732a;
        }
    }

    public interface b {
        void a(int i12, @NotNull a aVar);
    }

    public r(@NotNull Context context) {
        this.f29724a = context;
        View viewInflate = View.inflate(context, 2131560255, null);
        kotlin.jvm.internal.i.e(viewInflate, "inflate(context, R.layou…mmon_dialog_layout, null)");
        this.f29726c = viewInflate;
        View viewFindViewById = viewInflate.findViewById(2131367211);
        kotlin.jvm.internal.i.e(viewFindViewById, "mRootView.findViewById(R.id.tv_content)");
        TextView textView = (TextView) viewFindViewById;
        this.f29730g = textView;
        View viewFindViewById2 = viewInflate.findViewById(2131363950);
        kotlin.jvm.internal.i.e(viewFindViewById2, "mRootView.findViewById(R.id.input)");
        this.f29731h = (EditText) viewFindViewById2;
        TransactionCommonDialog transactionCommonDialog = new TransactionCommonDialog(context, viewInflate);
        this.f29728e = transactionCommonDialog;
        transactionCommonDialog.b();
        try {
            textView.setMaxHeight((int) (((double) com.aliexpress.service.utils.a.h(context)) * 0.6d));
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    public static void a(r rVar, int i12, a aVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1094063712")) {
            iSurgeon.surgeon$dispatch("1094063712", new Object[]{rVar, Integer.valueOf(i12), aVar, view});
            return;
        }
        b bVar = rVar.f29727d;
        if (bVar != null) {
            bVar.a(i12, aVar);
        }
        rVar.c();
    }

    public static void b(r this$0, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-60966793")) {
            iSurgeon.surgeon$dispatch("-60966793", new Object[]{this$0, view});
            return;
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        be1.i iVar = this$0.f29729f;
        if (iVar != null) {
            iVar.onClick(view);
        }
        this$0.c();
    }

    public static r k(r rVar, String str) {
        rVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "357460857")) {
            return (r) iSurgeon.surgeon$dispatch("357460857", new Object[]{rVar, str, null});
        }
        TextView textView = rVar.f29730g;
        if (str == null || str.length() == 0) {
            textView.setVisibility(8);
            return rVar;
        }
        textView.setText(str);
        return rVar;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "633782239")) {
            iSurgeon.surgeon$dispatch("633782239", new Object[]{this});
            return;
        }
        try {
            this.f29728e.a();
            h(this.f29731h);
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    @NotNull
    public final Context d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-71509344") ? (Context) iSurgeon.surgeon$dispatch("-71509344", new Object[]{this}) : this.f29724a;
    }

    @NotNull
    public final List<a> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "749201287") ? (List) iSurgeon.surgeon$dispatch("749201287", new Object[]{this}) : this.f29725b;
    }

    @Nullable
    public final b f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "597967747") ? (b) iSurgeon.surgeon$dispatch("597967747", new Object[]{this}) : this.f29727d;
    }

    @NotNull
    public final View g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2134482437") ? (View) iSurgeon.surgeon$dispatch("2134482437", new Object[]{this}) : this.f29726c;
    }

    public final void h(EditText editText) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-650453243")) {
            iSurgeon.surgeon$dispatch("-650453243", new Object[]{this, editText});
            return;
        }
        try {
            Object systemService = this.f29724a.getSystemService("input_method");
            kotlin.jvm.internal.i.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 0);
        } catch (Exception e12) {
            com.aliexpress.service.utils.l.d("", e12, new Object[0]);
        }
    }

    @NotNull
    public final r i(boolean z12) {
        int i12 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1677120928")) {
            return (r) iSurgeon.surgeon$dispatch("1677120928", new Object[]{this, Boolean.valueOf(z12)});
        }
        TextView textView = (TextView) this.f29726c.findViewById(2131367181);
        if (textView != null) {
            textView.setVisibility(z12 ? 0 : 8);
            textView.setOnClickListener(new bn0.q(this, i12));
        }
        return this;
    }

    @NotNull
    public final r j(@NotNull be1.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1799953787")) {
            return (r) iSurgeon.surgeon$dispatch("-1799953787", new Object[]{this, iVar});
        }
        this.f29729f = iVar;
        return this;
    }

    @NotNull
    public r l(@NotNull List<a> items, @Nullable b bVar) {
        Object objM197constructorimpl;
        final int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1206653434")) {
            return (r) iSurgeon.surgeon$dispatch("-1206653434", new Object[]{this, items, bVar});
        }
        kotlin.jvm.internal.i.f(items, "items");
        this.f29725b = items;
        this.f29727d = bVar;
        Context context = this.f29724a;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        for (Object obj : this.f29725b) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            final a aVar = (a) obj;
            int iB = (int) com.ahe.android.hybridengine.widget.o.b(context, 1, 280.0f);
            int iB2 = (int) com.ahe.android.hybridengine.widget.o.b(context, 1, 36.0f);
            int iB3 = (int) com.ahe.android.hybridengine.widget.o.b(context, 1, 10.0f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iB, iB2);
            layoutParams.topMargin = iB3;
            TextView textView = new TextView(context);
            textView.setText(aVar.b());
            textView.setGravity(17);
            textView.setBackgroundResource(2131233450);
            Drawable background = textView.getBackground();
            GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
            if (gradientDrawable != null) {
                try {
                    objM197constructorimpl = Result.m197constructorimpl(Integer.valueOf(Color.parseColor(aVar.a())));
                } catch (Throwable th2) {
                    objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
                }
                Integer numValueOf = Integer.valueOf(Color.parseColor("#fd384f"));
                if (Result.m203isFailureimpl(objM197constructorimpl)) {
                    objM197constructorimpl = numValueOf;
                }
                gradientDrawable.setColor(((Number) objM197constructorimpl).intValue());
            }
            if (Build.VERSION.SDK_INT >= 23) {
                textView.setTextAppearance(2131953169);
            } else {
                textView.setTextAppearance(textView.getContext(), 2131953169);
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.module.cart.widget.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    r.a(this.f29721a, i12, aVar, view);
                }
            });
            linearLayout.addView(textView, layoutParams);
            i12 = i13;
        }
        ((ViewGroup) this.f29726c.findViewById(2131364063)).addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        return this;
    }

    public final void m(@NotNull List<a> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1931773915")) {
            iSurgeon.surgeon$dispatch("-1931773915", new Object[]{this, list});
        } else {
            kotlin.jvm.internal.i.f(list, "<set-?>");
            this.f29725b = list;
        }
    }

    public final void n(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1206871141")) {
            iSurgeon.surgeon$dispatch("1206871141", new Object[]{this, bVar});
        } else {
            this.f29727d = bVar;
        }
    }

    @NotNull
    public r o(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-693588092")) {
            return (r) iSurgeon.surgeon$dispatch("-693588092", new Object[]{this, str});
        }
        ((TextView) this.f29726c.findViewById(2131368062)).setText(str);
        return this;
    }

    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-157018972")) {
            iSurgeon.surgeon$dispatch("-157018972", new Object[]{this});
            return;
        }
        try {
            this.f29728e.d();
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }
}
