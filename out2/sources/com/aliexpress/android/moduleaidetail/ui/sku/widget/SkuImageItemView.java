package com.aliexpress.android.moduleaidetail.ui.sku.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import c60.f;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b;\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000b\u0010\nJ#\u0010\u000e\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0010\u0010\nJ\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R*\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00168\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010!\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00168\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR*\u0010%\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00168\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0018\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001cR*\u0010-\u001a\u00020&2\u0006\u0010\u0007\u001a\u00020&8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00101\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010(\u001a\u0004\b/\u0010*\"\u0004\b0\u0010,R\"\u00105\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0018\u001a\u0004\b3\u0010\u001a\"\u0004\b4\u0010\u001cR\"\u00109\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010\u0018\u001a\u0004\b7\u0010\u001a\"\u0004\b8\u0010\u001cR\"\u0010=\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010\u0018\u001a\u0004\b;\u0010\u001a\"\u0004\b<\u0010\u001cR\"\u0010D\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010H\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010(\u001a\u0004\bF\u0010*\"\u0004\bG\u0010,R\"\u0010L\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010(\u001a\u0004\bJ\u0010*\"\u0004\bK\u0010,R\"\u0010P\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010(\u001a\u0004\bN\u0010*\"\u0004\bO\u0010,R\"\u0010T\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010\u0018\u001a\u0004\bR\u0010\u001a\"\u0004\bS\u0010\u001cR\"\u0010X\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010\u0018\u001a\u0004\bV\u0010\u001a\"\u0004\bW\u0010\u001cR\"\u0010\\\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bY\u0010\u0018\u001a\u0004\bZ\u0010\u001a\"\u0004\b[\u0010\u001cR\"\u0010`\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b]\u0010\u0018\u001a\u0004\b^\u0010\u001a\"\u0004\b_\u0010\u001c¨\u0006a"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/sku/widget/SkuImageItemView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lc60/f;", "value", "Lkotlin/l;", "bind", "(Lc60/f;)V", "renderHotIcon", "Lkotlin/Function1;", "listener", "setOnValueClickListener", "(Lkv1/l;)V", "renderContent", InitSecurityBridge.BLANK_STRING, "isSelected", "isEnable", "updateState", "(ZZ)V", InitSecurityBridge.BLANK_STRING, "g", "I", "getImageWidth", "()I", "setImageWidth", "(I)V", "imageWidth", "h", "getImageHeight", "setImageHeight", "imageHeight", "i", "getImageSize", "setImageSize", "imageSize", InitSecurityBridge.BLANK_STRING, "j", "F", "getCornerRadius", "()F", "setCornerRadius", "(F)V", "cornerRadius", "k", "getInnerCornerRadius", "setInnerCornerRadius", "innerCornerRadius", "l", "getSelectedBorderColor", "setSelectedBorderColor", "selectedBorderColor", "m", "getBorderWidth", "setBorderWidth", "borderWidth", "n", "getInnerWhiteBorderWidth", "setInnerWhiteBorderWidth", "innerWhiteBorderWidth", "o", "Z", "getUseSimpleSelectedBorder", "()Z", "setUseSimpleSelectedBorder", "(Z)V", "useSimpleSelectedBorder", "p", "getDisabledAlpha", "setDisabledAlpha", "disabledAlpha", "q", "getDisabledDashWidth", "setDisabledDashWidth", "disabledDashWidth", "r", "getDisabledDashGap", "setDisabledDashGap", "disabledDashGap", "s", "getDisabledDashStrokeWidth", "setDisabledDashStrokeWidth", "disabledDashStrokeWidth", "t", "getDisabledWhiteBufferWidth", "setDisabledWhiteBufferWidth", "disabledWhiteBufferWidth", "u", "getDisabledUnselectedBorderColor", "setDisabledUnselectedBorderColor", "disabledUnselectedBorderColor", "v", "getDisabledSelectedBorderColor", "setDisabledSelectedBorderColor", "disabledSelectedBorderColor", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class SkuImageItemView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RemoteImageView a;

    @NotNull
    public final View b;

    @NotNull
    public final View c;

    @NotNull
    public final View d;

    @NotNull
    public final View e;

    @NotNull
    public final RemoteImageView f;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int imageWidth;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public int imageHeight;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int imageSize;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public float cornerRadius;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public float innerCornerRadius;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int selectedBorderColor;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public int borderWidth;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public int innerWhiteBorderWidth;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public boolean useSimpleSelectedBorder;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public float disabledAlpha;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public float disabledDashWidth;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public float disabledDashGap;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public int disabledDashStrokeWidth;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public int disabledWhiteBufferWidth;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @ColorInt
    public int disabledUnselectedBorderColor;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @ColorInt
    public int disabledSelectedBorderColor;

    @Nullable
    public l<? super f, kotlin.l> w;

    @Nullable
    public f x;

    public static final class a extends ViewOutlineProvider {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(@NotNull View view, @NotNull Outline outline) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-767657624")) {
                iSurgeon.surgeon$dispatch("-767657624", new Object[]{this, view, outline});
                return;
            }
            i.f(view, "view");
            i.f(outline, "outline");
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), SkuImageItemView.this.getCornerRadius());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkuImageItemView(@NotNull Context context) {
        super(context);
        i.f(context, "context");
        this.imageWidth = (int) b(44.0f);
        this.imageHeight = (int) b(44.0f);
        this.imageSize = (int) b(44.0f);
        this.cornerRadius = b(4.0f);
        this.innerCornerRadius = b(2.5f);
        this.selectedBorderColor = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
        this.borderWidth = (int) b(1.5f);
        this.innerWhiteBorderWidth = (int) b(1.5f);
        this.disabledAlpha = 0.5f;
        this.disabledDashWidth = b(2.0f);
        this.disabledDashGap = b(2.0f);
        this.disabledDashStrokeWidth = (int) b(1.5f);
        this.disabledWhiteBufferWidth = (int) b(3.0f);
        this.disabledUnselectedBorderColor = Color.parseColor("#40000000");
        this.disabledSelectedBorderColor = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
        setLayoutParams(new FrameLayout.LayoutParams(this.imageWidth, this.imageHeight));
        LayoutInflater.from(context).inflate(2131559600, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131363550);
        i.e(viewFindViewById, "findViewById(R.id.fl_sku_content)");
        this.e = viewFindViewById;
        RemoteImageView remoteImageViewFindViewById = findViewById(2131364409);
        i.e(remoteImageViewFindViewById, "findViewById(R.id.iv_sku_image)");
        this.a = remoteImageViewFindViewById;
        View viewFindViewById2 = findViewById(2131368250);
        i.e(viewFindViewById2, "findViewById(R.id.v_sku_color)");
        this.b = viewFindViewById2;
        View viewFindViewById3 = findViewById(2131368253);
        i.e(viewFindViewById3, "findViewById(R.id.v_sku_mask)");
        this.c = viewFindViewById3;
        RemoteImageView remoteImageViewFindViewById2 = findViewById(2131364408);
        i.e(remoteImageViewFindViewById2, "findViewById(R.id.iv_sku_hot_icon)");
        this.f = remoteImageViewFindViewById2;
        View viewFindViewById4 = findViewById(2131368249);
        i.e(viewFindViewById4, "findViewById(R.id.v_sku_border)");
        this.d = viewFindViewById4;
        viewFindViewById4.setBackground(null);
        setClipChildren(false);
        setClipToPadding(false);
        viewFindViewById.setClipToOutline(true);
        viewFindViewById.setOutlineProvider(new a());
        setForeground(null);
        setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.sku.widget.a(this, 0));
    }

    public static void a(SkuImageItemView skuImageItemView, View view) {
        l<? super f, kotlin.l> lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1922610523")) {
            iSurgeon.surgeon$dispatch("1922610523", new Object[]{skuImageItemView, view});
            return;
        }
        f fVar = skuImageItemView.x;
        if (fVar == null || (lVar = skuImageItemView.w) == null) {
            return;
        }
        lVar.invoke(fVar);
    }

    public final float b(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2106283272") ? ((Float) iSurgeon.surgeon$dispatch("2106283272", new Object[]{this, Float.valueOf(f)})).floatValue() : f * getResources().getDisplayMetrics().density;
    }

    public void bind(@NotNull f value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-920998076")) {
            iSurgeon.surgeon$dispatch("-920998076", new Object[]{this, value});
            return;
        }
        i.f(value, "value");
        this.x = value;
        renderContent(value);
        updateState(value.o(), value.m());
        renderHotIcon(value);
    }

    public final int getBorderWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1431643741") ? ((Integer) iSurgeon.surgeon$dispatch("-1431643741", new Object[]{this})).intValue() : this.borderWidth;
    }

    public final float getCornerRadius() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "456170473") ? ((Float) iSurgeon.surgeon$dispatch("456170473", new Object[]{this})).floatValue() : this.cornerRadius;
    }

    public final float getDisabledAlpha() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2110358504") ? ((Float) iSurgeon.surgeon$dispatch("-2110358504", new Object[]{this})).floatValue() : this.disabledAlpha;
    }

    public final float getDisabledDashGap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1526464914") ? ((Float) iSurgeon.surgeon$dispatch("1526464914", new Object[]{this})).floatValue() : this.disabledDashGap;
    }

    public final int getDisabledDashStrokeWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1211732995") ? ((Integer) iSurgeon.surgeon$dispatch("-1211732995", new Object[]{this})).intValue() : this.disabledDashStrokeWidth;
    }

    public final float getDisabledDashWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1592289310") ? ((Float) iSurgeon.surgeon$dispatch("-1592289310", new Object[]{this})).floatValue() : this.disabledDashWidth;
    }

    public final int getDisabledSelectedBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1725283843") ? ((Integer) iSurgeon.surgeon$dispatch("-1725283843", new Object[]{this})).intValue() : this.disabledSelectedBorderColor;
    }

    public final int getDisabledUnselectedBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2006411158") ? ((Integer) iSurgeon.surgeon$dispatch("2006411158", new Object[]{this})).intValue() : this.disabledUnselectedBorderColor;
    }

    public final int getDisabledWhiteBufferWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1713795418") ? ((Integer) iSurgeon.surgeon$dispatch("1713795418", new Object[]{this})).intValue() : this.disabledWhiteBufferWidth;
    }

    public final int getImageHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1775726789") ? ((Integer) iSurgeon.surgeon$dispatch("-1775726789", new Object[]{this})).intValue() : this.imageHeight;
    }

    public final int getImageSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1966184287") ? ((Integer) iSurgeon.surgeon$dispatch("-1966184287", new Object[]{this})).intValue() : this.imageSize;
    }

    public final int getImageWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1240019528") ? ((Integer) iSurgeon.surgeon$dispatch("1240019528", new Object[]{this})).intValue() : this.imageWidth;
    }

    public final float getInnerCornerRadius() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "497397565") ? ((Float) iSurgeon.surgeon$dispatch("497397565", new Object[]{this})).floatValue() : this.innerCornerRadius;
    }

    public final int getInnerWhiteBorderWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1498700362") ? ((Integer) iSurgeon.surgeon$dispatch("-1498700362", new Object[]{this})).intValue() : this.innerWhiteBorderWidth;
    }

    public final int getSelectedBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1324489375") ? ((Integer) iSurgeon.surgeon$dispatch("-1324489375", new Object[]{this})).intValue() : this.selectedBorderColor;
    }

    public final boolean getUseSimpleSelectedBorder() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "858577998") ? ((Boolean) iSurgeon.surgeon$dispatch("858577998", new Object[]{this})).booleanValue() : this.useSimpleSelectedBorder;
    }

    public void renderContent(@NotNull f value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-989140704")) {
            iSurgeon.surgeon$dispatch("-989140704", new Object[]{this, value});
            return;
        }
        i.f(value, "value");
        String strG = value.g();
        String strC = value.c();
        RemoteImageView remoteImageView = this.a;
        View view = this.b;
        if (strG != null && strG.length() != 0) {
            remoteImageView.setVisibility(0);
            view.setVisibility(8);
            view.setBackgroundColor(0);
            remoteImageView.load(strG);
            return;
        }
        if (strC == null || strC.length() == 0) {
            remoteImageView.setVisibility(8);
            view.setVisibility(8);
            remoteImageView.setImageDrawable((Drawable) null);
            view.setBackgroundColor(0);
            return;
        }
        remoteImageView.setVisibility(8);
        view.setVisibility(0);
        remoteImageView.setImageDrawable((Drawable) null);
        try {
            view.setBackgroundColor(Color.parseColor(strC));
        } catch (IllegalArgumentException unused) {
            view.setBackgroundColor(-7829368);
        }
    }

    public void renderHotIcon(@NotNull f value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-931603629")) {
            iSurgeon.surgeon$dispatch("-931603629", new Object[]{this, value});
            return;
        }
        i.f(value, "value");
        String strF = value.f();
        boolean zN = value.n();
        RemoteImageView remoteImageView = this.f;
        if (!zN || strF == null || strF.length() == 0) {
            remoteImageView.setVisibility(8);
        } else {
            remoteImageView.setVisibility(0);
            remoteImageView.load(strF);
        }
    }

    public final void setBorderWidth(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-511219513")) {
            iSurgeon.surgeon$dispatch("-511219513", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.borderWidth = i;
        }
    }

    public final void setCornerRadius(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-287318029")) {
            iSurgeon.surgeon$dispatch("-287318029", new Object[]{this, Float.valueOf(f)});
        } else {
            this.cornerRadius = f;
            this.e.invalidateOutline();
        }
    }

    public final void setDisabledAlpha(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1607500532")) {
            iSurgeon.surgeon$dispatch("-1607500532", new Object[]{this, Float.valueOf(f)});
        } else {
            this.disabledAlpha = f;
        }
    }

    public final void setDisabledDashGap(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1388927442")) {
            iSurgeon.surgeon$dispatch("1388927442", new Object[]{this, Float.valueOf(f)});
        } else {
            this.disabledDashGap = f;
        }
    }

    public final void setDisabledDashStrokeWidth(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1226806189")) {
            iSurgeon.surgeon$dispatch("1226806189", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.disabledDashStrokeWidth = i;
        }
    }

    public final void setDisabledDashWidth(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1374584962")) {
            iSurgeon.surgeon$dispatch("1374584962", new Object[]{this, Float.valueOf(f)});
        } else {
            this.disabledDashWidth = f;
        }
    }

    public final void setDisabledSelectedBorderColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1771807661")) {
            iSurgeon.surgeon$dispatch("1771807661", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.disabledSelectedBorderColor = i;
        }
    }

    public final void setDisabledUnselectedBorderColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-296967116")) {
            iSurgeon.surgeon$dispatch("-296967116", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.disabledUnselectedBorderColor = i;
        }
    }

    public final void setDisabledWhiteBufferWidth(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1502712200")) {
            iSurgeon.surgeon$dispatch("1502712200", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.disabledWhiteBufferWidth = i;
        }
    }

    public final void setImageHeight(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1707107887")) {
            iSurgeon.surgeon$dispatch("1707107887", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        this.imageHeight = i;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i;
            setLayoutParams(layoutParams);
        }
    }

    public final void setImageSize(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1641383561")) {
            iSurgeon.surgeon$dispatch("1641383561", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        this.imageSize = i;
        setImageWidth(i);
        setImageHeight(i);
    }

    public final void setImageWidth(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1154223270")) {
            iSurgeon.surgeon$dispatch("-1154223270", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        this.imageWidth = i;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i;
            setLayoutParams(layoutParams);
        }
    }

    public final void setInnerCornerRadius(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1730368647")) {
            iSurgeon.surgeon$dispatch("1730368647", new Object[]{this, Float.valueOf(f)});
        } else {
            this.innerCornerRadius = f;
        }
    }

    public final void setInnerWhiteBorderWidth(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2023087636")) {
            iSurgeon.surgeon$dispatch("2023087636", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.innerWhiteBorderWidth = i;
        }
    }

    public final void setOnValueClickListener(@Nullable l<? super f, kotlin.l> listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1185361936")) {
            iSurgeon.surgeon$dispatch("-1185361936", new Object[]{this, listener});
        } else {
            this.w = listener;
        }
    }

    public final void setSelectedBorderColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2032197431")) {
            iSurgeon.surgeon$dispatch("-2032197431", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.selectedBorderColor = i;
        }
    }

    public final void setUseSimpleSelectedBorder(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "981953342")) {
            iSurgeon.surgeon$dispatch("981953342", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.useSimpleSelectedBorder = z;
        }
    }

    public void updateState(boolean isSelected, boolean isEnable) {
        Drawable layerDrawable;
        Drawable layerDrawable2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "815885326")) {
            iSurgeon.surgeon$dispatch("815885326", new Object[]{this, Boolean.valueOf(isSelected), Boolean.valueOf(isEnable)});
            return;
        }
        View view = this.d;
        View view2 = this.c;
        if (!isEnable) {
            setAlpha(this.disabledAlpha);
            setClickable(true);
            view2.setVisibility(0);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1308717144")) {
                layerDrawable = (Drawable) iSurgeon2.surgeon$dispatch("-1308717144", new Object[]{this, Boolean.valueOf(isSelected)});
            } else {
                int i = isSelected ? this.disabledSelectedBorderColor : this.disabledUnselectedBorderColor;
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(this.cornerRadius);
                gradientDrawable.setColor(0);
                gradientDrawable.setStroke(this.disabledWhiteBufferWidth, -1);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(this.cornerRadius);
                gradientDrawable2.setColor(0);
                gradientDrawable2.setStroke(this.disabledDashStrokeWidth, i, this.disabledDashWidth, this.disabledDashGap);
                layerDrawable = new LayerDrawable(new GradientDrawable[]{gradientDrawable, gradientDrawable2});
            }
            view.setBackground(layerDrawable);
            return;
        }
        setAlpha(1.0f);
        setClickable(true);
        view2.setVisibility(8);
        if (!isSelected) {
            layerDrawable2 = null;
        } else if (this.useSimpleSelectedBorder) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "253222941")) {
                layerDrawable2 = (Drawable) iSurgeon3.surgeon$dispatch("253222941", new Object[]{this});
            } else {
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setCornerRadius(this.cornerRadius);
                gradientDrawable3.setColor(0);
                gradientDrawable3.setStroke(this.borderWidth, this.selectedBorderColor);
                layerDrawable2 = gradientDrawable3;
            }
        } else {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1005868972")) {
                layerDrawable2 = (Drawable) iSurgeon4.surgeon$dispatch("1005868972", new Object[]{this});
            } else {
                GradientDrawable gradientDrawable4 = new GradientDrawable();
                gradientDrawable4.setCornerRadius(this.cornerRadius);
                gradientDrawable4.setColor(0);
                gradientDrawable4.setStroke(this.borderWidth, this.selectedBorderColor);
                GradientDrawable gradientDrawable5 = new GradientDrawable();
                gradientDrawable5.setCornerRadius(this.innerCornerRadius);
                gradientDrawable5.setColor(0);
                gradientDrawable5.setStroke(this.innerWhiteBorderWidth, -1);
                int i2 = this.borderWidth;
                layerDrawable2 = new LayerDrawable(new Drawable[]{gradientDrawable4, new InsetDrawable((Drawable) gradientDrawable5, i2, i2, i2, i2)});
            }
        }
        view.setBackground(layerDrawable2);
    }
}
