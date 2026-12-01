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
    public static final a f16534a = new a();

    /* JADX INFO: renamed from: uk.a$a, reason: collision with other inner class name */
    public interface InterfaceC0213a {
        void ARefUrlLinkClicked(@Nullable String str);
    }

    public static final class b extends LinkMovementMethod {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final C0214a f16535a = new C0214a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public static b f16536b;

        /* JADX INFO: renamed from: uk.a$b$a, reason: collision with other inner class name */
        public static final class C0214a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final MovementMethod a() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "673358807")) {
                    return (MovementMethod) iSurgeon.surgeon$dispatch("673358807", new Object[]{this});
                }
                if (b.f16536b == null) {
                    b.f16536b = new b();
                }
                return b.f16536b;
            }
        }

        @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
        public final boolean onTouchEvent(@NotNull TextView textView, @NotNull Spannable spannable, @NotNull MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1365967829")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1365967829", new Object[]{this, textView, spannable, motionEvent})).booleanValue();
            }
            i.f(textView, "widget");
            i.f(spannable, "buffer");
            i.f(motionEvent, "event");
            int action = motionEvent.getAction();
            if (action == 0 || action == 1) {
                int x10 = (int) motionEvent.getX();
                int y10 = (int) motionEvent.getY();
                int totalPaddingLeft = x10 - textView.getTotalPaddingLeft();
                int totalPaddingTop = y10 - textView.getTotalPaddingTop();
                int scrollX = textView.getScrollX() + totalPaddingLeft;
                int scrollY = textView.getScrollY() + totalPaddingTop;
                Layout layout = textView.getLayout();
                int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                i.e(clickableSpanArr, "link");
                if (!(clickableSpanArr.length == 0)) {
                    if (action == 0) {
                        Selection.setSelection(spannable, spannable.getSpanStart(clickableSpanArr[0]), spannable.getSpanEnd(clickableSpanArr[0]));
                    } else if (action == 1) {
                        clickableSpanArr[0].onClick(textView);
                    }
                    if (textView instanceof ClickPreventableTextView) {
                        ((ClickPreventableTextView) textView).mLinkHitFlag = true;
                    }
                    return true;
                }
                Selection.removeSelection(spannable);
            }
            return super.onTouchEvent(textView, spannable, motionEvent);
        }
    }

    public static final class c extends ClickableSpan {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f16537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final Context f16538b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final InterfaceC0213a f16539c;

        public c(@NotNull String str, @NotNull Context context, @Nullable InterfaceC0213a interfaceC0213a) {
            this.f16538b = context;
            this.f16537a = str;
            this.f16539c = interfaceC0213a;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View view) {
            e eVar;
            String str = this.f16537a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1911540781")) {
                iSurgeon.surgeon$dispatch("1911540781", new Object[]{this, view});
                return;
            }
            i.f(view, "widget");
            Bundle bundle = new Bundle();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-508614607")) {
                iSurgeon2.surgeon$dispatch("-508614607", new Object[]{this, bundle});
            } else {
                Context context = this.f16538b;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-851065014")) {
                    iSurgeon3.surgeon$dispatch("-851065014", new Object[]{this, bundle});
                } else if (context != null && !TextUtils.isEmpty(str) && (eVar = sk.a.f15915a) != null) {
                    i.c(str);
                    eVar.a(context, str, bundle);
                }
            }
            InterfaceC0213a interfaceC0213a = this.f16539c;
            if (interfaceC0213a != null) {
                interfaceC0213a.ARefUrlLinkClicked(str);
            }
        }
    }

    public static void a(TextView textView, InterfaceC0213a interfaceC0213a, int i10) {
        Object obj;
        InterfaceC0213a interfaceC0213a2 = (i10 & 4) != 0 ? null : interfaceC0213a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "113267425")) {
            iSurgeon.surgeon$dispatch("113267425", new Object[]{f16534a, textView, false, interfaceC0213a2, false, false});
            return;
        }
        try {
            Context context = textView.getContext();
            if (context != null) {
                textView.setMovementMethod(b.f16535a.a());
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
                    i.e(uRLSpanArr, "urlSpans");
                    for (URLSpan uRLSpan : uRLSpanArr) {
                        String url = uRLSpan.getURL();
                        i.e(url, "url.url");
                        spannableStringBuilder.setSpan(new c(url, context, interfaceC0213a2), ((Spannable) text).getSpanStart(uRLSpan), ((Spannable) text).getSpanEnd(uRLSpan), 33);
                    }
                    textView.setText(spannableStringBuilder);
                }
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        Result.box-impl(obj);
    }
}
