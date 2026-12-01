package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEOptimizeImageWidgetNode extends AHEImageWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean hasMeasure = false;
    private boolean needLoad = false;
    private boolean delayLoad = false;

    public class a implements AHEImageWidgetNode.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f5553a;

        public a(String str) {
            this.f5553a = str;
        }

        @Override // com.ahe.android.hybridengine.widget.AHEImageWidgetNode.d
        public final boolean a(AHEImageWidgetNode.f fVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1471805859")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1471805859", new Object[]{this, fVar})).booleanValue();
            }
            AHEOptimizeImageWidgetNode aHEOptimizeImageWidgetNode = AHEOptimizeImageWidgetNode.this;
            boolean z10 = aHEOptimizeImageWidgetNode.hasMeasure;
            String str = this.f5553a;
            if (z10 && (aHEOptimizeImageWidgetNode.getMeasuredHeight() == 0 || aHEOptimizeImageWidgetNode.getMeasuredWidth() == 0)) {
                Drawable drawable = fVar.f5549a;
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > 0) {
                    AHEImageWidgetNode.imageRatioCache.put(str, Double.valueOf(((double) intrinsicWidth) / ((double) intrinsicHeight)));
                }
                aHEOptimizeImageWidgetNode.getAHERuntimeContext().K().requestLayout();
                aHEOptimizeImageWidgetNode.getAHERuntimeContext().K().invalidate();
            } else if (!aHEOptimizeImageWidgetNode.hasMeasure) {
                Drawable drawable2 = fVar.f5549a;
                int intrinsicWidth2 = drawable2.getIntrinsicWidth();
                int intrinsicHeight2 = drawable2.getIntrinsicHeight();
                if (intrinsicHeight2 > 0) {
                    AHEImageWidgetNode.imageRatioCache.put(str, Double.valueOf(((double) intrinsicWidth2) / ((double) intrinsicHeight2)));
                }
            }
            AHEWidgetNode aHEWidgetNodeB0 = aHEOptimizeImageWidgetNode.getAHERuntimeContext().b0();
            if (aHEWidgetNodeB0 instanceof AHEImageWidgetNode) {
                ((AHEImageWidgetNode) aHEWidgetNodeB0).postImageLoadCompleteEvent();
            }
            if (aHEOptimizeImageWidgetNode.hasSnapshotLinked && aHEOptimizeImageWidgetNode.getAHERuntimeContext() != null && aHEOptimizeImageWidgetNode.getAHERuntimeContext().W() != null) {
                aHEOptimizeImageWidgetNode.getAHERuntimeContext().W().a(aHEOptimizeImageWidgetNode.imageUrl, false);
            }
            return false;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void layoutWithOptimize(int i10, int i11, int i12, int i13) {
        View nativeView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2102688347")) {
            iSurgeon.surgeon$dispatch("2102688347", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        if (getVisibility() == 2 || (nativeView = getNativeView()) == null) {
            return;
        }
        if (this.needLoad && this.delayLoad) {
            if (nativeView.getLayoutParams() != null) {
                nativeView.getLayoutParams().width = getMeasuredWidth();
                nativeView.getLayoutParams().height = getMeasuredHeight();
            }
            renderNeedParams(getNativeView().getContext(), getNativeView());
            this.needLoad = false;
        }
        nativeView.layout(i10, i11, i12, i13);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void measureWithOptimize(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "87018305")) {
            iSurgeon.surgeon$dispatch("87018305", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        super.measureWithOptimize(i10, i11);
        View nativeView = getNativeView();
        if (nativeView != null) {
            nativeView.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        }
        this.hasMeasure = true;
        if (!this.needLoad || nativeView == null || this.delayLoad) {
            return;
        }
        if (nativeView.getLayoutParams() != null) {
            nativeView.getLayoutParams().width = getMeasuredWidth();
            nativeView.getLayoutParams().height = getMeasuredHeight();
        }
        renderNeedParams(getNativeView().getContext(), getNativeView());
        this.needLoad = false;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEImageWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2079321416")) {
            iSurgeon.surgeon$dispatch("-2079321416", new Object[]{this, context, view});
            return;
        }
        if (view == null) {
            return;
        }
        this.delayLoad = getAHERuntimeContext().u();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && layoutParams.width > 0 && layoutParams.height > 0 && !this.delayLoad) {
            renderNeedParams(context, view);
        } else if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            renderNeedParams(context, view);
        } else {
            this.needLoad = true;
        }
    }

    public void renderNeedParams(Context context, View view) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "3582688")) {
            iSurgeon.surgeon$dispatch("3582688", new Object[]{this, context, view});
            return;
        }
        ImageView imageView = (ImageView) view;
        int[] iArr = null;
        AHEImageWidgetNode.e eVarDecidedUrlWithExpectedSize = (needDecideWithExpectedSize() && this.decidedUrl == null) ? decidedUrlWithExpectedSize(false) : null;
        if (eVarDecidedUrlWithExpectedSize == null) {
            eVarDecidedUrlWithExpectedSize = buildSimpleImageOption();
        }
        eVarDecidedUrlWithExpectedSize.g(this.transformParams);
        setImageScaleType(imageView, this.scaleType);
        u5.h.a(imageView, this.filterType);
        String darkImageUrl = this.decidedUrl;
        if (darkImageUrl == null) {
            darkImageUrl = (!needHandleDark() || TextUtils.isEmpty(getDarkImageUrl())) ? this.imageUrl : getDarkImageUrl();
        }
        if (TextUtils.isEmpty(darkImageUrl)) {
            Drawable drawable = this.localImageDrawable;
            if (drawable != null) {
                setLocalImage(imageView, drawable);
            } else if (TextUtils.isEmpty(getImageName())) {
                imageView.setImageDrawable(null);
                eVarDecidedUrlWithExpectedSize.f5544f = true;
            } else {
                setLocalRes(imageView, getImageName());
            }
        } else {
            eVarDecidedUrlWithExpectedSize.f5544f = true;
            int layoutWidth = getLayoutWidth();
            int layoutHeight = getLayoutHeight();
            boolean z10 = layoutWidth == -2 && !this.hasAspectRatioAttribute;
            boolean z11 = layoutHeight == -2 && !this.hasAspectRatioAttribute;
            if (z10 || z11) {
                eVarDecidedUrlWithExpectedSize.f5541c = new a(darkImageUrl);
            } else {
                recordImageLoadTime(getAHERuntimeContext(), null, null, eVarDecidedUrlWithExpectedSize);
            }
        }
        if (eVarDecidedUrlWithExpectedSize.f5544f && AHEImageWidgetNode.getDrawableId(context, getPlaceHolderName()) == 0) {
            getPlaceHolder();
        }
        if (this.needSetBackground) {
            setBorderColor(tryFetchDarkModeColor("borderColor", 2, getBorderColor()));
            if (getBorderColor() != 0) {
                getBorderColor();
                eVarDecidedUrlWithExpectedSize.f5542d = true;
            }
            if (getBorderWidth() > 0) {
                getBorderWidth();
                eVarDecidedUrlWithExpectedSize.f5543e = true;
            }
            int cornerRadius = getCornerRadius();
            int cornerRadiusLeftTop = getCornerRadiusLeftTop();
            int cornerRadiusRightTop = getCornerRadiusRightTop();
            int cornerRadiusLeftBottom = getCornerRadiusLeftBottom();
            int cornerRadiusRightBottom = getCornerRadiusRightBottom();
            if (cornerRadius > 0) {
                iArr = new int[]{cornerRadius, cornerRadius, cornerRadius, cornerRadius};
            } else if (cornerRadiusLeftTop > 0 || cornerRadiusRightTop > 0 || cornerRadiusLeftBottom > 0 || cornerRadiusRightBottom > 0 || eVarDecidedUrlWithExpectedSize.f5542d || eVarDecidedUrlWithExpectedSize.f5543e) {
                iArr = new int[]{cornerRadiusLeftTop, cornerRadiusRightTop, cornerRadiusRightBottom, cornerRadiusLeftBottom};
            }
            if (iArr != null) {
                eVarDecidedUrlWithExpectedSize.f5539a = iArr;
            }
        }
        if (getAHERuntimeContext().v() == null || getAHERuntimeContext().v().d() == null) {
            isAutoRelease();
        } else if (isAutoRelease()) {
            getAHERuntimeContext().v().d().u();
        }
        getDarkModeOverlayOpacity();
        isNeedDarkModeOverlay();
        y yVarF = com.ahe.android.hybridengine.j.f(getAHERuntimeContext());
        if (yVarF == null) {
            return;
        }
        try {
            setImagePerformanceOption(imageView, eVarDecidedUrlWithExpectedSize);
        } catch (Throwable th2) {
            b5.a.d(AHEImageWidgetNode.TAG, "setImagePerformanceOption", th2);
        }
        boolean z12 = Thread.currentThread() == Looper.getMainLooper().getThread();
        if (getAHERuntimeContext() == null || getAHERuntimeContext().W() == null || (str = this.imageUrl) == null || str.equals(imageView.getTag(2131362105)) || !z12) {
            this.hasSnapshotLinked = false;
        } else {
            this.hasSnapshotLinked = true;
            getAHERuntimeContext().W().c(this.imageUrl);
        }
        eVarDecidedUrlWithExpectedSize.f5547i = true;
        yVarF.a(imageView, darkImageUrl, eVarDecidedUrlWithExpectedSize);
        imageView.setTag(2131362105, this.imageUrl);
    }
}
