package com.aliexpress.android.aesearch.srp.module.aipanel;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR*\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/aipanel/AiGuidePanelScrollView;", "Landroid/widget/ScrollView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "l", "t", "oldl", "oldt", "Lkotlin/l;", "onScrollChanged", "(IIII)V", "Lkotlin/Function0;", "a", "Lkv1/a;", "getOnScrollChangedCallback", "()Lkv1/a;", "setOnScrollChangedCallback", "(Lkv1/a;)V", "onScrollChangedCallback", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AiGuidePanelScrollView extends ScrollView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public kv1.a<l> onScrollChangedCallback;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public AiGuidePanelScrollView(@NotNull Context context) {
        i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    @Nullable
    public final kv1.a<l> getOnScrollChangedCallback() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2116097451") ? (kv1.a) iSurgeon.surgeon$dispatch("-2116097451", new Object[]{this}) : this.onScrollChangedCallback;
    }

    @Override // android.view.View
    public void onScrollChanged(int l, int t, int oldl, int oldt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1250770461")) {
            iSurgeon.surgeon$dispatch("-1250770461", new Object[]{this, Integer.valueOf(l), Integer.valueOf(t), Integer.valueOf(oldl), Integer.valueOf(oldt)});
            return;
        }
        super.onScrollChanged(l, t, oldl, oldt);
        kv1.a<l> aVar = this.onScrollChangedCallback;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void setOnScrollChangedCallback(@Nullable kv1.a<l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "753604187")) {
            iSurgeon.surgeon$dispatch("753604187", new Object[]{this, aVar});
        } else {
            this.onScrollChangedCallback = aVar;
        }
    }

    public /* synthetic */ AiGuidePanelScrollView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AiGuidePanelScrollView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
    }
}
