package q01;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.shippingaddress.util.HtmlUtils;
import com.aliexpress.module.shippingaddress.view.dialog.AddrTransactionCommonDialog;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.r;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public Object f66116a = EmptyList.INSTANCE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final View f66117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public b f66118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final AddrTransactionCommonDialog f66119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Context f66120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f66121f;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f66122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f66123b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final JSONObject f66124c;

        public a(int i12, @Nullable String str, @Nullable JSONObject jSONObject) {
            this.f66122a = str;
            this.f66123b = i12;
            this.f66124c = jSONObject;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1214292024") ? ((Integer) iSurgeon.surgeon$dispatch("1214292024", new Object[]{this})).intValue() : this.f66123b;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "849768994") ? (String) iSurgeon.surgeon$dispatch("849768994", new Object[]{this}) : this.f66122a;
        }

        @Nullable
        public final JSONObject c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1722588241") ? (JSONObject) iSurgeon.surgeon$dispatch("-1722588241", new Object[]{this}) : this.f66124c;
        }
    }

    public interface b {
        void a(int i12, @NotNull a aVar);
    }

    public d(@NotNull Context context, @Nullable String str) {
        this.f66120e = context;
        this.f66121f = str;
        View viewInflate = View.inflate(context, 2131560639, null);
        i.e(viewInflate, "View.inflate(context, R.…s_dialog_container, null)");
        this.f66117b = viewInflate;
        AddrTransactionCommonDialog addrTransactionCommonDialog = new AddrTransactionCommonDialog(context, viewInflate);
        this.f66119d = addrTransactionCommonDialog;
        addrTransactionCommonDialog.b();
    }

    public static d i(d dVar, String str) {
        dVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1548157855")) {
            return (d) iSurgeon.surgeon$dispatch("1548157855", new Object[]{dVar, str, null});
        }
        TextView tv_content = (TextView) dVar.f66117b.findViewById(2131367211);
        i.e(tv_content, "tv_content");
        tv_content.setText(str);
        HtmlUtils.a(tv_content, null, 24);
        return dVar;
    }

    public final View a(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1810815249")) {
            return (View) iSurgeon.surgeon$dispatch("1810815249", new Object[]{this, str, str2});
        }
        View viewInflate = View.inflate(this.f66120e, 2131559963, null);
        TextView tvTitle = (TextView) viewInflate.findViewById(2131367027);
        TextView tvContent = (TextView) viewInflate.findViewById(2131367015);
        if (str == null || w.E(str)) {
            i.e(tvTitle, "tvTitle");
            tvTitle.setVisibility(8);
        } else {
            i.e(tvTitle, "tvTitle");
            tvTitle.setText(str);
        }
        if (str2 == null || w.E(str2)) {
            i.e(tvContent, "tvContent");
            tvContent.setVisibility(8);
        } else {
            i.e(tvContent, "tvContent");
            tvContent.setText(str2);
            tvContent.setVisibility(0);
        }
        return viewInflate;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-900144091")) {
            iSurgeon.surgeon$dispatch("-900144091", new Object[]{this});
            return;
        }
        try {
            this.f66119d.a();
            EditText editText = (EditText) this.f66117b.findViewById(2131363950);
            i.e(editText, "mRootView.input");
            h(editText);
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    @NotNull
    public final Context c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1243363994") ? (Context) iSurgeon.surgeon$dispatch("1243363994", new Object[]{this}) : this.f66120e;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List<q01.d$a>] */
    @NotNull
    public final List<a> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1107695617") ? (List) iSurgeon.surgeon$dispatch("1107695617", new Object[]{this}) : this.f66116a;
    }

    @Nullable
    public final b e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1188405906") ? (b) iSurgeon.surgeon$dispatch("-1188405906", new Object[]{this}) : this.f66118c;
    }

    @NotNull
    public final View f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-152302849") ? (View) iSurgeon.surgeon$dispatch("-152302849", new Object[]{this}) : this.f66117b;
    }

    public final int g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1238111813")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1238111813", new Object[]{this})).intValue();
        }
        return "us".equalsIgnoreCase(this.f66121f) ? 2131234055 : 2131230824;
    }

    public final void h(EditText editText) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1121133697")) {
            iSurgeon.surgeon$dispatch("-1121133697", new Object[]{this, editText});
            return;
        }
        try {
            Object systemService = this.f66120e.getSystemService("input_method");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            }
            ((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 0);
        } catch (Exception e12) {
            com.aliexpress.service.utils.l.d("", e12, new Object[0]);
        }
    }

    @NotNull
    public d j(@NotNull ArrayList items, @Nullable b bVar) {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "165189792")) {
            return (d) iSurgeon.surgeon$dispatch("165189792", new Object[]{this, items, bVar});
        }
        i.f(items, "items");
        this.f66116a = items;
        this.f66118c = bVar;
        Context context = this.f66120e;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        for (Object obj : (Iterable) this.f66116a) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                r.l();
                throw null;
            }
            a aVar = (a) obj;
            Resources resources = context.getResources();
            i.e(resources, "context.resources");
            int iApplyDimension = (int) TypedValue.applyDimension(1, 280.0f, resources.getDisplayMetrics());
            Resources resources2 = context.getResources();
            i.e(resources2, "context.resources");
            int iApplyDimension2 = (int) TypedValue.applyDimension(1, 36.0f, resources2.getDisplayMetrics());
            Resources resources3 = context.getResources();
            i.e(resources3, "context.resources");
            int iApplyDimension3 = (int) TypedValue.applyDimension(1, 10.0f, resources3.getDisplayMetrics());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iApplyDimension, iApplyDimension2);
            layoutParams.topMargin = iApplyDimension3;
            TextView textView = new TextView(context);
            textView.setText(aVar.b());
            textView.setGravity(17);
            textView.setBackgroundResource(aVar.a() == 1 ? g() : 2131230826);
            if (Build.VERSION.SDK_INT >= 23) {
                textView.setTextAppearance(aVar.a() == 1 ? 2131953174 : 2131953173);
            } else {
                textView.setTextAppearance(textView.getContext(), aVar.a() == 1 ? 2131953174 : 2131953173);
            }
            textView.setOnClickListener(new e(aVar, i12, this));
            l lVar = l.f58020a;
            linearLayout.addView(textView, layoutParams);
            i12 = i13;
        }
        ((FrameLayout) this.f66117b.findViewById(2131364063)).addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        return this;
    }

    public final void k(@NotNull ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "591615723")) {
            iSurgeon.surgeon$dispatch("591615723", new Object[]{this, arrayList});
        } else {
            i.f(arrayList, "<set-?>");
            this.f66116a = arrayList;
        }
    }

    public final void l(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1637079492")) {
            iSurgeon.surgeon$dispatch("1637079492", new Object[]{this, bVar});
        } else {
            this.f66118c = bVar;
        }
    }

    @NotNull
    public final void m(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-567670553")) {
            return;
        }
        View view = this.f66117b;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(2131361964);
        i.e(linearLayout, "mRootView.address_container");
        linearLayout.setVisibility(0);
        JSONObject jSONObject2 = jSONObject.getJSONObject("originalAddr");
        if (jSONObject2 != null) {
            ((LinearLayout) view.findViewById(2131361964)).addView(a(jSONObject2.getString("title"), jSONObject2.getString("addressInfo")));
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("suggestAddr");
        if (jSONObject3 != null) {
            ((LinearLayout) view.findViewById(2131361964)).addView(a(jSONObject3.getString("title"), jSONObject3.getString("addressInfo")));
        }
    }

    @NotNull
    public final d n(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1460946439")) {
            return (d) iSurgeon.surgeon$dispatch("-1460946439", new Object[]{this, str});
        }
        TextView textView = (TextView) this.f66117b.findViewById(2131368062);
        i.e(textView, "mRootView.tv_title");
        textView.setText(str);
        return this;
    }

    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1260403170")) {
            iSurgeon.surgeon$dispatch("-1260403170", new Object[]{this});
            return;
        }
        try {
            this.f66119d.d();
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }
}
