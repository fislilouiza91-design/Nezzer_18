package q01;

import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.shippingaddress.anc.k;
import com.aliexpress.module.shippingaddress.util.HtmlUtils;
import com.aliexpress.module.shippingaddress.view.dialog.AddrTransactionCommonDialog;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final View f66129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final AddrTransactionCommonDialog f66130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f66131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f66132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f66133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f66134f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f66135g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final FragmentActivity f66136h;

    public h(@NotNull FragmentActivity context) {
        i.f(context, "context");
        this.f66136h = context;
        View viewInflate = View.inflate(b(), c(), null);
        i.e(viewInflate, "View.inflate(context, getLayoutId(), null)");
        this.f66129a = viewInflate;
        AddrTransactionCommonDialog addrTransactionCommonDialog = new AddrTransactionCommonDialog(b(), viewInflate);
        this.f66130b = addrTransactionCommonDialog;
        addrTransactionCommonDialog.c(0.7f);
        addrTransactionCommonDialog.b();
        View viewFindViewById = viewInflate.findViewById(2131368062);
        i.e(viewFindViewById, "mRootView.findViewById(R.id.tv_title)");
        TextView textView = (TextView) viewFindViewById;
        this.f66131c = textView;
        View viewFindViewById2 = viewInflate.findViewById(2131367211);
        i.e(viewFindViewById2, "mRootView.findViewById(R.id.tv_content)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.f66132d = textView2;
        View viewFindViewById3 = viewInflate.findViewById(2131367121);
        i.e(viewFindViewById3, "mRootView.findViewById(R.id.tv_btn_top)");
        TextView textView3 = (TextView) viewFindViewById3;
        this.f66133e = textView3;
        View viewFindViewById4 = viewInflate.findViewById(2131367114);
        i.e(viewFindViewById4, "mRootView.findViewById(R.id.tv_btn_bottom)");
        TextView textView4 = (TextView) viewFindViewById4;
        this.f66135g = textView4;
        View viewFindViewById5 = viewInflate.findViewById(2131368059);
        i.e(viewFindViewById5, "mRootView.findViewById(R.id.tv_tips)");
        this.f66134f = (TextView) viewFindViewById5;
        textView.setVisibility(8);
        textView2.setVisibility(8);
        textView3.setVisibility(8);
        textView4.setVisibility(8);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1924029985")) {
            iSurgeon.surgeon$dispatch("1924029985", new Object[]{this});
        } else {
            this.f66130b.a();
        }
    }

    @NotNull
    public Context b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-286891234") ? (Context) iSurgeon.surgeon$dispatch("-286891234", new Object[]{this}) : this.f66136h;
    }

    public int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-60766045")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-60766045", new Object[]{this})).intValue();
        }
        return 2131560704;
    }

    @NotNull
    public final void d(@Nullable String str, @Nullable View.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "398040241")) {
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        TextView textView = this.f66135g;
        if (zIsEmpty) {
            textView.setVisibility(8);
            return;
        }
        textView.setText(str);
        textView.setVisibility(0);
        textView.setOnClickListener(onClickListener);
    }

    @NotNull
    public final void e(@Nullable String str, @Nullable k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "802509825")) {
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        TextView textView = this.f66134f;
        if (zIsEmpty) {
            textView.setVisibility(8);
            return;
        }
        textView.setText(str);
        textView.setVisibility(0);
        textView.setText(Html.fromHtml(str));
        HtmlUtils.a(textView, kVar, 24);
    }

    @NotNull
    public final void f(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "38574400")) {
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        TextView textView = this.f66132d;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setText(str != null ? com.aliexpress.htmlspannable.a.a(textView, str) : null);
            textView.setVisibility(0);
        }
    }

    @NotNull
    public final void g(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-755818943")) {
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        TextView textView = this.f66131c;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setText(str);
            textView.setVisibility(0);
        }
    }

    @NotNull
    public final void h(@Nullable String str, @Nullable View.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "488807235")) {
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        TextView textView = this.f66133e;
        if (zIsEmpty) {
            textView.setVisibility(8);
            return;
        }
        textView.setText(str);
        textView.setVisibility(0);
        textView.setOnClickListener(onClickListener);
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-757011038")) {
            iSurgeon.surgeon$dispatch("-757011038", new Object[]{this});
        } else {
            this.f66130b.d();
        }
    }
}
