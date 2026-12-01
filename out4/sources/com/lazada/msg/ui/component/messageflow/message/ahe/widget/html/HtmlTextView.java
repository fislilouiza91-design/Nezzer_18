package com.lazada.msg.ui.component.messageflow.message.ahe.widget.html;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.d;
import com.google.android.material.textview.MaterialTextView;
import com.taobao.message.kit.util.MessageLog;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.annotation.AnnotationRetention;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import kotlin.text.w;
import on1.a;
import on1.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rn1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u0000 ,2\u00020\u0001:\u0003-./B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bB+\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\rB3\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u001cJ\u0017\u0010!\u001a\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\tH\u0014¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020\tH\u0016¢\u0006\u0004\b)\u0010&J\u000f\u0010*\u001a\u00020\u0012H\u0016¢\u0006\u0004\b*\u0010+¨\u00060"}, d2 = {"Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/html/HtmlTextView;", "Lcom/google/android/material/textview/MaterialTextView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "imageEngine", "(Landroid/content/Context;Landroid/util/AttributeSet;III)V", "", "forMeasure", "Lkotlin/l;", "setForMeasure", "(Z)V", "Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/html/HtmlTextView$b;", "listener", "addOnMeasuredListener", "(Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/html/HtmlTextView$b;)V", "removeOnMeasuredListener", "maxCount", "setMaxImageCount", "(I)V", "width", "setImageWidth", "", "text", "setHtmlText", "(Ljava/lang/String;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "x", "y", "scrollTo", "requestLayout", "()V", "Companion", "a", "ImageEngine", "b", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHtmlTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HtmlTextView.kt\ncom/lazada/msg/ui/component/messageflow/message/ahe/widget/html/HtmlTextView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Html.kt\nandroidx/core/text/HtmlKt\n*L\n1#1,193:1\n1#2:194\n39#3,5:195\n*S KotlinDebug\n*F\n+ 1 HtmlTextView.kt\ncom/lazada/msg/ui/component/messageflow/message/ahe/widget/html/HtmlTextView\n*L\n141#1:195,5\n*E\n"})
public final class HtmlTextView extends MaterialTextView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int IMAGE_ENGINE_GLIDE = 1;
    public static final int IMAGE_ENGINE_PAINTER = 0;
    public static final int UNLIMITED = -1;

    @NotNull
    public final a a;

    @NotNull
    public final e b;

    @Nullable
    public CopyOnWriteArrayList<b> c;
    public boolean d;
    public boolean e;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/html/HtmlTextView$ImageEngine;", "", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface ImageEngine {
    }

    public interface b {
        void a(int i, int i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HtmlTextView(@NotNull Context context) {
        this(context, null);
        i.f(context, "context");
    }

    public final void addOnMeasuredListener(@NotNull b listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1118254820")) {
            iSurgeon.surgeon$dispatch("-1118254820", new Object[]{this, listener});
            return;
        }
        i.f(listener, "listener");
        CopyOnWriteArrayList<b> copyOnWriteArrayList = this.c;
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.c = copyOnWriteArrayList;
        }
        copyOnWriteArrayList.add(listener);
    }

    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "968605347")) {
            iSurgeon.surgeon$dispatch("968605347", new Object[]{this, Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec)});
            return;
        }
        this.d = true;
        this.e = false;
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-953482904")) {
            iSurgeon2.surgeon$dispatch("-953482904", new Object[]{this, Integer.valueOf(measuredWidth), Integer.valueOf(measuredHeight)});
        } else {
            CopyOnWriteArrayList<b> copyOnWriteArrayList = this.c;
            if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
                CopyOnWriteArrayList<b> copyOnWriteArrayList2 = this.c;
                Iterator<b> it = copyOnWriteArrayList2 != null ? copyOnWriteArrayList2.iterator() : null;
                if (it != null) {
                    while (it.hasNext()) {
                        b next = it.next();
                        if (next != null) {
                            next.a(measuredWidth, measuredHeight);
                        }
                    }
                }
            }
        }
        if (this.e) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            this.e = false;
        }
        this.d = false;
    }

    public final void removeOnMeasuredListener(@NotNull b listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-67009927")) {
            iSurgeon.surgeon$dispatch("-67009927", new Object[]{this, listener});
            return;
        }
        i.f(listener, "listener");
        CopyOnWriteArrayList<b> copyOnWriteArrayList = this.c;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(listener);
        }
    }

    public void requestLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1781832233")) {
            iSurgeon.surgeon$dispatch("1781832233", new Object[]{this});
        } else if (this.d) {
            this.e = true;
        } else {
            super/*android.widget.TextView*/.requestLayout();
        }
    }

    public void scrollTo(int x, int y) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "618841248")) {
            iSurgeon.surgeon$dispatch("618841248", new Object[]{this, Integer.valueOf(x), Integer.valueOf(y)});
        } else {
            super/*android.widget.TextView*/.scrollTo(0, 0);
        }
    }

    public final void setForMeasure(boolean forMeasure) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "13717129")) {
            iSurgeon.surgeon$dispatch("13717129", new Object[]{this, Boolean.valueOf(forMeasure)});
        } else {
            this.a.d(forMeasure);
        }
    }

    public final void setHtmlText(@Nullable String text) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1043049010")) {
            iSurgeon.surgeon$dispatch("1043049010", new Object[]{this, text});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "821877552")) {
            iSurgeon2.surgeon$dispatch("821877552", new Object[]{this});
        } else {
            this.b.a();
        }
        if (text == null || text.length() == 0) {
            setText("");
            return;
        }
        a aVar = this.a;
        aVar.b();
        try {
            String strP = t.p(text, "&nbsp;", " ");
            Spanned spannedB = Build.VERSION.SDK_INT >= 24 ? u1.b.a.b(strP, 0, aVar, (Html.TagHandler) null) : Html.fromHtml(strP, aVar, null);
            i.e(spannedB, "fromHtml(this, flags, imageGetter, tagHandler)");
            obj = Result.constructor-impl(w.X(spannedB));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            MessageLog.e("HtmlTextView", Log.getStackTraceString(th2));
        }
        setText((CharSequence) (Result.isFailure-impl(obj) ? null : obj));
    }

    public final void setImageWidth(int width) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "212106382")) {
            iSurgeon.surgeon$dispatch("212106382", new Object[]{this, Integer.valueOf(width)});
        } else {
            this.a.c(width);
        }
    }

    public final void setMaxImageCount(int maxCount) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1307807663")) {
            iSurgeon.surgeon$dispatch("-1307807663", new Object[]{this, Integer.valueOf(maxCount)});
        } else {
            this.a.e(maxCount);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HtmlTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
        i.f(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HtmlTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
        i.f(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HtmlTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        this(context, attributeSet, i, i2, -1);
        i.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HtmlTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2, int i3) {
        super(context, attributeSet, i, i2);
        i.f(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.D1, i, i2);
        i.e(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…efStyleAttr, defStyleRes)");
        i3 = i3 == -1 ? typedArrayObtainStyledAttributes.getInt(0, 0) : i3;
        int i4 = typedArrayObtainStyledAttributes.getInt(2, -1);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(1, -2);
        typedArrayObtainStyledAttributes.recycle();
        if (i3 == 0 || i3 != 1) {
            this.a = new c(this, i4, layoutDimension);
            this.b = new on1.d(this, 2131365785);
        } else {
            this.a = new qn1.c(this, i4, layoutDimension);
            this.b = new on1.b(this, 2131365786);
        }
        setMovementMethod(LinkMovementMethod.getInstance());
    }
}
