package com.aliexpress.component.photopicker;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopicker.crop.CropActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PhotoPickerUtils$1 extends BroadcastReceiver {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ Activity val$activity;
    final /* synthetic */ l val$callBack;

    public PhotoPickerUtils$1(Activity activity, l lVar) {
        this.val$activity = activity;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:8:0x0032  */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        byte b12 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "639463575")) {
            iSurgeon.surgeon$dispatch("639463575", new Object[]{this, context, intent});
        }
        l2.a.b(this.val$activity).e(this);
        String action = intent.getAction();
        action.getClass();
        switch (action.hashCode()) {
            case -1014610348:
                if (!action.equals(CropActivity.BROADCAST_CANCEL_ACTION)) {
                    b12 = -1;
                } else {
                    b12 = 0;
                }
                break;
            case -97115466:
                if (!action.equals(CropActivity.BROADCAST_COMPLETE_ACTION)) {
                    b12 = -1;
                } else {
                    b12 = 1;
                }
                break;
            case 1632196334:
                if (!action.equals(CropActivity.BROADCAST_ERROR_ACTION)) {
                    b12 = -1;
                }
                break;
            default:
                b12 = -1;
                break;
        }
        switch (b12) {
            case 1:
                Uri uri = (Uri) intent.getParcelableExtra("outputRect");
                if (uri != null) {
                    new ArrayList().add(uri.getPath());
                }
                break;
        }
    }
}
