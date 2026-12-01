package com.aliexpress.android.moduleaidetail.ui.sku.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import c60.f;
import com.alibaba.aliexpress.aeui.iconfont.AEIconFontView;
import com.alibaba.aliexpress.android.search.image.presenter.e;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b0\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000b\u0010\nJ#\u0010\u000e\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R*\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010(\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R\"\u0010,\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010!\"\u0004\b+\u0010#R\"\u00100\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010\u001f\u001a\u0004\b.\u0010!\"\u0004\b/\u0010#R\"\u00104\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010\u001f\u001a\u0004\b2\u0010!\"\u0004\b3\u0010#R\"\u00108\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010\u001f\u001a\u0004\b6\u0010!\"\u0004\b7\u0010#R\"\u0010<\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010\u0017\u001a\u0004\b:\u0010\u0019\"\u0004\b;\u0010\u001bR\"\u0010@\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010\u0017\u001a\u0004\b>\u0010\u0019\"\u0004\b?\u0010\u001bR\"\u0010D\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010\u0017\u001a\u0004\bB\u0010\u0019\"\u0004\bC\u0010\u001bR*\u0010H\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u001d8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010\u001f\u001a\u0004\bF\u0010!\"\u0004\bG\u0010#R*\u0010L\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u001d8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010\u001f\u001a\u0004\bJ\u0010!\"\u0004\bK\u0010#¨\u0006M"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/sku/widget/SkuTextItemView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lc60/f;", "value", "Lkotlin/l;", "bind", "(Lc60/f;)V", "renderHotIcon", "Lkotlin/Function1;", "listener", "setOnValueClickListener", "(Lkv1/l;)V", InitSecurityBridge.BLANK_STRING, "isSelected", "isEnable", "updateState", "(ZZ)V", InitSecurityBridge.BLANK_STRING, "e", "F", "getCornerRadius", "()F", "setCornerRadius", "(F)V", "cornerRadius", InitSecurityBridge.BLANK_STRING, "f", "I", "getSelectedBorderColor", "()I", "setSelectedBorderColor", "(I)V", "selectedBorderColor", "g", "getUnselectedBorderColor", "setUnselectedBorderColor", "unselectedBorderColor", "h", "getSelectedBorderWidth", "setSelectedBorderWidth", "selectedBorderWidth", "i", "getUnselectedBorderWidth", "setUnselectedBorderWidth", "unselectedBorderWidth", "j", "getUnsellableBorderColor", "setUnsellableBorderColor", "unsellableBorderColor", "k", "getUnsellableSelectedBorderColor", "setUnsellableSelectedBorderColor", "unsellableSelectedBorderColor", "l", "getUnsellableDashWidth", "setUnsellableDashWidth", "unsellableDashWidth", "m", "getUnsellableDashGap", "setUnsellableDashGap", "unsellableDashGap", "n", "getDisabledAlpha", "setDisabledAlpha", "disabledAlpha", "o", "getItemMinWidth", "setItemMinWidth", "itemMinWidth", "p", "getItemMinHeight", "setItemMinHeight", "itemMinHeight", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class SkuTextItemView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final TextView a;

    @NotNull
    public final GradientDrawable b;

    @NotNull
    public final RemoteImageView c;

    @NotNull
    public final AEIconFontView d;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public float cornerRadius;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int selectedBorderColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int unselectedBorderColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public int selectedBorderWidth;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int unselectedBorderWidth;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int unsellableBorderColor;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int unsellableSelectedBorderColor;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public float unsellableDashWidth;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public float unsellableDashGap;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public float disabledAlpha;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public int itemMinWidth;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public int itemMinHeight;

    @Nullable
    public l<? super f, kotlin.l> q;

    @Nullable
    public f r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkuTextItemView(@NotNull Context context) {
        super(context);
        i.f(context, "context");
        this.cornerRadius = b(4.0f);
        this.selectedBorderColor = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
        this.unselectedBorderColor = Color.parseColor("#979797");
        this.selectedBorderWidth = (int) b(1.5f);
        this.unselectedBorderWidth = (int) b(0.5f);
        this.unsellableBorderColor = Color.parseColor("#40000000");
        this.unsellableSelectedBorderColor = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
        this.unsellableDashWidth = b(2.0f);
        this.unsellableDashGap = b(2.0f);
        this.disabledAlpha = 0.5f;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(this.cornerRadius);
        gradientDrawable.setStroke(this.unselectedBorderWidth, this.unselectedBorderColor);
        this.b = gradientDrawable;
        setBackground(gradientDrawable);
        int iB = (int) b(8.0f);
        int iB2 = (int) b(6.0f);
        setPadding(iB, iB2, iB, iB2);
        LayoutInflater.from(context).inflate(2131559601, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131367948);
        i.e(viewFindViewById, "findViewById(R.id.tv_sku_text)");
        this.a = (TextView) viewFindViewById;
        RemoteImageView remoteImageViewFindViewById = findViewById(2131364408);
        i.e(remoteImageViewFindViewById, "findViewById(R.id.iv_sku_hot_icon)");
        this.c = remoteImageViewFindViewById;
        AEIconFontView aEIconFontViewFindViewById = findViewById(2131364411);
        i.e(aEIconFontViewFindViewById, "findViewById(R.id.iv_sku_superlink_arrow)");
        this.d = aEIconFontViewFindViewById;
        setOnClickListener(new e(this, 2));
    }

    public static void a(SkuTextItemView skuTextItemView, View view) {
        l<? super f, kotlin.l> lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1430061624")) {
            iSurgeon.surgeon$dispatch("-1430061624", new Object[]{skuTextItemView, view});
            return;
        }
        f fVar = skuTextItemView.r;
        if (fVar == null || (lVar = skuTextItemView.q) == null) {
            return;
        }
        lVar.invoke(fVar);
    }

    public final float b(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1919141360") ? ((Float) iSurgeon.surgeon$dispatch("-1919141360", new Object[]{this, Float.valueOf(f)})).floatValue() : f * getResources().getDisplayMetrics().density;
    }

    public void bind(@NotNull f value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "226448460")) {
            iSurgeon.surgeon$dispatch("226448460", new Object[]{this, value});
            return;
        }
        i.f(value, "value");
        this.r = value;
        this.a.setText(value.i());
        updateState(value.o(), value.m());
        renderHotIcon(value);
        String strB = value.b();
        this.d.setVisibility((strB == null || strB.length() == 0) ? 8 : 0);
    }

    public final float getCornerRadius() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1906106337") ? ((Float) iSurgeon.surgeon$dispatch("1906106337", new Object[]{this})).floatValue() : this.cornerRadius;
    }

    public final float getDisabledAlpha() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-112019680") ? ((Float) iSurgeon.surgeon$dispatch("-112019680", new Object[]{this})).floatValue() : this.disabledAlpha;
    }

    public final int getItemMinHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-31869793") ? ((Integer) iSurgeon.surgeon$dispatch("-31869793", new Object[]{this})).intValue() : this.itemMinHeight;
    }

    public final int getItemMinWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1850462308") ? ((Integer) iSurgeon.surgeon$dispatch("1850462308", new Object[]{this})).intValue() : this.itemMinWidth;
    }

    public final int getSelectedBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "436451945") ? ((Integer) iSurgeon.surgeon$dispatch("436451945", new Object[]{this})).intValue() : this.selectedBorderColor;
    }

    public final int getSelectedBorderWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-321848026") ? ((Integer) iSurgeon.surgeon$dispatch("-321848026", new Object[]{this})).intValue() : this.selectedBorderWidth;
    }

    public final int getUnselectedBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "670332162") ? ((Integer) iSurgeon.surgeon$dispatch("670332162", new Object[]{this})).intValue() : this.unselectedBorderColor;
    }

    public final int getUnselectedBorderWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-87967809") ? ((Integer) iSurgeon.surgeon$dispatch("-87967809", new Object[]{this})).intValue() : this.unselectedBorderWidth;
    }

    public final int getUnsellableBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "392182867") ? ((Integer) iSurgeon.surgeon$dispatch("392182867", new Object[]{this})).intValue() : this.unsellableBorderColor;
    }

    public final float getUnsellableDashGap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "321847011") ? ((Float) iSurgeon.surgeon$dispatch("321847011", new Object[]{this})).floatValue() : this.unsellableDashGap;
    }

    public final float getUnsellableDashWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "411075827") ? ((Float) iSurgeon.surgeon$dispatch("411075827", new Object[]{this})).floatValue() : this.unsellableDashWidth;
    }

    public final int getUnsellableSelectedBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1958818354") ? ((Integer) iSurgeon.surgeon$dispatch("-1958818354", new Object[]{this})).intValue() : this.unsellableSelectedBorderColor;
    }

    public void renderHotIcon(@NotNull f value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "751394635")) {
            iSurgeon.surgeon$dispatch("751394635", new Object[]{this, value});
        } else {
            i.f(value, "value");
            this.c.setVisibility(8);
        }
    }

    public final void setCornerRadius(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1711020795")) {
            iSurgeon.surgeon$dispatch("1711020795", new Object[]{this, Float.valueOf(f)});
        } else {
            this.cornerRadius = f;
            this.b.setCornerRadius(f);
        }
    }

    public final void setDisabledAlpha(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "211460868")) {
            iSurgeon.surgeon$dispatch("211460868", new Object[]{this, Float.valueOf(f)});
        } else {
            this.disabledAlpha = f;
        }
    }

    public final void setItemMinHeight(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1598857141")) {
            iSurgeon.surgeon$dispatch("-1598857141", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.itemMinHeight = i;
            setMinimumHeight(i);
        }
    }

    public final void setItemMinWidth(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-13941314")) {
            iSurgeon.surgeon$dispatch("-13941314", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.itemMinWidth = i;
            setMinimumWidth(i);
        }
    }

    public final void setOnValueClickListener(@Nullable l<? super f, kotlin.l> listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1513077736")) {
            iSurgeon.surgeon$dispatch("1513077736", new Object[]{this, listener});
        } else {
            this.q = listener;
        }
    }

    public final void setSelectedBorderColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1017375937")) {
            iSurgeon.surgeon$dispatch("1017375937", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.selectedBorderColor = i;
        }
    }

    public final void setSelectedBorderWidth(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1015086684")) {
            iSurgeon.surgeon$dispatch("-1015086684", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.selectedBorderWidth = i;
        }
    }

    public final void setUnselectedBorderColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "543619144")) {
            iSurgeon.surgeon$dispatch("543619144", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.unselectedBorderColor = i;
        }
    }

    public final void setUnselectedBorderWidth(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1488843477")) {
            iSurgeon.surgeon$dispatch("-1488843477", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.unselectedBorderWidth = i;
        }
    }

    public final void setUnsellableBorderColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "510925591")) {
            iSurgeon.surgeon$dispatch("510925591", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.unsellableBorderColor = i;
        }
    }

    public final void setUnsellableDashGap(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "583268769")) {
            iSurgeon.surgeon$dispatch("583268769", new Object[]{this, Float.valueOf(f)});
        } else {
            this.unsellableDashGap = f;
        }
    }

    public final void setUnsellableDashWidth(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "230713489")) {
            iSurgeon.surgeon$dispatch("230713489", new Object[]{this, Float.valueOf(f)});
        } else {
            this.unsellableDashWidth = f;
        }
    }

    public final void setUnsellableSelectedBorderColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1334969596")) {
            iSurgeon.surgeon$dispatch("1334969596", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.unsellableSelectedBorderColor = i;
        }
    }

    public void updateState(boolean isSelected, boolean isEnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1698804218")) {
            iSurgeon.surgeon$dispatch("-1698804218", new Object[]{this, Boolean.valueOf(isSelected), Boolean.valueOf(isEnable)});
            return;
        }
        TextView textView = this.a;
        textView.setPaintFlags(textView.getPaintFlags() & (-17));
        GradientDrawable gradientDrawable = this.b;
        if (isEnable) {
            setAlpha(1.0f);
            setClickable(true);
            gradientDrawable.setStroke(isSelected ? this.selectedBorderWidth : this.unselectedBorderWidth, isSelected ? this.selectedBorderColor : this.unselectedBorderColor);
            return;
        }
        setAlpha(this.disabledAlpha);
        setClickable(true);
        gradientDrawable.setStroke(isSelected ? this.selectedBorderWidth : this.unselectedBorderWidth, isSelected ? this.unsellableSelectedBorderColor : this.unsellableBorderColor, this.unsellableDashWidth, this.unsellableDashGap);
    }
}
