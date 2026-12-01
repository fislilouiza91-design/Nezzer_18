package com.aliexpress.component.photopickerv2.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import com.aliexpress.component.photopickerv2.bean.PickerError;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class OnStringListCompleteListener extends OnPickerCompleteListener<ArrayList<String>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.component.photopickerv2.data.OnPickerCompleteListener, com.aliexpress.component.photopickerv2.data.OnImagePickCompleteListener
    public void onImagePickComplete(ArrayList<ImageItem> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1871484429")) {
            iSurgeon.surgeon$dispatch("1871484429", new Object[]{this, arrayList});
        } else {
            onPickComplete(onTransit2(arrayList));
        }
    }

    @Override // com.aliexpress.component.photopickerv2.data.OnPickerCompleteListener
    public abstract void onPickComplete(ArrayList<String> arrayList);

    @Override // com.aliexpress.component.photopickerv2.data.OnPickerCompleteListener, com.aliexpress.component.photopickerv2.data.OnImagePickCompleteListener2
    public void onPickFailed(PickerError pickerError) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-451404616")) {
            iSurgeon.surgeon$dispatch("-451404616", new Object[]{this, pickerError});
        }
    }

    @Override // com.aliexpress.component.photopickerv2.data.OnPickerCompleteListener
    public /* bridge */ /* synthetic */ ArrayList<String> onTransit(ArrayList arrayList) {
        return onTransit2((ArrayList<ImageItem>) arrayList);
    }

    @Override // com.aliexpress.component.photopickerv2.data.OnPickerCompleteListener
    /* JADX INFO: renamed from: onTransit, reason: avoid collision after fix types in other method */
    public ArrayList<String> onTransit2(ArrayList<ImageItem> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "169420933")) {
            return (ArrayList) iSurgeon.surgeon$dispatch("169420933", new Object[]{this, arrayList});
        }
        ArrayList<String> arrayList2 = new ArrayList<>();
        Iterator<ImageItem> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().path);
        }
        return arrayList2;
    }
}
