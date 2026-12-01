package com.aliexpress.component.photopickerv2.views.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import com.aliexpress.component.photopickerv2.bean.ImageSet;
import com.aliexpress.component.photopickerv2.bean.selectconfig.BaseSelectConfig;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class PickerControllerView extends PBaseLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public PickerControllerView(Context context) {
        super(context);
    }

    public abstract View getCanClickToCompleteView();

    public abstract View getCanClickToIntentPreviewView();

    public abstract View getCanClickToToggleFolderListView();

    public abstract int getViewHeight();

    public boolean isAddInParent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2134640386")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2134640386", new Object[]{this})).booleanValue();
        }
        return getViewHeight() > 0;
    }

    public abstract void onImageSetSelected(ImageSet imageSet);

    public abstract void onTransitImageSet(boolean z);

    public abstract void refreshCompleteViewState(ArrayList<ImageItem> arrayList, BaseSelectConfig baseSelectConfig);

    public abstract void setTitle(String str);

    public PickerControllerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PickerControllerView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
