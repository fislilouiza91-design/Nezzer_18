package d90;

import android.content.Context;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StyleRes;
import com.ahe.android.hybridengine.widget.o;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.j;
import com.aliexpress.android.placeorder.ui.popup.compliance.HtmlNavUtils;
import com.aliexpress.android.placeorder.ui.widget.dialog.TransactionCommonDialog;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.r;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f51111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public List<a> f51112b = EmptyList.INSTANCE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final View f51113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public b f51114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final TransactionCommonDialog f51115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final TextView f51116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final FrameLayout f51117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final TextView f51118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final TextView f51119i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final TextView f51120j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final ViewGroup f51121k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final EditText f51122l;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f51123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f51124b;

        public a(@Nullable String str, int i12) {
            this.f51123a = str;
            this.f51124b = i12;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1314798070") ? (String) iSurgeon.surgeon$dispatch("1314798070", new Object[]{this}) : this.f51123a;
        }

        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1076008816") ? ((Boolean) iSurgeon.surgeon$dispatch("-1076008816", new Object[]{this})).booleanValue() : true ^ c();
        }

        public final boolean c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "269546068")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("269546068", new Object[]{this})).booleanValue();
            }
            return this.f51124b == 1;
        }
    }

    public interface b {
        void a(int i12, @NotNull a aVar);
    }

    public e(@NotNull Context context) {
        this.f51111a = context;
        View viewInflate = View.inflate(context, 2131559495, null);
        i.e(viewInflate, "inflate(context, R.layou…s_dialog_container, null)");
        this.f51113c = viewInflate;
        View viewFindViewById = viewInflate.findViewById(2131368062);
        i.e(viewFindViewById, "mRootView.findViewById(R.id.tv_title)");
        this.f51116f = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(2131363027);
        i.e(viewFindViewById2, "mRootView.findViewById(R.id.custom_view)");
        this.f51117g = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(2131367211);
        i.e(viewFindViewById3, "mRootView.findViewById(R.id.tv_content)");
        this.f51118h = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(2131367111);
        i.e(viewFindViewById4, "mRootView.findViewById(R.id.tv_btm_tip)");
        this.f51119i = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(2131367179);
        i.e(viewFindViewById5, "mRootView.findViewById(R.id.tv_close)");
        this.f51120j = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(2131364063);
        i.e(viewFindViewById6, "mRootView.findViewById(R.id.items_container)");
        this.f51121k = (ViewGroup) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(2131363950);
        i.e(viewFindViewById7, "mRootView.findViewById(R.id.input)");
        this.f51122l = (EditText) viewFindViewById7;
        TransactionCommonDialog transactionCommonDialog = new TransactionCommonDialog(context, viewInflate);
        this.f51115e = transactionCommonDialog;
        transactionCommonDialog.b();
        p(this, false, 3);
    }

    public static void a(e this$0, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1830946668")) {
            iSurgeon.surgeon$dispatch("-1830946668", new Object[]{null, this$0, view});
        } else {
            i.f(this$0, "this$0");
            this$0.c();
        }
    }

    public static void b(e eVar, int i12, a aVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-417423831")) {
            iSurgeon.surgeon$dispatch("-417423831", new Object[]{eVar, Integer.valueOf(i12), aVar, view});
            return;
        }
        b bVar = eVar.f51114d;
        if (bVar != null) {
            bVar.a(i12, aVar);
        }
        eVar.c();
    }

    public static /* synthetic */ e p(e eVar, boolean z12, int i12) {
        if ((i12 & 1) != 0) {
            z12 = true;
        }
        return eVar.o(z12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static e q(e eVar, String str, l lVar, int i12, int i13) {
        if ((i13 & 2) != 0) {
            lVar = null;
        }
        if ((i13 & 4) != 0) {
            i12 = 8388611;
        }
        eVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-772837578")) {
            return (e) iSurgeon.surgeon$dispatch("-772837578", new Object[]{eVar, str, lVar, Integer.valueOf(i12)});
        }
        TextView textView = eVar.f51118h;
        if (str == null || w.E(str)) {
            textView.setVisibility(8);
            return eVar;
        }
        textView.setVisibility(0);
        textView.setText(com.aliexpress.htmlspannable.a.a(textView, str));
        textView.setGravity(i12);
        if (lVar != null) {
            HtmlNavUtils.f24665a.b(textView, lVar);
        }
        return eVar;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1031681071")) {
            iSurgeon.surgeon$dispatch("-1031681071", new Object[]{this});
            return;
        }
        try {
            this.f51115e.a();
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(g.a(th2));
        }
    }

    @NotNull
    public final Context d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-485759122") ? (Context) iSurgeon.surgeon$dispatch("-485759122", new Object[]{this}) : this.f51111a;
    }

    @NotNull
    public final String e() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-72718459")) {
            return (String) iSurgeon.surgeon$dispatch("-72718459", new Object[]{this});
        }
        Editable text = this.f51122l.getText();
        return (text == null || (string = text.toString()) == null) ? "" : string;
    }

    @NotNull
    public final ViewGroup f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-535909519") ? (ViewGroup) iSurgeon.surgeon$dispatch("-535909519", new Object[]{this}) : this.f51121k;
    }

    @NotNull
    public final List<a> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1407974869") ? (List) iSurgeon.surgeon$dispatch("1407974869", new Object[]{this}) : this.f51112b;
    }

    @Nullable
    public final b h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1607859141") ? (b) iSurgeon.surgeon$dispatch("-1607859141", new Object[]{this}) : this.f51114d;
    }

    @NotNull
    public final View i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "180044243") ? (View) iSurgeon.surgeon$dispatch("180044243", new Object[]{this}) : this.f51113c;
    }

    @DrawableRes
    public final int j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-867705801")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-867705801", new Object[]{this})).intValue();
        }
        return 2131234382;
    }

    @StyleRes
    public final int k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "999578697")) {
            return ((Integer) iSurgeon.surgeon$dispatch("999578697", new Object[]{this})).intValue();
        }
        return 2131953211;
    }

    @DrawableRes
    public final int l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-574618373")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-574618373", new Object[]{this})).intValue();
        }
        return 2131233654;
    }

    @StyleRes
    public final int m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-811244531")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-811244531", new Object[]{this})).intValue();
        }
        return 2131953212;
    }

    @NotNull
    public final e n(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1654693372")) {
            return (e) iSurgeon.surgeon$dispatch("1654693372", new Object[]{this, Boolean.valueOf(z12)});
        }
        this.f51122l.setVisibility(z12 ? 0 : 8);
        return this;
    }

    @NotNull
    public final e o(boolean z12) {
        int i12 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "752562518")) {
            return (e) iSurgeon.surgeon$dispatch("752562518", new Object[]{this, Boolean.valueOf(z12), null});
        }
        int i13 = z12 ? 0 : 8;
        TextView textView = this.f51120j;
        textView.setVisibility(i13);
        if (z12) {
            textView.setOnClickListener(new j(this, i12));
        }
        return this;
    }

    @NotNull
    public final void r(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1067779806")) {
            return;
        }
        FrameLayout frameLayout = this.f51117g;
        frameLayout.setVisibility(0);
        frameLayout.addView(viewGroup);
    }

    @NotNull
    public final void s(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "132977401")) {
        } else {
            this.f51115e.d(i12);
        }
    }

    @NotNull
    public e t(@NotNull List<a> items, @Nullable b bVar) {
        final int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1641975924")) {
            return (e) iSurgeon.surgeon$dispatch("-1641975924", new Object[]{this, items, bVar});
        }
        i.f(items, "items");
        this.f51112b = items;
        this.f51114d = bVar;
        Context context = this.f51111a;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        for (Object obj : this.f51112b) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                r.l();
                throw null;
            }
            final a aVar = (a) obj;
            int iB = (int) o.b(context, 1, 280.0f);
            int iB2 = (int) o.b(context, 1, 36.0f);
            int iB3 = (int) o.b(context, 1, 10.0f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iB, iB2);
            if (i12 > 0) {
                layoutParams.topMargin = iB3;
            }
            TextView textView = new TextView(context);
            textView.setText(aVar.a());
            textView.setGravity(17);
            textView.setBackgroundResource(aVar.c() ? l() : j());
            int iM = aVar.c() ? m() : k();
            if (Build.VERSION.SDK_INT >= 23) {
                textView.setTextAppearance(iM);
            } else {
                textView.setTextAppearance(textView.getContext(), iM);
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: d90.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    e.b(this.f51108a, i12, aVar, view);
                }
            });
            linearLayout.addView(textView, layoutParams);
            i12 = i13;
        }
        this.f51121k.addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        return this;
    }

    public final void u(@NotNull List<a> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1310337943")) {
            iSurgeon.surgeon$dispatch("1310337943", new Object[]{this, list});
        } else {
            i.f(list, "<set-?>");
            this.f51112b = list;
        }
    }

    public final void v(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1247910217")) {
            iSurgeon.surgeon$dispatch("-1247910217", new Object[]{this, bVar});
        } else {
            this.f51114d = bVar;
        }
    }

    @NotNull
    public final void w(@NotNull String url) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1779221848")) {
            return;
        }
        i.f(url, "url");
        RemoteImageView remoteImageView = (RemoteImageView) this.f51113c.findViewById(2131365811);
        if (remoteImageView != null) {
            remoteImageView.setVisibility(0);
            remoteImageView.load(url);
        }
    }

    @NotNull
    public final e x(@Nullable String str, @Nullable l<? super String, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1207864405")) {
            return (e) iSurgeon.surgeon$dispatch("-1207864405", new Object[]{this, str, lVar});
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        TextView textView = this.f51119i;
        if (zIsEmpty) {
            textView.setVisibility(8);
            return this;
        }
        textView.setText(str != null ? com.aliexpress.htmlspannable.a.a(textView, str) : null);
        if (lVar != null) {
            HtmlNavUtils.f24665a.b(textView, lVar);
        }
        textView.setVisibility(0);
        return this;
    }

    @NotNull
    public final e y(int i12, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1976729841")) {
            return (e) iSurgeon.surgeon$dispatch("1976729841", new Object[]{this, str, Integer.valueOf(i12)});
        }
        TextView textView = this.f51116f;
        textView.setText(str != null ? com.aliexpress.htmlspannable.a.a(textView, str) : null);
        textView.setGravity(i12);
        return this;
    }

    public final void z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-401875470")) {
            iSurgeon.surgeon$dispatch("-401875470", new Object[]{this});
            return;
        }
        try {
            this.f51115e.e();
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(g.a(th2));
        }
    }
}
