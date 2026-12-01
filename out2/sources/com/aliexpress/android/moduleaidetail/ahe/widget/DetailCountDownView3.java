package com.aliexpress.android.moduleaidetail.ahe.widget;

import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.credentials.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.moduleaidetail.ahe.widget.DetailCountDownView3;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.google.android.flexbox.FlexboxLayout;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pm0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u001eB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJO\u0010\u0018\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\b\b\u0003\u0010\u0012\u001a\u00020\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0003\u0010\u0012\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u0018\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001c\u001a\u00020\u000e2\b\b\u0003\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ahe/widget/DetailCountDownView3;", "Lcom/google/android/flexbox/FlexboxLayout;", "Landroid/content/Context;", "ctx", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "style", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", InitSecurityBridge.BLANK_STRING, "label", InitSecurityBridge.BLANK_STRING, "start", "end", "now", "textColor", InitSecurityBridge.BLANK_STRING, "showCountDown", InitSecurityBridge.BLANK_STRING, "textSize", "Lkotlin/l;", "startCountDown", "(Ljava/lang/String;JJJILjava/lang/Boolean;F)V", "showFormatTimeAlways", "(JILjava/lang/String;)V", "remainTime", "(Ljava/lang/String;JI)V", "a", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DetailCountDownView3 extends FlexboxLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final AppCompatTextView q;
    public final AppCompatTextView r;

    @Nullable
    public a s;

    public static final class a extends CountDownTimer {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WeakReference<AppCompatTextView> a;

        public a(long j, @NotNull WeakReference weakReference) {
            super(j, 1000L);
            this.a = weakReference;
        }

        public final String a(Context context, long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2119944508")) {
                return (String) iSurgeon.surgeon$dispatch("-2119944508", new Object[]{this, context, Long.valueOf(j)});
            }
            long jC = pi.a.c(j);
            long j2 = jC / 86400000;
            long j3 = (jC % 86400000) / 3600000;
            long j4 = (jC % 3600000) / 60000;
            long j5 = (jC % 60000) / 1000;
            String str = String.format(j2 + "%s : ", Arrays.copyOf(new Object[]{context.getString(2131891184)}, 1));
            String strValueOf = j3 >= 10 ? String.valueOf(j3) : e.b(j3, "0");
            String strValueOf2 = j4 >= 10 ? String.valueOf(j4) : e.b(j4, "0");
            String strValueOf3 = j5 >= 10 ? String.valueOf(j5) : e.b(j5, "0");
            return j2 <= 0 ? String.format("%s : %s : %s", Arrays.copyOf(new Object[]{strValueOf, strValueOf2, strValueOf3}, 3)) : String.format("%s%s : %s : %s", Arrays.copyOf(new Object[]{str, strValueOf, strValueOf2, strValueOf3}, 4));
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "433362390")) {
                iSurgeon.surgeon$dispatch("433362390", new Object[]{this});
                return;
            }
            AppCompatTextView appCompatTextView = this.a.get();
            if (appCompatTextView != null) {
                Context context = appCompatTextView.getContext();
                i.e(context, "it.context");
                appCompatTextView.setText(a(context, 0L));
            }
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1376224952")) {
                iSurgeon.surgeon$dispatch("1376224952", new Object[]{this, Long.valueOf(j)});
                return;
            }
            AppCompatTextView appCompatTextView = this.a.get();
            if (appCompatTextView != null) {
                Context context = appCompatTextView.getContext();
                i.e(context, "it.context");
                appCompatTextView.setText(a(context, j));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DetailCountDownView3(@NotNull Context context) {
        super(context);
        i.f(context, "ctx");
        View.inflate(getContext(), 2131559895, this);
        setFlexDirection(0);
        setFlexWrap(1);
        setJustifyContent(1);
        AppCompatTextView appCompatTextViewFindViewById = findViewById(2131367222);
        i.e(appCompatTextViewFindViewById, "findViewById(R.id.tv_count_down_label)");
        this.q = appCompatTextViewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById2 = findViewById(2131367223);
        i.e(appCompatTextViewFindViewById2, "findViewById(R.id.tv_count_down_time)");
        this.r = appCompatTextViewFindViewById2;
    }

    public static void k(DetailCountDownView3 detailCountDownView3, String str, long j, long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "585524442")) {
            iSurgeon.surgeon$dispatch("585524442", new Object[]{detailCountDownView3, str, Long.valueOf(j), Long.valueOf(j2)});
        } else {
            startCountDown$default(detailCountDownView3, str, j, j2, b.c(), 0, null, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED, null);
        }
    }

    public static /* synthetic */ void showFormatTimeAlways$default(DetailCountDownView3 detailCountDownView3, long j, int i, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = -1;
        }
        detailCountDownView3.showFormatTimeAlways(j, i, str);
    }

    public static /* synthetic */ void startCountDown$default(DetailCountDownView3 detailCountDownView3, String str, long j, long j2, long j3, int i, Boolean bool, float f, int i2, Object obj) {
        detailCountDownView3.startCountDown(str, j, j2, j3, (i2 & 16) != 0 ? -1 : i, (i2 & 32) != 0 ? null : bool, (i2 & 64) != 0 ? 12.0f : f);
    }

    public final void l(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2089829548")) {
            iSurgeon.surgeon$dispatch("2089829548", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        a aVar = this.s;
        if (aVar != null) {
            aVar.cancel();
        }
        AppCompatTextView appCompatTextView = this.r;
        if (appCompatTextView == null) {
            i.o("tvCountDownTime");
            throw null;
        }
        a aVar2 = new a(j, new WeakReference(appCompatTextView));
        this.s = aVar2;
        aVar2.start();
        AppCompatTextView appCompatTextView2 = this.q;
        if (appCompatTextView2 == null) {
            i.o("tvCountDownLabel");
            throw null;
        }
        appCompatTextView2.setVisibility((str == null || str.length() <= 0) ? 8 : 0);
        appCompatTextView.setVisibility(0);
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
    public final void showFormatTimeAlways(long start, @ColorInt int textColor, @Nullable String label) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "264902288")) {
            iSurgeon.surgeon$dispatch("264902288", new Object[]{this, Long.valueOf(start), Integer.valueOf(textColor), label});
            return;
        }
        AppCompatTextView appCompatTextView = this.r;
        if (appCompatTextView == null) {
            i.o("tvCountDownTime");
            throw null;
        }
        appCompatTextView.setTextColor(textColor);
        AppCompatTextView appCompatTextView2 = this.q;
        if (appCompatTextView2 == null) {
            i.o("tvCountDownLabel");
            throw null;
        }
        appCompatTextView2.setTextColor(textColor);
        if (appCompatTextView == null) {
            i.o("tvCountDownTime");
            throw null;
        }
        appCompatTextView.setText(b.a(getContext().getApplicationContext(), start));
        if (appCompatTextView == null) {
            i.o("tvCountDownTime");
            throw null;
        }
        appCompatTextView.setVisibility(0);
        if (appCompatTextView2 == null) {
            i.o("tvCountDownLabel");
            throw null;
        }
        appCompatTextView2.setText(label);
        if (appCompatTextView2 != null) {
            appCompatTextView2.setVisibility((label == null || label.length() <= 0) ? 8 : 0);
        } else {
            i.o("tvCountDownLabel");
            throw null;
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
    public final void startCountDown(@Nullable final String label, final long start, final long end, long now, @ColorInt int textColor, @Nullable Boolean showCountDown, float textSize) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1050068900")) {
            iSurgeon.surgeon$dispatch("1050068900", new Object[]{this, label, Long.valueOf(start), Long.valueOf(end), Long.valueOf(now), Integer.valueOf(textColor), showCountDown, Float.valueOf(textSize)});
            return;
        }
        AppCompatTextView appCompatTextView = this.q;
        if (appCompatTextView == null) {
            i.o("tvCountDownLabel");
            throw null;
        }
        appCompatTextView.setTextColor(textColor);
        AppCompatTextView appCompatTextView2 = this.r;
        if (appCompatTextView2 == null) {
            i.o("tvCountDownTime");
            throw null;
        }
        appCompatTextView2.setTextColor(textColor);
        if (textSize > CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
            appCompatTextView.setTextSize(1, textSize);
            appCompatTextView2.setTextSize(1, textSize);
        }
        appCompatTextView.setText(label);
        appCompatTextView.setVisibility((label == null || label.length() <= 0) ? 8 : 0);
        if (showCountDown == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "758809250")) {
                iSurgeon2.surgeon$dispatch("758809250", new Object[]{this, Long.valueOf(now), Long.valueOf(start), label, Long.valueOf(end)});
                return;
            }
            if (now >= start) {
                if (now < end) {
                    l(end - now, label);
                    return;
                }
                return;
            }
            long j = start - now;
            long jA = j - (((long) pm0.a.a()) * 86400000);
            if (jA <= 0) {
                l(j, label);
                return;
            }
            appCompatTextView2.setText(b.a(getContext().getApplicationContext(), start));
            appCompatTextView2.setVisibility(0);
            postDelayed(new Runnable() { // from class: d50.b
                @Override // java.lang.Runnable
                public final void run() {
                    DetailCountDownView3.k(this.a, label, start, end);
                }
            }, jA);
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-223886242")) {
            iSurgeon3.surgeon$dispatch("-223886242", new Object[]{this, Long.valueOf(now), Long.valueOf(start), showCountDown, label, Long.valueOf(end)});
            return;
        }
        if (now < start) {
            if (showCountDown.equals(Boolean.TRUE)) {
                l(start - now, label);
                return;
            } else {
                appCompatTextView2.setText(b.a(getContext().getApplicationContext(), start));
                appCompatTextView2.setVisibility(0);
                return;
            }
        }
        if (now < end) {
            if (showCountDown.equals(Boolean.TRUE)) {
                l(end - now, label);
            } else {
                appCompatTextView2.setText(b.a(getContext().getApplicationContext(), end));
                appCompatTextView2.setVisibility(0);
            }
        }
    }

    public static /* synthetic */ void startCountDown$default(DetailCountDownView3 detailCountDownView3, String str, long j, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = -1;
        }
        detailCountDownView3.startCountDown(str, j, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DetailCountDownView3(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "ctx");
        View.inflate(getContext(), 2131559895, this);
        setFlexDirection(0);
        setFlexWrap(1);
        setJustifyContent(1);
        AppCompatTextView appCompatTextViewFindViewById = findViewById(2131367222);
        i.e(appCompatTextViewFindViewById, "findViewById(R.id.tv_count_down_label)");
        this.q = appCompatTextViewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById2 = findViewById(2131367223);
        i.e(appCompatTextViewFindViewById2, "findViewById(R.id.tv_count_down_time)");
        this.r = appCompatTextViewFindViewById2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DetailCountDownView3(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "ctx");
        View.inflate(getContext(), 2131559895, this);
        setFlexDirection(0);
        setFlexWrap(1);
        setJustifyContent(1);
        AppCompatTextView appCompatTextViewFindViewById = findViewById(2131367222);
        i.e(appCompatTextViewFindViewById, "findViewById(R.id.tv_count_down_label)");
        this.q = appCompatTextViewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById2 = findViewById(2131367223);
        i.e(appCompatTextViewFindViewById2, "findViewById(R.id.tv_count_down_time)");
        this.r = appCompatTextViewFindViewById2;
    }

    public final void startCountDown(@Nullable String label, long remainTime, @ColorInt int textColor) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1030081553")) {
            iSurgeon.surgeon$dispatch("1030081553", new Object[]{this, label, Long.valueOf(remainTime), Integer.valueOf(textColor)});
            return;
        }
        AppCompatTextView appCompatTextView = this.q;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(textColor);
            AppCompatTextView appCompatTextView2 = this.r;
            if (appCompatTextView2 == null) {
                i.o("tvCountDownTime");
                throw null;
            }
            appCompatTextView2.setTextColor(textColor);
            if (appCompatTextView != null) {
                appCompatTextView.setText(label);
                l(remainTime, label);
                return;
            } else {
                i.o("tvCountDownLabel");
                throw null;
            }
        }
        i.o("tvCountDownLabel");
        throw null;
    }
}
