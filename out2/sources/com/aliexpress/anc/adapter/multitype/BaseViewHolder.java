package com.aliexpress.anc.adapter.multitype;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.base.AbstractANCViewHolder;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0016\u0018\u0000 T2\u00020\u00012\u00020\u0002:\u0001UB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\"\u0010 J)\u0010$\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010\f2\u0006\u0010#\u001a\u00020\u0007H\u0016¢\u0006\u0004\b$\u0010%J)\u0010'\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010\f2\u0006\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010%J\u001f\u0010)\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0019H\u0016¢\u0006\u0004\b)\u0010\u001dJ\u001f\u0010*\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b*\u0010\u001dJ)\u0010+\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010%J\u001f\u0010-\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u0007H\u0016¢\u0006\u0004\b-\u0010.J]\u00107\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u00072\b\u00101\u001a\u0004\u0018\u00010\f2\b\b\u0001\u00102\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u00072\b\u00105\u001a\u0004\u0018\u00010\f2\u0006\u00106\u001a\u00020\u0007H\u0016¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u001092\u0006\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b:\u0010;J\u001f\u0010=\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u0007H\u0016¢\u0006\u0004\b=\u0010.J\u001f\u0010@\u001a\u00020\u001b2\u0006\u0010>\u001a\u00020\u00072\u0006\u0010?\u001a\u00020\u0007H\u0016¢\u0006\u0004\b@\u0010.J\u001f\u0010A\u001a\u00020\u001b2\u0006\u0010>\u001a\u00020\u00072\u0006\u0010?\u001a\u00020\u0007H\u0016¢\u0006\u0004\bA\u0010.J/\u0010F\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010B\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u00072\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bF\u0010GJ\u001f\u0010J\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bJ\u0010KJ\u0017\u0010M\u001a\u00020\u001b2\u0006\u0010L\u001a\u00020\u0019H\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u001bH\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u001bH\u0016¢\u0006\u0004\bQ\u0010PJ\u000f\u0010R\u001a\u00020\u001bH\u0016¢\u0006\u0004\bR\u0010PJ\u000f\u0010S\u001a\u00020\u001bH\u0016¢\u0006\u0004\bS\u0010P¨\u0006V"}, d2 = {"Lcom/aliexpress/anc/adapter/multitype/BaseViewHolder;", "Lcom/aliexpress/anc/adapter/base/AbstractANCViewHolder;", "Lxt/c;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", InitSecurityBridge.BLANK_STRING, "widthId", "defaultWidth", "getWidthWithDefault", "(II)I", InitSecurityBridge.BLANK_STRING, "colorStr", "colorId", "getColorWithDefault", "(Ljava/lang/String;I)Ljava/lang/Integer;", "corner", "strokeWidth", "strokeColor", "bgColor", "Landroid/graphics/drawable/Drawable;", "buildShape", "(IIII)Landroid/graphics/drawable/Drawable;", "id", InitSecurityBridge.BLANK_STRING, "visible", "Lkotlin/l;", "setVisibleOrInvisible", "(IZ)V", AEDetailRichTextBannerItem.TYPE_TEXT, "setText", "(ILjava/lang/String;)V", AEDetailRichTextBannerItem.TYPE_ICON, "loadImage", "height", "loadImageWithHeight", "(ILjava/lang/String;I)V", "heightDP", "loadImageWithHeightDP", "bold", "setBold", "setVisible", "setTextColor", "size", "setTextSize", "(II)V", "cornerRadiusValue", "cornerRadiusRes", "borderColorStr", "borderColorId", "borderLineWidth", "borderLineWidthId", "bgColorStr", "bgColorId", "setShape", "(IIILjava/lang/String;IIILjava/lang/String;I)V", "T", "getView", "(I)Ljava/lang/Object;", "paddingDP", "setHorizontalPadding", "leftPadding", "rightPadding", "setItemHorizontalPadding", "setItemHorizontalMargining", "resId", "width", InitSecurityBridge.BLANK_STRING, "rate", "setImageResourceWithRate", "(IIID)V", "Landroid/view/View$OnClickListener;", "listener", "setOnClickListener", "(ILandroid/view/View$OnClickListener;)V", "show", "onVisibleChanged", "(Z)V", "onCtxDestroy", "()V", "onCtxStop", "onViewWillAppear", "onViewWillDisappear", "Companion", "a", "anc-recyclerview_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class BaseViewHolder extends AbstractANCViewHolder implements xt.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "NormViewHolder";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseViewHolder(@NotNull View view) {
        super(view);
        i.f(view, "itemView");
    }

    private final Drawable buildShape(int corner, int strokeWidth, int strokeColor, int bgColor) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2074509428")) {
            return (Drawable) iSurgeon.surgeon$dispatch("-2074509428", new Object[]{this, Integer.valueOf(corner), Integer.valueOf(strokeWidth), Integer.valueOf(strokeColor), Integer.valueOf(bgColor)});
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(bgColor);
        gradientDrawable.setCornerRadius(corner);
        gradientDrawable.setStroke(strokeWidth, strokeColor);
        return gradientDrawable;
    }

    private final Integer getColorWithDefault(String colorStr, int colorId) {
        Resources resources;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-244679771")) {
            return (Integer) iSurgeon.surgeon$dispatch("-244679771", new Object[]{this, colorStr, Integer.valueOf(colorId)});
        }
        try {
            Integer numA = wt.g.a.a(colorStr);
            if (numA != null) {
                return numA;
            }
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            if (context != null && (resources = context.getResources()) != null) {
                return Integer.valueOf(resources.getColor(colorId));
            }
            return null;
        } catch (Throwable th) {
            Throwable thA = s6.a.a(th);
            if (thA == null) {
                return null;
            }
            wt.h.a.b(TAG, String.valueOf(thA));
            return null;
        }
    }

    private final int getWidthWithDefault(int widthId, int defaultWidth) {
        Resources resources;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "895347857")) {
            return ((Integer) iSurgeon.surgeon$dispatch("895347857", new Object[]{this, Integer.valueOf(widthId), Integer.valueOf(defaultWidth)})).intValue();
        }
        try {
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            Float fValueOf = null;
            if (context != null && (resources = context.getResources()) != null) {
                fValueOf = Float.valueOf(resources.getDimension(widthId));
            }
            return fValueOf != null ? (int) fValueOf.floatValue() : defaultWidth;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return defaultWidth;
        }
    }

    @Override // xt.c
    @Nullable
    public <T> T getView(int id) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-17678307") ? (T) iSurgeon.surgeon$dispatch("-17678307", new Object[]{this, Integer.valueOf(id)}) : (T) ((RecyclerView.ViewHolder) this).itemView.findViewById(id);
    }

    public void loadImage(int id, @Nullable String icon) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "285060281")) {
            iSurgeon.surgeon$dispatch("285060281", new Object[]{this, Integer.valueOf(id), icon});
        }
    }

    public void loadImageWithHeight(int id, @Nullable String icon, int height) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-181771683")) {
            iSurgeon.surgeon$dispatch("-181771683", new Object[]{this, Integer.valueOf(id), icon, Integer.valueOf(height)});
        }
    }

    public void loadImageWithHeightDP(int id, @Nullable String icon, int heightDP) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1499893713")) {
            iSurgeon.surgeon$dispatch("1499893713", new Object[]{this, Integer.valueOf(id), icon, Integer.valueOf(heightDP)});
            return;
        }
        wt.f.a aVar = wt.f.a;
        Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
        i.e(context, "itemView.context");
        loadImageWithHeight(id, icon, aVar.a(context, heightDP));
    }

    @Override // com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
    public void onCtxDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-9495281")) {
            iSurgeon.surgeon$dispatch("-9495281", new Object[]{this});
        }
    }

    @Override // com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
    public void onCtxStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1049407265")) {
            iSurgeon.surgeon$dispatch("-1049407265", new Object[]{this});
        }
    }

    @Override // com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
    public void onViewWillAppear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "745308982")) {
            iSurgeon.surgeon$dispatch("745308982", new Object[]{this});
        }
    }

    @Override // com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
    public void onViewWillDisappear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1341591484")) {
            iSurgeon.surgeon$dispatch("1341591484", new Object[]{this});
        }
    }

    @Override // com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
    public void onVisibleChanged(boolean show) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1710846132")) {
            iSurgeon.surgeon$dispatch("1710846132", new Object[]{this, Boolean.valueOf(show)});
        }
    }

    public void setBold(int id, boolean bold) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-718619053")) {
            iSurgeon.surgeon$dispatch("-718619053", new Object[]{this, Integer.valueOf(id), Boolean.valueOf(bold)});
            return;
        }
        TextView textView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(id);
        if (textView == null) {
            return;
        }
        textView.setTypeface(null, bold ? 1 : 0);
    }

    public void setHorizontalPadding(int id, int paddingDP) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "927587670")) {
            iSurgeon.surgeon$dispatch("927587670", new Object[]{this, Integer.valueOf(id), Integer.valueOf(paddingDP)});
            return;
        }
        View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(id);
        if (viewFindViewById == null) {
            return;
        }
        wt.f.a aVar = wt.f.a;
        Context context = viewFindViewById.getContext();
        i.e(context, "it.context");
        int iA = aVar.a(context, paddingDP);
        viewFindViewById.setPadding(iA, viewFindViewById.getPaddingTop(), iA, viewFindViewById.getPaddingBottom());
    }

    public void setImageResourceWithRate(int id, int resId, int width, double rate) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "85951247")) {
            iSurgeon.surgeon$dispatch("85951247", new Object[]{this, Integer.valueOf(id), Integer.valueOf(resId), Integer.valueOf(width), Double.valueOf(rate)});
            return;
        }
        ImageView imageView = (ImageView) ((RecyclerView.ViewHolder) this).itemView.findViewById(id);
        if (imageView == null) {
            return;
        }
        imageView.setImageResource(resId);
        imageView.getLayoutParams().width = width;
        imageView.getLayoutParams().height = (int) (((double) width) * rate);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
    }

    public void setItemHorizontalMargining(int leftPadding, int rightPadding) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1190109562")) {
            iSurgeon.surgeon$dispatch("-1190109562", new Object[]{this, Integer.valueOf(leftPadding), Integer.valueOf(rightPadding)});
            return;
        }
        wt.f.a aVar = wt.f.a;
        Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
        i.e(context, "itemView.context");
        int iA = aVar.a(context, leftPadding);
        Context context2 = ((RecyclerView.ViewHolder) this).itemView.getContext();
        i.e(context2, "itemView.context");
        int iA2 = aVar.a(context2, rightPadding);
        ViewGroup.LayoutParams layoutParams = ((RecyclerView.ViewHolder) this).itemView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginStart(iA);
            marginLayoutParams.setMarginEnd(iA2);
        }
    }

    public void setItemHorizontalPadding(int leftPadding, int rightPadding) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1198949047")) {
            iSurgeon.surgeon$dispatch("-1198949047", new Object[]{this, Integer.valueOf(leftPadding), Integer.valueOf(rightPadding)});
            return;
        }
        wt.f.a aVar = wt.f.a;
        Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
        i.e(context, "itemView.context");
        int iA = aVar.a(context, leftPadding);
        Context context2 = ((RecyclerView.ViewHolder) this).itemView.getContext();
        i.e(context2, "itemView.context");
        int iA2 = aVar.a(context2, rightPadding);
        View view = ((RecyclerView.ViewHolder) this).itemView;
        view.setPadding(iA, view.getPaddingTop(), iA2, view.getPaddingBottom());
    }

    public void setOnClickListener(int id, @NotNull View.OnClickListener listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-444536868")) {
            iSurgeon.surgeon$dispatch("-444536868", new Object[]{this, Integer.valueOf(id), listener});
            return;
        }
        i.f(listener, "listener");
        View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(id);
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setOnClickListener(listener);
    }

    public void setShape(int id, int cornerRadiusValue, int cornerRadiusRes, @Nullable String borderColorStr, @ColorRes int borderColorId, int borderLineWidth, int borderLineWidthId, @Nullable String bgColorStr, int bgColorId) {
        Object obj;
        int iA;
        int iA2;
        l lVar;
        int iIntValue = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1741125889")) {
            iSurgeon.surgeon$dispatch("1741125889", new Object[]{this, Integer.valueOf(id), Integer.valueOf(cornerRadiusValue), Integer.valueOf(cornerRadiusRes), borderColorStr, Integer.valueOf(borderColorId), Integer.valueOf(borderLineWidth), Integer.valueOf(borderLineWidthId), bgColorStr, Integer.valueOf(bgColorId)});
            return;
        }
        try {
            View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(id);
            if (viewFindViewById == null) {
                lVar = null;
            } else {
                Integer colorWithDefault = getColorWithDefault(bgColorStr, bgColorId);
                int iIntValue2 = colorWithDefault == null ? 0 : colorWithDefault.intValue();
                Integer colorWithDefault2 = getColorWithDefault(borderColorStr, borderColorId);
                if (colorWithDefault2 != null) {
                    iIntValue = colorWithDefault2.intValue();
                }
                wt.f.a aVar = wt.f.a;
                if (borderLineWidth < 0) {
                    iA = getWidthWithDefault(borderLineWidthId, 1);
                } else {
                    Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
                    i.e(context, "itemView.context");
                    iA = aVar.a(context, borderLineWidth);
                }
                if (cornerRadiusValue < 0) {
                    iA2 = getWidthWithDefault(cornerRadiusRes, 1);
                } else {
                    Context context2 = ((RecyclerView.ViewHolder) this).itemView.getContext();
                    i.e(context2, "itemView.context");
                    iA2 = aVar.a(context2, cornerRadiusValue);
                }
                viewFindViewById.setBackground(buildShape(iA2, iA, iIntValue, iIntValue2));
                lVar = l.a;
            }
            obj = Result.constructor-impl(lVar);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            wt.h.a.b(TAG, String.valueOf(th2));
        }
    }

    public void setText(int id, @Nullable String text) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1702704941")) {
            iSurgeon.surgeon$dispatch("-1702704941", new Object[]{this, Integer.valueOf(id), text});
            return;
        }
        TextView textView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(id);
        if (text == null) {
            if (textView == null) {
                return;
            }
            textView.setText(InitSecurityBridge.BLANK_STRING);
        } else {
            if (textView == null) {
                return;
            }
            textView.setText(text);
        }
    }

    public void setTextColor(int id, @Nullable String colorStr, int colorId) {
        Object obj;
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1797218557")) {
            iSurgeon.surgeon$dispatch("-1797218557", new Object[]{this, Integer.valueOf(id), colorStr, Integer.valueOf(colorId)});
            return;
        }
        try {
            Integer colorWithDefault = getColorWithDefault(colorStr, colorId);
            if (colorWithDefault != null && (textView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(id)) != null) {
                textView.setTextColor(colorWithDefault.intValue());
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            wt.h.a.b(TAG, String.valueOf(th2));
        }
    }

    public void setTextSize(int id, int size) {
        Object obj;
        Resources resources;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1177242329")) {
            iSurgeon.surgeon$dispatch("1177242329", new Object[]{this, Integer.valueOf(id), Integer.valueOf(size)});
            return;
        }
        try {
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            l lVar = null;
            Float fValueOf = (context == null || (resources = context.getResources()) == null) ? null : Float.valueOf(resources.getDimension(size));
            if (fValueOf == null) {
                wt.f.a aVar = wt.f.a;
                Context context2 = ((RecyclerView.ViewHolder) this).itemView.getContext();
                i.e(context2, "itemView.context");
                fValueOf = Float.valueOf(aVar.a(context2, 15.0f));
            }
            TextView textView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(id);
            if (textView != null) {
                textView.setTextSize(0, fValueOf.floatValue());
                lVar = l.a;
            }
            obj = Result.constructor-impl(lVar);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            wt.h.a.b(TAG, String.valueOf(th2));
        }
    }

    @Override // xt.c
    public void setVisible(int id, boolean visible) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2630818")) {
            iSurgeon.surgeon$dispatch("2630818", new Object[]{this, Integer.valueOf(id), Boolean.valueOf(visible)});
            return;
        }
        View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(id);
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setVisibility(visible ? 0 : 8);
    }

    public void setVisibleOrInvisible(int id, boolean visible) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "344742912")) {
            iSurgeon.surgeon$dispatch("344742912", new Object[]{this, Integer.valueOf(id), Boolean.valueOf(visible)});
            return;
        }
        View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(id);
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setVisibility(visible ? 0 : 8);
    }
}
