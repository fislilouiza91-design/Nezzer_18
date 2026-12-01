package com.aliexpress.android.aehome.performance;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.ahe.android.hybridengine.AHERootView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q40.b;
import vw.e;
import x40.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bB+\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010!\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/aliexpress/android/aehome/performance/MeasureFrameLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", InitSecurityBridge.BLANK_STRING, "tag", "Lkotlin/l;", "setLogTag", "(Ljava/lang/String;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", InitSecurityBridge.BLANK_STRING, "changed", "left", "top", "right", "bottom", "onLayout", "(ZIIII)V", "b", "Z", "isThrowable", "()Z", "setThrowable", "(Z)V", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MeasureFrameLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final StringBuilder a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean isThrowable;

    @NotNull
    public String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MeasureFrameLayout(@NotNull Context context) {
        super(context);
        i.f(context, "context");
        this.a = new StringBuilder();
        this.c = InitSecurityBridge.BLANK_STRING;
    }

    public final boolean isThrowable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1073438520") ? ((Boolean) iSurgeon.surgeon$dispatch("-1073438520", new Object[]{this})).booleanValue() : this.isThrowable;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1539414227")) {
            iSurgeon.surgeon$dispatch("-1539414227", new Object[]{this, Boolean.valueOf(changed), Integer.valueOf(left), Integer.valueOf(top), Integer.valueOf(right), Integer.valueOf(bottom)});
            return;
        }
        try {
            super.onLayout(changed, left, top, right, bottom);
        } catch (Exception e) {
            e.printStackTrace();
            if (e.a.f()) {
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                sb.append(this.c + " MeasureFrameLayout layout exception " + e.getMessage());
                System.out.println((Object) sb.toString());
            }
            b bVar = b.a;
            bVar.a(bVar.h(), "DXSafeLayoutView", e.getMessage());
            if (this.isThrowable) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Object obj;
        JSONObject data;
        StringBuilder sb = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "992704443")) {
            iSurgeon.surgeon$dispatch("992704443", new Object[]{this, Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec)});
            return;
        }
        try {
            c cVar = c.a;
            if (cVar.i(cVar.d(), false)) {
                i.f(sb, "<this>");
                sb.setLength(0);
                sb.append("beforeMeasure:\n");
                int childCount = getChildCount();
                if (childCount >= 0) {
                    int i = 0;
                    while (true) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(getChildAt(i));
                        sb2.append('\n');
                        sb.append(sb2.toString());
                        if (i == childCount) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
            AHERootView childAt = getChildAt(0);
            String string = null;
            AHERootView aHERootView = childAt instanceof AHERootView ? childAt : null;
            if (aHERootView != null && (data = aHERootView.getData()) != null) {
                string = data.getString("type");
            }
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            boolean zA = i.a(Looper.myLooper(), Looper.getMainLooper());
            b bVar = b.a;
            bVar.b(zA ? bVar.e() : bVar.h(), string, th2.getMessage(), i0.k(new Pair[]{new Pair("errorMsg", th2.getMessage())}));
        }
    }

    public final void setLogTag(@NotNull String tag) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "70457996")) {
            iSurgeon.surgeon$dispatch("70457996", new Object[]{this, tag});
        } else {
            i.f(tag, "tag");
            this.c = tag;
        }
    }

    public final void setThrowable(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1951422722")) {
            iSurgeon.surgeon$dispatch("1951422722", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.isThrowable = z;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MeasureFrameLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        this.a = new StringBuilder();
        this.c = InitSecurityBridge.BLANK_STRING;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MeasureFrameLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        this.a = new StringBuilder();
        this.c = InitSecurityBridge.BLANK_STRING;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MeasureFrameLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        i.f(context, "context");
        this.a = new StringBuilder();
        this.c = InitSecurityBridge.BLANK_STRING;
    }
}
