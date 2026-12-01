package com.aliexpress.component.photopickerv2.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import com.aliexpress.component.photopickerv2.bean.PickerError;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class OnStringCompleteListener extends OnPickerCompleteListener<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.component.photopickerv2.data.OnPickerCompleteListener, com.aliexpress.component.photopickerv2.data.OnImagePickCompleteListener
    public void onImagePickComplete(ArrayList<ImageItem> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1729826549")) {
            iSurgeon.surgeon$dispatch("-1729826549", new Object[]{this, arrayList});
        } else {
            onPickComplete(onTransit2(arrayList));
        }
    }

    @Override // com.aliexpress.component.photopickerv2.data.OnPickerCompleteListener
    public abstract void onPickComplete(String str);

    @Override // com.aliexpress.component.photopickerv2.data.OnPickerCompleteListener, com.aliexpress.component.photopickerv2.data.OnImagePickCompleteListener2
    public void onPickFailed(PickerError pickerError) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1167570310")) {
            iSurgeon.surgeon$dispatch("-1167570310", new Object[]{this, pickerError});
        }
    }

    @Override // com.aliexpress.component.photopickerv2.data.OnPickerCompleteListener
    public /* bridge */ /* synthetic */ String onTransit(ArrayList arrayList) {
        return onTransit2((ArrayList<ImageItem>) arrayList);
    }

    @Override // com.aliexpress.component.photopickerv2.data.OnPickerCompleteListener
    /* JADX INFO: renamed from: onTransit, reason: avoid collision after fix types in other method */
    public String onTransit2(ArrayList<ImageItem> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-562834665")) {
            return (String) iSurgeon.surgeon$dispatch("-562834665", new Object[]{this, arrayList});
        }
        if (arrayList.size() <= 0 || arrayList.get(0) == null) {
            return null;
        }
        return arrayList.get(0).path;
    }
}
