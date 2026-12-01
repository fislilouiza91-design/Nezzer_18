package com.ahe.android.hybridengine;

import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean a(@NotNull AHEWidgetNode aHEWidgetNode, @Nullable AHEWidgetNode aHEWidgetNode2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-153176067")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-153176067", new Object[]{this, aHEWidgetNode, aHEWidgetNode2})).booleanValue();
        }
        return (aHEWidgetNode2 != null && aHEWidgetNode.getWeight() == aHEWidgetNode2.getWeight() && aHEWidgetNode.getVisibility() == aHEWidgetNode2.getVisibility() && (aHEWidgetNode.getWeight() == 0.0d || aHEWidgetNode.getLayoutWidth() != 0 || aHEWidgetNode.getLayoutHeight() == aHEWidgetNode2.getLayoutHeight()) && ((aHEWidgetNode.getWeight() == 0.0d || aHEWidgetNode.getLayoutHeight() != 0 || aHEWidgetNode.getLayoutWidth() == aHEWidgetNode2.getLayoutWidth()) && aHEWidgetNode.getLayoutWidth() == aHEWidgetNode2.getLayoutWidth() && aHEWidgetNode.getLayoutHeight() == aHEWidgetNode2.getLayoutHeight() && aHEWidgetNode.getMarginBottom() == aHEWidgetNode2.getMarginBottom() && aHEWidgetNode.getMarginLeft() == aHEWidgetNode2.getMarginLeft() && aHEWidgetNode.getMarginTop() == aHEWidgetNode2.getMarginTop() && aHEWidgetNode.getMarginRight() == aHEWidgetNode2.getMarginRight() && aHEWidgetNode.getPaddingLeft() == aHEWidgetNode2.getPaddingLeft() && aHEWidgetNode.getPaddingRight() == aHEWidgetNode2.getPaddingRight() && aHEWidgetNode.getPaddingTop() == aHEWidgetNode2.getPaddingTop() && aHEWidgetNode.getPaddingBottom() == aHEWidgetNode2.getPaddingBottom() && aHEWidgetNode.getCornerRadius() == aHEWidgetNode2.getCornerRadius() && aHEWidgetNode.getCornerRadiusLeftBottom() == aHEWidgetNode2.getCornerRadiusLeftBottom() && aHEWidgetNode.getCornerRadiusRightBottom() == aHEWidgetNode2.getCornerRadiusRightBottom() && aHEWidgetNode.getCornerRadiusLeftTop() == aHEWidgetNode2.getCornerRadiusLeftTop() && aHEWidgetNode.getCornerRadiusRightTop() == aHEWidgetNode2.getCornerRadiusRightTop() && aHEWidgetNode.getChildGravity() == aHEWidgetNode2.getChildGravity() && aHEWidgetNode.getLayoutGravity() == aHEWidgetNode2.getLayoutGravity() && aHEWidgetNode.getBackGroundColor() == aHEWidgetNode2.getBackGroundColor() && aHEWidgetNode.getDirection() == aHEWidgetNode2.getDirection() && aHEWidgetNode.getAlpha() == aHEWidgetNode2.getAlpha() && aHEWidgetNode.getFlexGrow() == 0.0d && aHEWidgetNode2.getFlexGrow() == 0.0d && aHEWidgetNode.getFlexShrink() == 0.0d && aHEWidgetNode2.getFlexShrink() == 0.0d && aHEWidgetNode.getAlignSelf() != 4 && aHEWidgetNode2.getAlignSelf() != 4 && aHEWidgetNode.getFlexBasis() == aHEWidgetNode2.getFlexBasis() && aHEWidgetNode.getAlignSelf() == aHEWidgetNode2.getAlignSelf())) ? false : true;
    }
}
