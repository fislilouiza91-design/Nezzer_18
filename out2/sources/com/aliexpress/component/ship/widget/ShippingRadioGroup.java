package com.aliexpress.component.ship.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RadioGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\"B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0014¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/aliexpress/component/ship/widget/ShippingRadioGroup;", "Landroid/widget/RadioGroup;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "widthMeasureSpec", "heightMeasureSpec", "Lkotlin/l;", "onMeasure", "(II)V", InitSecurityBridge.BLANK_STRING, "changed", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "Lcom/aliexpress/component/ship/widget/ShippingRadioGroup$a;", "listener", "setOnShippingFromSelectListener", "(Lcom/aliexpress/component/ship/widget/ShippingRadioGroup$a;)V", "index", "initDefauleCheckItem", "(I)V", InitSecurityBridge.BLANK_STRING, "countryName", "checkItem", "(ILjava/lang/String;)V", "a", "component-ship_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ShippingRadioGroup extends RadioGroup {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public interface a {
    }

    public ShippingRadioGroup(@Nullable Context context) {
        this(context, null);
    }

    public final void checkItem(int index, @Nullable String countryName) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "573441016")) {
            iSurgeon.surgeon$dispatch("573441016", new Object[]{this, Integer.valueOf(index), countryName});
        }
    }

    public final void initDefauleCheckItem(int index) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "972687138")) {
            iSurgeon.surgeon$dispatch("972687138", new Object[]{this, Integer.valueOf(index)});
        } else if (index < getChildCount()) {
            View childAt = getChildAt(index);
            i.d(childAt, "null cannot be cast to non-null type com.aliexpress.component.ship.widget.ShippingRadioButton");
            ((ShippingRadioButton) childAt).setDefaultItemChecked();
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l, int t, int r, int b) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1282009789")) {
            iSurgeon.surgeon$dispatch("-1282009789", new Object[]{this, Boolean.valueOf(changed), Integer.valueOf(l), Integer.valueOf(t), Integer.valueOf(r), Integer.valueOf(b)});
            return;
        }
        int childCount = getChildCount();
        int i = r - l;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int i2 = 0;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            i.d(childAt, "null cannot be cast to non-null type com.aliexpress.component.ship.widget.ShippingRadioButton");
            ShippingRadioButton shippingRadioButton = (ShippingRadioButton) childAt;
            int measuredWidth = shippingRadioButton.getMeasuredWidth();
            int measuredHeight = shippingRadioButton.getMeasuredHeight();
            if (i2 < measuredHeight) {
                i2 = measuredHeight;
            }
            if (paddingLeft + measuredWidth > i) {
                paddingLeft = getPaddingLeft();
                paddingTop = com.aliexpress.service.utils.a.a(getContext(), 7.0f) + i2 + paddingTop;
                i2 = 0;
            }
            shippingRadioButton.layout(paddingLeft, paddingTop, paddingLeft + measuredWidth, measuredHeight + paddingTop);
            paddingLeft += com.aliexpress.service.utils.a.a(getContext(), 10.0f) + measuredWidth;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i;
        int i2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2019314863")) {
            iSurgeon.surgeon$dispatch("-2019314863", new Object[]{this, Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec)});
            return;
        }
        int size = (View.MeasureSpec.getSize(widthMeasureSpec) - getPaddingLeft()) - getPaddingRight();
        int size2 = (View.MeasureSpec.getSize(heightMeasureSpec) - getPaddingTop()) - getPaddingBottom();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (getChildAt(0) == null) {
            setMeasuredDimension(size, size2);
            return;
        }
        int dimension = (int) getContext().getResources().getDimension(2131166521);
        int dimension2 = (int) getContext().getResources().getDimension(2131166611);
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < childCount) {
            View childAt = getChildAt(i3);
            i.d(childAt, "null cannot be cast to non-null type com.aliexpress.component.ship.widget.ShippingRadioButton");
            ShippingRadioButton shippingRadioButton = (ShippingRadioButton) childAt;
            shippingRadioButton.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, 0));
            int measuredWidth = shippingRadioButton.getMeasuredWidth();
            int iMax = Math.max(i4, shippingRadioButton.getMeasuredHeight() + dimension2);
            if (paddingLeft + measuredWidth > size) {
                paddingLeft = getPaddingLeft();
                paddingTop += iMax;
                i2 = 0;
            } else {
                i2 = iMax;
            }
            shippingRadioButton.setWidth(measuredWidth);
            paddingLeft += measuredWidth + dimension;
            i3++;
            i5 = iMax;
            i4 = i2;
        }
        if (View.MeasureSpec.getMode(heightMeasureSpec) == 0) {
            size2 = paddingTop + i5;
        } else if (View.MeasureSpec.getMode(heightMeasureSpec) == Integer.MIN_VALUE && (i = paddingTop + i5) < size2) {
            size2 = i;
        }
        setMeasuredDimension(size, size2);
    }

    public final void setOnShippingFromSelectListener(@Nullable a listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "870110934")) {
            iSurgeon.surgeon$dispatch("870110934", new Object[]{this, listener});
        }
    }

    public ShippingRadioGroup(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setOrientation(0);
    }
}
