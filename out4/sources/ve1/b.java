package ve1;

import android.content.Context;
import android.os.Build;
import android.taobao.windvane.webview.c;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.n;
import com.ahe.android.hybridengine.widget.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.dialog.TransactionCommonDialog;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.r;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nVerticalItemsDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VerticalItemsDialog.kt\ncom/aliexpress/w/library/widget/dialog/VerticalItemsDialog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,167:1\n1864#2,3:168\n*S KotlinDebug\n*F\n+ 1 VerticalItemsDialog.kt\ncom/aliexpress/w/library/widget/dialog/VerticalItemsDialog\n*L\n76#1:168,3\n*E\n"})
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @NotNull
    public List<a> b = EmptyList.INSTANCE;

    @NotNull
    public final View c;

    @Nullable
    public com.aliexpress.w.library.page.home.fragment2.a d;

    @NotNull
    public final TransactionCommonDialog e;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a;
        public final int b;

        public a(@Nullable String str, int i) {
            this.a = str;
            this.b = i;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1404919212") ? ((Integer) iSurgeon.surgeon$dispatch("1404919212", new Object[]{this})).intValue() : this.b;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1865037010") ? (String) iSurgeon.surgeon$dispatch("-1865037010", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1540504619")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1540504619", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (i.a(this.a, aVar.a) && this.b == aVar.b) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-685899380")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-685899380", new Object[]{this})).intValue();
            }
            String str = this.a;
            return ((str != null ? str.hashCode() : 0) * 31) + this.b;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "600673272")) {
                return (String) iSurgeon.surgeon$dispatch("600673272", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("ActionItem(title=");
            sb.append(this.a);
            sb.append(", style=");
            return c.a(sb, this.b, ')');
        }
    }

    public b(@NotNull Context context) {
        this.a = context;
        View viewInflate = View.inflate(context, 2131560037, null);
        i.e(viewInflate, "inflate(context, R.layou…w_dialog_container, null)");
        this.c = viewInflate;
        TransactionCommonDialog transactionCommonDialog = new TransactionCommonDialog(context, viewInflate);
        this.e = transactionCommonDialog;
        transactionCommonDialog.b();
    }

    public static void a(b bVar, int i, a aVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1275874537")) {
            iSurgeon.surgeon$dispatch("1275874537", new Object[]{bVar, Integer.valueOf(i), aVar, view});
            return;
        }
        i.f(bVar, "this$0");
        com.aliexpress.w.library.page.home.fragment2.a aVar2 = bVar.d;
        if (aVar2 != null) {
            aVar2.a(i, aVar);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-798019687")) {
            iSurgeon2.surgeon$dispatch("-798019687", new Object[]{bVar});
            return;
        }
        try {
            bVar.e.a();
            View viewFindViewById = bVar.c.findViewById(2131363950);
            i.e(viewFindViewById, "mRootView.findViewById(R.id.input)");
            bVar.b((EditText) viewFindViewById);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public static b c(b bVar, String str) {
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-578705958")) {
            return (b) iSurgeon.surgeon$dispatch("-578705958", new Object[]{bVar, str, null});
        }
        TextView textView = (TextView) bVar.c.findViewById(2131367211);
        textView.setText(str);
        id1.b.a(textView, null, 56);
        return bVar;
    }

    public final void b(EditText editText) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1387318923")) {
            iSurgeon.surgeon$dispatch("1387318923", new Object[]{this, editText});
            return;
        }
        try {
            Object systemService = this.a.getSystemService("input_method");
            i.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 0);
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d("", e, new Object[0]);
        }
    }

    @NotNull
    public final void d(@NotNull List list, @Nullable com.aliexpress.w.library.page.home.fragment2.a aVar) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1719321354")) {
            return;
        }
        i.f(list, FirebaseAnalytics.Param.ITEMS);
        this.b = list;
        this.d = aVar;
        Context context = this.a;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        for (Object obj : this.b) {
            int i2 = i + 1;
            if (i < 0) {
                r.l();
                throw null;
            }
            final a aVar2 = (a) obj;
            int iB = (int) o.b(context, 1, 280.0f);
            int iB2 = (int) o.b(context, 1, 36.0f);
            int iB3 = (int) o.b(context, 1, 10.0f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iB, iB2);
            layoutParams.topMargin = iB3;
            TextView textView = new TextView(context);
            textView.setText(aVar2.b());
            textView.setGravity(17);
            textView.setBackgroundResource(aVar2.a() == 1 ? 2131233071 : 2131233073);
            if (Build.VERSION.SDK_INT >= 23) {
                n.b(textView, aVar2.a() == 1 ? 2131951690 : 2131951689);
            } else {
                textView.setTextAppearance(textView.getContext(), aVar2.a() == 1 ? 2131951690 : 2131951689);
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: ve1.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.a(this.a, i, aVar2, view);
                }
            });
            linearLayout.addView(textView, layoutParams);
            i = i2;
        }
        ((FrameLayout) this.c.findViewById(2131364063)).addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
    }

    @NotNull
    public final b e(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-374327025")) {
            return (b) iSurgeon.surgeon$dispatch("-374327025", new Object[]{this, str});
        }
        ((TextView) this.c.findViewById(2131368062)).setText(str);
        return this;
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "290869034")) {
            iSurgeon.surgeon$dispatch("290869034", new Object[]{this});
            return;
        }
        try {
            this.e.c();
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
