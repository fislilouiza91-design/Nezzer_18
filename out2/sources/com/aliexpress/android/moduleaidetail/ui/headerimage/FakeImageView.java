package com.aliexpress.android.moduleaidetail.ui.headerimage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR2\u0010\u0014\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\n\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/headerimage/FakeImageView;", "Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/graphics/drawable/Drawable;", "drawable", "Lkotlin/l;", "setImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Lkotlin/Function1;", "C", "Lkv1/l;", "getOnDrawableSet", "()Lkv1/l;", "setOnDrawableSet", "(Lkv1/l;)V", "onDrawableSet", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FakeImageView extends RemoteImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @Nullable
    public kv1.l<? super Drawable, kotlin.l> onDrawableSet;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public FakeImageView(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    @Nullable
    public final kv1.l<Drawable, kotlin.l> getOnDrawableSet() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1270907853") ? (kv1.l) iSurgeon.surgeon$dispatch("-1270907853", new Object[]{this}) : this.onDrawableSet;
    }

    public void setImageDrawable(@Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1787056293")) {
            iSurgeon.surgeon$dispatch("1787056293", new Object[]{this, drawable});
            return;
        }
        super.setImageDrawable(drawable);
        kv1.l<? super Drawable, kotlin.l> lVar = this.onDrawableSet;
        if (lVar != null) {
            lVar.invoke(drawable);
        }
    }

    public final void setOnDrawableSet(@Nullable kv1.l<? super Drawable, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1281421349")) {
            iSurgeon.surgeon$dispatch("-1281421349", new Object[]{this, lVar});
        } else {
            this.onDrawableSet = lVar;
        }
    }

    public /* synthetic */ FakeImageView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FakeImageView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
    }
}
