package com.aliexpress.android.placeorder.ui.widget;

import android.content.Context;
import android.graphics.Color;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import com.aliexpress.service.utils.a;
import com.google.android.flexbox.FlexboxLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0017\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0016\u0010\nR\u0017\u0010\u001a\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/widget/TotalItemView;", "Lcom/google/android/flexbox/FlexboxLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "q", "Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "getRivLeft", "()Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "rivLeft", "Landroid/widget/TextView;", "r", "Landroid/widget/TextView;", "getTvTitle", "()Landroid/widget/TextView;", "tvTitle", "s", "getRivRight", "rivRight", "t", "getRivRightNew", "rivRightNew", "u", "getTvRight", "tvRight", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TotalItemView extends FlexboxLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final RemoteImageView rivLeft;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final TextView tvTitle;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final RemoteImageView rivRight;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final RemoteImageView rivRightNew;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final TextView tvRight;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
    public TotalItemView(@NotNull Context context) {
        TextView textView;
        TextView textView2;
        super(context);
        i.f(context, "context");
        setLayoutParams(new FlexboxLayout.LayoutParams(-2, -2));
        setPadding(0, 0, 8, 0);
        setFlexDirection(0);
        setFlexWrap(1);
        setJustifyContent(0);
        RemoteImageView remoteImageViewK = k(context);
        this.rivLeft = remoteImageViewK;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1306646415")) {
            textView = (TextView) iSurgeon.surgeon$dispatch("-1306646415", new Object[]{this, context});
        } else {
            textView = new TextView(context);
            FlexboxLayout.LayoutParams layoutParams = new FlexboxLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(0, 0, a.a(context, 4.0f), 0);
            textView.setLayoutParams(layoutParams);
            textView.setTextColor(-7829368);
        }
        this.tvTitle = textView;
        RemoteImageView remoteImageViewK2 = k(context);
        this.rivRight = remoteImageViewK2;
        RemoteImageView remoteImageViewK3 = k(context);
        this.rivRightNew = remoteImageViewK3;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1413491253")) {
            textView2 = (TextView) iSurgeon2.surgeon$dispatch("1413491253", new Object[]{this, context});
        } else {
            TextView textView3 = new TextView(context);
            textView3.setLayoutParams(new FlexboxLayout.LayoutParams(-2, -2));
            textView3.setMaxLines(1);
            textView3.setTextColor(Color.parseColor(CssStyle.DEFAULT_TEXT_COLOR));
            textView3.setTextSize(1, 12.0f);
            textView2 = textView3;
        }
        this.tvRight = textView2;
        addView(remoteImageViewK);
        addView(textView);
        addView(remoteImageViewK2);
        addView(textView2);
        addView(remoteImageViewK3);
    }

    @NotNull
    public final RemoteImageView getRivLeft() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1557068349") ? (RemoteImageView) iSurgeon.surgeon$dispatch("-1557068349", new Object[]{this}) : this.rivLeft;
    }

    @NotNull
    public final RemoteImageView getRivRight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "109209352") ? (RemoteImageView) iSurgeon.surgeon$dispatch("109209352", new Object[]{this}) : this.rivRight;
    }

    @NotNull
    public final RemoteImageView getRivRightNew() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1341624058") ? (RemoteImageView) iSurgeon.surgeon$dispatch("-1341624058", new Object[]{this}) : this.rivRightNew;
    }

    @NotNull
    public final TextView getTvRight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-465540447") ? (TextView) iSurgeon.surgeon$dispatch("-465540447", new Object[]{this}) : this.tvRight;
    }

    @NotNull
    public final TextView getTvTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2040150811") ? (TextView) iSurgeon.surgeon$dispatch("-2040150811", new Object[]{this}) : this.tvTitle;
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
    public final RemoteImageView k(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1436875823")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("1436875823", new Object[]{this, context});
        }
        RemoteImageView remoteImageView = new RemoteImageView(context);
        FlexboxLayout.LayoutParams layoutParams = new FlexboxLayout.LayoutParams(a.a(getContext(), 16.0f), a.a(getContext(), 16.0f));
        layoutParams.setMargins(0, 0, a.a(getContext(), 4.0f), 0);
        remoteImageView.setLayoutParams(layoutParams);
        remoteImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        remoteImageView.setVisibility(8);
        return remoteImageView;
    }
}
