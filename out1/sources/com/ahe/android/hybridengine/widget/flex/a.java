package com.ahe.android.hybridengine.widget.flex;

import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface a {
    int getAlignContent();

    int getAlignItems();

    int getChildHeightMeasureSpec(int i10, int i11, int i12);

    int getChildWidthMeasureSpec(int i10, int i11, int i12);

    int getContainerPaddingBottom();

    int getContainerPaddingEnd();

    int getContainerPaddingLeft();

    int getContainerPaddingRight();

    int getContainerPaddingStart();

    int getContainerPaddingTop();

    int getFlexDirection();

    AHEWidgetNode getFlexItemAt(int i10);

    int getFlexItemCount();

    List<b> getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getMaxLine();

    int getSumOfCrossSize();

    boolean hasFlexProperty();

    boolean isMainAxisDirectionHorizontal();

    void onNewFlexLineAdded(b bVar);

    void setFlexLines(List<b> list);

    void setHasFlexProperty(boolean z10);
}
