package com.alibaba.global.payment.ui.utils;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.global.payment.ui.viewholder2.PaymentCodeViewHolder$onBindData$1$1;
import com.alibaba.global.payment.ui.widgets.HtmlImageTextContainer;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class PaymentCodeHtmlHandler implements HtmlImageTextContainer.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f11335c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f11336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final PaymentCodeViewHolder$onBindData$1$1 f11337b;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/alibaba/global/payment/ui/utils/PaymentCodeHtmlHandler$PaymentCodeClickableSpan;", "Landroid/text/style/URLSpan;", CodeInputView.EMPTY_TEXT, "url", "<init>", "(Lcom/alibaba/global/payment/ui/utils/PaymentCodeHtmlHandler;Ljava/lang/String;)V", "Landroid/os/Parcel;", "src", "(Lcom/alibaba/global/payment/ui/utils/PaymentCodeHtmlHandler;Landroid/os/Parcel;)V", "Landroid/view/View;", "widget", "Lkotlin/l;", SearchEventType.BUS_CARD_ON_CLICK, "(Landroid/view/View;)V", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class PaymentCodeClickableSpan extends URLSpan {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public PaymentCodeClickableSpan(String str) {
            super(str);
        }

        @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
        public void onClick(@NotNull View widget) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-374012089")) {
                iSurgeon.surgeon$dispatch("-374012089", new Object[]{this, widget});
                return;
            }
            kotlin.jvm.internal.i.f(widget, "widget");
            String url = getURL();
            if (TextUtils.isEmpty(url)) {
                return;
            }
            Uri uri = Uri.parse(url);
            String string = Uri.parse(CodeInputView.EMPTY_TEXT).buildUpon().scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath()).build().toString();
            kotlin.jvm.internal.i.e(string, "parse(\"\").buildUpon().sc….path).build().toString()");
            a aVar = PaymentCodeHtmlHandler.f11335c;
            if (t.t(string, aVar.b(), false)) {
                String queryParameter = uri.getQueryParameter(aVar.a());
                if (TextUtils.isEmpty(queryParameter)) {
                    return;
                }
                Context contextB = PaymentCodeHtmlHandler.this.b();
                kotlin.jvm.internal.i.c(queryParameter);
                aVar.e(contextB, queryParameter, null);
                return;
            }
            if (t.t(string, aVar.d(), false)) {
                String queryParameter2 = uri.getQueryParameter(aVar.c());
                if (TextUtils.isEmpty(queryParameter2)) {
                    return;
                }
                kv1.l<String, kotlin.l> lVarC = PaymentCodeHtmlHandler.this.c();
                kotlin.jvm.internal.i.c(queryParameter2);
                lVarC.invoke(queryParameter2);
                return;
            }
            dp0.h hVar = yj.a.f17351e;
            if (hVar != null) {
                Context context = widget.getContext();
                kotlin.jvm.internal.i.e(context, "widget.context");
                rh.g.a(hVar, context, url, null, null, 16);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PaymentCodeClickableSpan(@NotNull PaymentCodeHtmlHandler paymentCodeHtmlHandler, Parcel parcel) {
            super(parcel);
            kotlin.jvm.internal.i.f(parcel, "src");
            PaymentCodeHtmlHandler.this = paymentCodeHtmlHandler;
        }
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1915104554") ? (String) iSurgeon.surgeon$dispatch("-1915104554", new Object[]{this}) : "text";
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1685714073") ? (String) iSurgeon.surgeon$dispatch("1685714073", new Object[]{this}) : "aecmd://buy/copy";
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "304920237") ? (String) iSurgeon.surgeon$dispatch("304920237", new Object[]{this}) : "url";
        }

        @NotNull
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1349163354") ? (String) iSurgeon.surgeon$dispatch("-1349163354", new Object[]{this}) : "aecmd://buy/boletoimage/save";
        }

        @JvmStatic
        public final void e(@Nullable Context context, @NotNull String str, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1530943547")) {
                iSurgeon.surgeon$dispatch("1530943547", new Object[]{this, context, str, str2});
                return;
            }
            if (TextUtils.isEmpty(str) || context == null) {
                return;
            }
            try {
                Object systemService = context.getSystemService("clipboard");
                kotlin.jvm.internal.i.d(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(null, str));
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            if (str2 == null) {
                StringBuilder sbA = androidx.appcompat.view.a.a("\n            ", str, "\n            ");
                sbA.append(context.getResources().getString(2131890743));
                sbA.append("\n            ");
                str2 = kotlin.text.p.b(sbA.toString());
            }
            Toast.makeText(context, str2, 0).show();
        }
    }

    public PaymentCodeHtmlHandler(@NotNull Context context, @NotNull PaymentCodeViewHolder$onBindData$1$1 paymentCodeViewHolder$onBindData$1$1) {
        kotlin.jvm.internal.i.f(context, "context");
        this.f11336a = context;
        this.f11337b = paymentCodeViewHolder$onBindData$1$1;
    }

    @Override // com.alibaba.global.payment.ui.widgets.HtmlImageTextContainer.b
    public final void a(@Nullable TextView textView) {
        URLSpan[] uRLSpanArr;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1325700050")) {
            iSurgeon.surgeon$dispatch("-1325700050", new Object[]{this, textView});
            return;
        }
        CharSequence text = textView != null ? textView.getText() : null;
        if (text == null || w.E(text)) {
            return;
        }
        if (textView != null) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        CharSequence text2 = textView != null ? textView.getText() : null;
        Spannable spannable = text2 instanceof Spannable ? (Spannable) text2 : null;
        if (spannable == null || (uRLSpanArr = (URLSpan[]) spannable.getSpans(0, textView.getText().length(), URLSpan.class)) == null || uRLSpanArr.length == 0) {
            return;
        }
        kotlin.jvm.internal.i.e(uRLSpanArr, "urlSpans");
        for (URLSpan uRLSpan : uRLSpanArr) {
            int spanStart = spannable.getSpanStart(uRLSpan);
            int spanEnd = spannable.getSpanEnd(uRLSpan);
            int spanFlags = spannable.getSpanFlags(uRLSpan);
            String url = uRLSpan.getURL();
            spannable.removeSpan(uRLSpan);
            spannable.setSpan(new PaymentCodeClickableSpan(url), spanStart, spanEnd, spanFlags);
        }
    }

    @NotNull
    public final Context b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1460082028") ? (Context) iSurgeon.surgeon$dispatch("-1460082028", new Object[]{this}) : this.f11336a;
    }

    @NotNull
    public final kv1.l<String, kotlin.l> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1677078275") ? (kv1.l) iSurgeon.surgeon$dispatch("1677078275", new Object[]{this}) : this.f11337b;
    }
}
