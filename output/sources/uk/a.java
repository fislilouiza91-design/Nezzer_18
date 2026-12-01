package uk;

import android.content.Context;
import android.os.Bundle;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.alibaba.global.verifysdk.widget.ClickPreventableTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import lj.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f70703a = new a();

    /* JADX INFO: renamed from: uk.a$a, reason: collision with other inner class name */
    public interface InterfaceC0999a {
        void ARefUrlLinkClicked(@Nullable String str);
    }

    public static final class b extends LinkMovementMethod {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final C1000a f70704a = new C1000a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public static b f70705b;

        /* JADX INFO: renamed from: uk.a$b$a, reason: collision with other inner class name */
        public static final class C1000a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final MovementMethod a() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "673358807")) {
                    return (MovementMethod) iSurgeon.surgeon$dispatch("673358807", new Object[]{this});
                }
                if (b.f70705b == null) {
                    b.f70705b = new b();
                }
                return b.f70705b;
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
            if (InstrumentAPI.support(iSurgeon, "1365967829")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1365967829", new Object[]{this, widget, buffer, event})).booleanValue();
            }
            i.f(widget, "widget");
            i.f(buffer, "buffer");
            i.f(event, "event");
            int action = event.getAction();
            if (action == 0 || action == 1) {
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
                    if (action == 0) {
                        Selection.setSelection(buffer, buffer.getSpanStart(link[0]), buffer.getSpanEnd(link[0]));
                    } else if (action == 1) {
                        link[0].onClick(widget);
                    }
                    if (widget instanceof ClickPreventableTextView) {
                        ((ClickPreventableTextView) widget).mLinkHitFlag = true;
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
        @Nullable
        public final String f70706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final Context f70707b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final InterfaceC0999a f70708c;

        public c(@NotNull String str, @NotNull Context context, @Nullable InterfaceC0999a interfaceC0999a) {
            this.f70707b = context;
            this.f70706a = str;
            this.f70708c = interfaceC0999a;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View widget) {
            e eVar;
            String str = this.f70706a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1911540781")) {
                iSurgeon.surgeon$dispatch("1911540781", new Object[]{this, widget});
                return;
            }
            i.f(widget, "widget");
            Bundle bundle = new Bundle();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-508614607")) {
                iSurgeon2.surgeon$dispatch("-508614607", new Object[]{this, bundle});
            } else {
                Context context = this.f70707b;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-851065014")) {
                    iSurgeon3.surgeon$dispatch("-851065014", new Object[]{this, bundle});
                } else if (context != null && !TextUtils.isEmpty(str) && (eVar = sk.a.f68334a) != null) {
                    i.c(str);
                    eVar.a(context, str, bundle);
                }
            }
            InterfaceC0999a interfaceC0999a = this.f70708c;
            if (interfaceC0999a != null) {
                interfaceC0999a.ARefUrlLinkClicked(str);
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
    public static void a(TextView textView, InterfaceC0999a interfaceC0999a, int i12) {
        Object objM197constructorimpl;
        InterfaceC0999a interfaceC0999a2 = (i12 & 4) != 0 ? null : interfaceC0999a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "113267425")) {
            iSurgeon.surgeon$dispatch("113267425", new Object[]{f70703a, textView, false, interfaceC0999a2, false, false});
            return;
        }
        try {
            Context context = textView.getContext();
            if (context != null) {
                textView.setMovementMethod(b.f70704a.a());
                CharSequence text = textView.getText();
                if (text != null && (text instanceof Spannable)) {
                    int length = text.length();
                    URLSpan[] urlSpans = (URLSpan[]) ((Spannable) text).getSpans(0, length, URLSpan.class);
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
                    i.e(urlSpans, "urlSpans");
                    for (URLSpan uRLSpan : urlSpans) {
                        String url = uRLSpan.getURL();
                        i.e(url, "url.url");
                        spannableStringBuilder.setSpan(new c(url, context, interfaceC0999a2), ((Spannable) text).getSpanStart(uRLSpan), ((Spannable) text).getSpanEnd(uRLSpan), 33);
                    }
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
