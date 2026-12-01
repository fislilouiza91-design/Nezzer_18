package com.aliexpress.component.photopicker;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PhotoPickerUtils$2 extends BroadcastReceiver {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ Activity val$activity;
    final /* synthetic */ l val$callBack;
    final /* synthetic */ IntentFilter val$cropFilter;
    final /* synthetic */ BroadcastReceiver val$cropReceiver;
    final /* synthetic */ boolean val$isChooseOnePhoto;
    final /* synthetic */ boolean val$isNeedCrop;

    public PhotoPickerUtils$2(Activity activity, boolean z, boolean z2, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, l lVar) {
        this.val$activity = activity;
        this.val$isNeedCrop = z;
        this.val$isChooseOnePhoto = z2;
        this.val$cropReceiver = broadcastReceiver;
        this.val$cropFilter = intentFilter;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        ArrayList<String> stringArrayListExtra;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1535216522")) {
            iSurgeon.surgeon$dispatch("-1535216522", new Object[]{this, context, intent});
            return;
        }
        l2.a.b(this.val$activity).e(this);
        String action = intent.getAction();
        action.getClass();
        if (action.equals(PhotoPickerActivity.BROADCAST_COMPLETE_ACTION) && (stringArrayListExtra = intent.getStringArrayListExtra(PhotoPickerActivity.PHOTO_PICKER_LIST)) != null && stringArrayListExtra.size() > 0 && this.val$isNeedCrop && this.val$isChooseOnePhoto && (str = stringArrayListExtra.get(0)) != null && !InitSecurityBridge.BLANK_STRING.equals(str)) {
            Uri uriA = k.a(context);
            l2.a.b(this.val$activity).c(this.val$cropReceiver, this.val$cropFilter);
            com.aliexpress.component.photopicker.crop.a.a(Uri.fromFile(new File(str)), uriA).b(this.val$activity);
        }
    }
}
