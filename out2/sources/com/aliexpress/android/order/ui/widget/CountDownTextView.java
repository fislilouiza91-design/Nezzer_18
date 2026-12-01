package com.aliexpress.android.order.ui.widget;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.Spanned;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.text.MessageFormat;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000  2\u00020\u0001:\u0001!B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0015J\u001d\u0010\u001a\u001a\u00020\f2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001f\u0010\u001d¨\u0006\""}, d2 = {"Lcom/aliexpress/android/order/ui/widget/CountDownTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", InitSecurityBridge.BLANK_STRING, "mills", "Lkotlin/l;", "setEndTimeMills", "(J)V", "type", "setShowType", "(I)V", InitSecurityBridge.BLANK_STRING, AHEWrapperView.TEMPLATE, "setTextTemplate", "(Ljava/lang/String;)V", "pattern", "setDayPattern", "Lkotlin/Function0;", "listener", "setOnFinishListener", "(Lkv1/a;)V", "start", "()V", "stop", "onDetachedFromWindow", "Companion", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CountDownTextView extends AppCompatTextView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int DAY_OR_HHMMSS_SHOW_TYPE = 1;

    @NotNull
    public final Handler a;
    public long b;
    public int c;

    @Nullable
    public String d;

    @NotNull
    public String e;

    @Nullable
    public kv1.a<kotlin.l> f;
    public boolean g;

    @NotNull
    public final b h;

    public static final class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "635059105")) {
                iSurgeon.surgeon$dispatch("635059105", new Object[]{this});
                return;
            }
            CountDownTextView countDownTextView = CountDownTextView.this;
            if (countDownTextView.g) {
                long jCurrentTimeMillis = countDownTextView.b - System.currentTimeMillis();
                if (jCurrentTimeMillis > 0) {
                    CountDownTextView.access$updateDisplay(countDownTextView, jCurrentTimeMillis);
                    countDownTextView.a.postDelayed(this, 1000L);
                    return;
                }
                countDownTextView.g = false;
                CountDownTextView.access$updateDisplay(countDownTextView, 0L);
                kv1.a aVar = countDownTextView.f;
                if (aVar != null) {
                    aVar.invoke();
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CountDownTextView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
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
    public static final void access$updateDisplay(CountDownTextView countDownTextView, long j) {
        Object obj;
        countDownTextView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2009257650")) {
            iSurgeon.surgeon$dispatch("2009257650", new Object[]{countDownTextView, Long.valueOf(j)});
            return;
        }
        try {
            String strA = countDownTextView.a(j);
            String str = countDownTextView.d;
            if (str == null) {
                countDownTextView.setText(strA);
            } else if (kotlin.text.w.u(str, "{0}", false)) {
                String str2 = MessageFormat.format(kotlin.text.t.p(str, "'", "''"), "<b>" + strA + "</b>");
                kotlin.jvm.internal.i.e(str2, "fullText");
                countDownTextView.setText(countDownTextView.b(str2));
            } else {
                countDownTextView.setText(countDownTextView.b(str));
            }
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.service.utils.l.c("CountDownTextView", i.a.a(th2, new StringBuilder("updateDisplay failed: ")), new Object[0]);
        }
    }

    public final String a(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1845859597")) {
            return (String) iSurgeon.surgeon$dispatch("1845859597", new Object[]{this, Long.valueOf(j)});
        }
        if (j <= 0) {
            return "00 : 00 : 00";
        }
        long j2 = j / 1000;
        long j3 = j2 / 86400;
        if (j3 < 1 || this.c != 1) {
            return String.format(Locale.US, "%02d : %02d : %02d", Arrays.copyOf(new Object[]{Long.valueOf(j2 / 3600), Long.valueOf((j2 % 3600) / 60), Long.valueOf(j2 % 60)}, 3));
        }
        String str = MessageFormat.format(kotlin.text.t.p(this.e, "'", "''"), Integer.valueOf((int) (j3 + 1)));
        kotlin.jvm.internal.i.e(str, "{\n            // 天数格式：按 …\"), dayCountUp)\n        }");
        return str;
    }

    public final Spanned b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1205736752")) {
            return (Spanned) iSurgeon.surgeon$dispatch("-1205736752", new Object[]{this, str});
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Spanned spannedFromHtml = Html.fromHtml(str, 0);
            kotlin.jvm.internal.i.e(spannedFromHtml, "{\n            Html.fromH…ML_MODE_LEGACY)\n        }");
            return spannedFromHtml;
        }
        Spanned spannedFromHtml2 = Html.fromHtml(str);
        kotlin.jvm.internal.i.e(spannedFromHtml2, "{\n            Html.fromHtml(html)\n        }");
        return spannedFromHtml2;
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
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "904777748")) {
            iSurgeon.surgeon$dispatch("904777748", new Object[]{this});
        } else {
            stop();
            super/*android.widget.TextView*/.onDetachedFromWindow();
        }
    }

    public final void setDayPattern(@NotNull String pattern) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1824148767")) {
            iSurgeon.surgeon$dispatch("1824148767", new Object[]{this, pattern});
        } else {
            kotlin.jvm.internal.i.f(pattern, "pattern");
            this.e = pattern;
        }
    }

    public final void setEndTimeMills(long mills) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-478426006")) {
            iSurgeon.surgeon$dispatch("-478426006", new Object[]{this, Long.valueOf(mills)});
        } else {
            this.b = mills;
        }
    }

    public final void setOnFinishListener(@Nullable kv1.a<kotlin.l> listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "551303658")) {
            iSurgeon.surgeon$dispatch("551303658", new Object[]{this, listener});
        } else {
            this.f = listener;
        }
    }

    public final void setShowType(int type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-32219119")) {
            iSurgeon.surgeon$dispatch("-32219119", new Object[]{this, Integer.valueOf(type)});
        } else {
            this.c = type;
        }
    }

    public final void setTextTemplate(@Nullable String template) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1460456052")) {
            iSurgeon.surgeon$dispatch("-1460456052", new Object[]{this, template});
        } else {
            this.d = template;
        }
    }

    public final void start() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1300413687")) {
            iSurgeon.surgeon$dispatch("-1300413687", new Object[]{this});
            return;
        }
        stop();
        this.g = true;
        this.a.post(this.h);
    }

    public final void stop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "386489917")) {
            iSurgeon.surgeon$dispatch("386489917", new Object[]{this});
        } else {
            this.g = false;
            this.a.removeCallbacks(this.h);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CountDownTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public /* synthetic */ CountDownTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CountDownTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
        this.a = new Handler(Looper.getMainLooper());
        this.c = 1;
        this.e = "{0} days";
        this.h = new b();
    }
}
