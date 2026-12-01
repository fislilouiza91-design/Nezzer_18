package com.aliexpress.module.shippingaddress.util;

import a9.f;
import android.content.Context;
import android.os.Bundle;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.shippingaddress.view.dialog.AddrClickPreventableTextView;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class HtmlUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final HtmlUtils f36310a = new HtmlUtils();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/module/shippingaddress/util/HtmlUtils$NoUnderlineSpan;", "Landroid/text/style/UnderlineSpan;", "<init>", "()V", "Landroid/text/TextPaint;", "ds", "Lkotlin/l;", "updateDrawState", "(Landroid/text/TextPaint;)V", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
    public static final class NoUnderlineSpan extends UnderlineSpan {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.text.style.UnderlineSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NotNull TextPaint ds2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-96201848")) {
                iSurgeon.surgeon$dispatch("-96201848", new Object[]{this, ds2});
            } else {
                i.f(ds2, "ds");
                ds2.setUnderlineText(false);
            }
        }
    }

    public interface a {
        void ARefUrlLinkClicked(@Nullable String str);
    }

    public static final class b extends LinkMovementMethod {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static b f36311a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f36312b = new a();

        public static final class a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final MovementMethod a() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-281042052")) {
                    return (MovementMethod) iSurgeon.surgeon$dispatch("-281042052", new Object[]{this});
                }
                if (b.f36311a == null) {
                    b.f36311a = new b();
                }
                return b.f36311a;
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
        public final boolean onTouchEvent(@NotNull TextView widget, @NotNull Spannable buffer, @NotNull MotionEvent event) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2106019728")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("2106019728", new Object[]{this, widget, buffer, event})).booleanValue();
            }
            i.f(widget, "widget");
            i.f(buffer, "buffer");
            i.f(event, "event");
            int action = event.getAction();
            if (action == 1 || action == 0) {
                int x12 = (int) event.getX();
                int y12 = (int) event.getY();
                int totalPaddingLeft = x12 - widget.getTotalPaddingLeft();
                int totalPaddingTop = y12 - widget.getTotalPaddingTop();
                int scrollX = widget.getScrollX() + totalPaddingLeft;
                int scrollY = widget.getScrollY() + totalPaddingTop;
                Layout layout = widget.getLayout();
                int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
                ClickableSpan[] link = (ClickableSpan[]) buffer.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                i.e(link, "link");
                if (!(link.length == 0)) {
                    if (action == 1) {
                        link[0].onClick(widget);
                    } else if (action == 0) {
                        Selection.setSelection(buffer, buffer.getSpanStart(link[0]), buffer.getSpanEnd(link[0]));
                    }
                    if (widget instanceof AddrClickPreventableTextView) {
                        ((AddrClickPreventableTextView) widget).mLinkHitFlag = true;
                    }
                    return true;
                }
                Selection.removeSelection(buffer);
            }
            return super.onTouchEvent(widget, buffer, event);
        }
    }

    public static final class c extends ClickableSpan {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f36313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Context f36314b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f36315c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final a f36316d;

        public c(@NotNull String str, @NotNull Context context, boolean z12, @Nullable a aVar) {
            this.f36314b = context;
            this.f36313a = str;
            this.f36315c = z12;
            this.f36316d = aVar;
        }

        public final void a(Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1448503722")) {
                iSurgeon.surgeon$dispatch("-1448503722", new Object[]{this, bundle});
                return;
            }
            Context context = this.f36314b;
            String str = this.f36313a;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-998488657")) {
                iSurgeon2.surgeon$dispatch("-998488657", new Object[]{this, bundle});
            } else {
                if (context == null || TextUtils.isEmpty(str)) {
                    return;
                }
                f.a(context, bundle, str);
            }
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View widget) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "971651666")) {
                iSurgeon.surgeon$dispatch("971651666", new Object[]{this, widget});
                return;
            }
            i.f(widget, "widget");
            if (this.f36315c) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("bypayss_url_whitelist_interception_4_aepay", true);
                a(bundle);
            } else {
                a(new Bundle());
            }
            a aVar = this.f36316d;
            if (aVar != null) {
                aVar.ARefUrlLinkClicked(this.f36313a);
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void a(TextView textView, a aVar, int i12) {
        Object objM197constructorimpl;
        a aVar2 = (i12 & 4) != 0 ? null : aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1068943133")) {
            iSurgeon.surgeon$dispatch("-1068943133", new Object[]{f36310a, textView, false, aVar2, false, false});
            return;
        }
        if (textView != null) {
            try {
                Context context = textView.getContext();
                if (context != null) {
                    textView.setMovementMethod(b.f36312b.a());
                    CharSequence text = textView.getText();
                    if (text != null && (text instanceof Spannable)) {
                        int length = text.length();
                        URLSpan[] uRLSpanArr = (URLSpan[]) ((Spannable) text).getSpans(0, length, URLSpan.class);
                        Object[] spans = ((Spannable) text).getSpans(0, length, ForegroundColorSpan.class);
                        i.e(spans, "sp.getSpans(0, end, Fore…undColorSpan::class.java)");
                        Object[] spans2 = ((Spannable) text).getSpans(0, length, StyleSpan.class);
                        i.e(spans2, "sp.getSpans(0, end, StyleSpan::class.java)");
                        StyleSpan[] styleSpanArr = (StyleSpan[]) spans2;
                        Object[] spans3 = ((Spannable) text).getSpans(0, length, RelativeSizeSpan.class);
                        i.e(spans3, "sp.getSpans(0, end, RelativeSizeSpan::class.java)");
                        RelativeSizeSpan[] relativeSizeSpanArr = (RelativeSizeSpan[]) spans3;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                        spannableStringBuilder.clearSpans();
                        for (ForegroundColorSpan foregroundColorSpan : (ForegroundColorSpan[]) spans) {
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(foregroundColorSpan.getForegroundColor()), ((Spannable) text).getSpanStart(foregroundColorSpan), ((Spannable) text).getSpanEnd(foregroundColorSpan), 33);
                        }
                        for (StyleSpan styleSpan : styleSpanArr) {
                            spannableStringBuilder.setSpan(new StyleSpan(styleSpan.getStyle()), ((Spannable) text).getSpanStart(styleSpan), ((Spannable) text).getSpanEnd(styleSpan), 33);
                        }
                        for (RelativeSizeSpan relativeSizeSpan : relativeSizeSpanArr) {
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(relativeSizeSpan.getSizeChange()), ((Spannable) text).getSpanStart(relativeSizeSpan), ((Spannable) text).getSpanEnd(relativeSizeSpan), 33);
                        }
                        for (URLSpan url : uRLSpanArr) {
                            i.e(url, "url");
                            String url2 = url.getURL();
                            i.e(url2, "url.url");
                            spannableStringBuilder.setSpan(new c(url2, context, false, aVar2), ((Spannable) text).getSpanStart(url), ((Spannable) text).getSpanEnd(url), 33);
                        }
                        spannableStringBuilder.setSpan(new NoUnderlineSpan(), 0, length, 17);
                        textView.setText(spannableStringBuilder);
                    }
                }
                objM197constructorimpl = Result.m197constructorimpl(l.f58020a);
            } catch (Throwable th2) {
                objM197constructorimpl = Result.m197constructorimpl(g.a(th2));
            }
            Result.m196boximpl(objM197constructorimpl);
        }
    }
}
