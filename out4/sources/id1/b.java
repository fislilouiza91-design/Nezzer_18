package id1;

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
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.ext.ClickPreventableTextView;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    public interface a {
        void ARefUrlLinkClicked(@Nullable String str);
    }

    /* JADX INFO: renamed from: id1.b$b, reason: collision with other inner class name */
    public static final class C0086b extends LinkMovementMethod {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public static final a a = new a();

        @Nullable
        public static C0086b b;

        /* JADX INFO: renamed from: id1.b$b$a */
        public static final class a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final MovementMethod a() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "924923911")) {
                    return (MovementMethod) iSurgeon.surgeon$dispatch("924923911", new Object[]{this});
                }
                if (C0086b.b == null) {
                    C0086b.b = new C0086b();
                }
                return C0086b.b;
            }
        }

        @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
        public final boolean onTouchEvent(@NotNull TextView textView, @NotNull Spannable spannable, @NotNull MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1353050533")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1353050533", new Object[]{this, textView, spannable, motionEvent})).booleanValue();
            }
            i.f(textView, "widget");
            i.f(spannable, "buffer");
            i.f(motionEvent, "event");
            int action = motionEvent.getAction();
            if (action == 0 || action == 1) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                int totalPaddingLeft = x - textView.getTotalPaddingLeft();
                int totalPaddingTop = y - textView.getTotalPaddingTop();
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

        @Nullable
        public final String a;

        @Nullable
        public final Context b;
        public final boolean c;

        @Nullable
        public final a d;
        public final boolean e;

        public c(@NotNull String str, @NotNull Context context, boolean z, @Nullable a aVar, boolean z2) {
            this.b = context;
            this.a = str;
            this.c = z;
            this.d = aVar;
            this.e = z2;
        }

        public final void a(Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-532933535")) {
                iSurgeon.surgeon$dispatch("-532933535", new Object[]{this, bundle});
                return;
            }
            Context context = this.b;
            String str = this.a;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-593703046")) {
                iSurgeon2.surgeon$dispatch("-593703046", new Object[]{this, bundle});
            } else {
                if (context == null || TextUtils.isEmpty(str)) {
                    return;
                }
                f.a(context, bundle, str);
            }
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1887221853")) {
                iSurgeon.surgeon$dispatch("1887221853", new Object[]{this, view});
                return;
            }
            i.f(view, "widget");
            if (this.c) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("bypayss_url_whitelist_interception_4_aepay", true);
                a(bundle);
            } else {
                a(new Bundle());
            }
            a aVar = this.d;
            if (aVar != null) {
                aVar.ARefUrlLinkClicked(this.a);
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public final void updateDrawState(@NotNull TextPaint textPaint) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1224953734")) {
                iSurgeon.surgeon$dispatch("-1224953734", new Object[]{this, textPaint});
                return;
            }
            i.f(textPaint, "ds");
            super.updateDrawState(textPaint);
            if (this.e) {
                return;
            }
            textPaint.setUnderlineText(false);
        }
    }

    public static void a(TextView textView, a aVar, int i) {
        Object obj;
        a aVar2 = (i & 4) != 0 ? null : aVar;
        boolean z = (i & 32) != 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1300371339")) {
            iSurgeon.surgeon$dispatch("-1300371339", new Object[]{a, textView, false, aVar2, false, false, Boolean.valueOf(z)});
            return;
        }
        if (textView != null) {
            try {
                Context context = textView.getContext();
                if (context != null) {
                    textView.setMovementMethod(C0086b.a.a());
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
                            spannableStringBuilder.setSpan(new c(url, context, false, aVar2, z), ((Spannable) text).getSpanStart(uRLSpan), ((Spannable) text).getSpanEnd(uRLSpan), 33);
                        }
                        textView.setText(spannableStringBuilder);
                    }
                }
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Result.box-impl(obj);
        }
    }
}
