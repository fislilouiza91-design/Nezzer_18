package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAeAutoBreakNativeLinearLayout extends AHEAeNativeLinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean d;

    public AHEAeAutoBreakNativeLinearLayout(Context context) {
        super(context);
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
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1316670362")) {
            iSurgeon.surgeon$dispatch("-1316670362", new Object[]{this, Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
            return;
        }
        if (getOrientation() == 0) {
            this.d = true;
        } else {
            this.d = false;
        }
        int childCount = getChildCount();
        if (childCount == 1 || !this.d) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            AHEWidgetNode aHEWidgetNode = (AHEWidgetNode) childAt.getTag(AHEWidgetNode.TAG_WIDGET_NODE);
            int measuredWidth2 = aHEWidgetNode.getMeasuredWidth();
            aHEWidgetNode.getLeft();
            if (measuredWidth2 == 0) {
                aHEWidgetNode.setVisibility(8);
                childAt.setVisibility(8);
            } else {
                AHEWidgetNode aHEWidgetNodeDeepClone = aHEWidgetNode.deepClone(aHEWidgetNode.getAHERuntimeContext());
                aHEWidgetNodeDeepClone.measure(-1, -2);
                if (measuredWidth2 < aHEWidgetNodeDeepClone.getMeasuredWidth()) {
                    aHEWidgetNode.setVisibility(8);
                    childAt.setVisibility(8);
                }
            }
            childAt.layout(aHEWidgetNode.getLeft(), aHEWidgetNode.getTop(), aHEWidgetNode.getMeasuredWidth() + aHEWidgetNode.getLeft(), aHEWidgetNode.getMeasuredHeight() + aHEWidgetNode.getTop());
        }
    }

    public AHEAeAutoBreakNativeLinearLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AHEAeAutoBreakNativeLinearLayout(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
