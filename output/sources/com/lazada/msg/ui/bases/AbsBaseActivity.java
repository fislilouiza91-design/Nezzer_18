package com.lazada.msg.ui.bases;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import lm1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class AbsBaseActivity extends Activity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-605530342")) {
            iSurgeon.surgeon$dispatch("-605530342", new Object[]{this, context});
        } else {
            super.attachBaseContext(i.a(context, ConfigManager.getInstance().getLocalLanguage()));
        }
    }

    public int getStatusHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1921759989")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1921759989", new Object[]{this})).intValue();
        }
        int identifier = getApplicationContext().getResources().getIdentifier("status_bar_height", Constants.DefType.DEF_TYPE_DIMEN, "android");
        if (identifier > 0) {
            return getApplicationContext().getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    @Override // android.app.Activity
    public void onActivityResult(int i12, int i13, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-843006475")) {
            iSurgeon.surgeon$dispatch("-843006475", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), intent});
        } else {
            super.onActivityResult(i12, i13, intent);
        }
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1709277204")) {
            iSurgeon.surgeon$dispatch("-1709277204", new Object[]{this, bundle});
        } else {
            super.onCreate(bundle);
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "365616172")) {
            iSurgeon.surgeon$dispatch("365616172", new Object[]{this});
        } else {
            super.onDestroy();
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-884602089")) {
            iSurgeon.surgeon$dispatch("-884602089", new Object[]{this});
        } else {
            super.onResume();
        }
    }

    public void setStatusBarTranslucent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1256515571")) {
            iSurgeon.surgeon$dispatch("-1256515571", new Object[]{this});
        } else {
            if (Build.VERSION.SDK_INT >= 35) {
                return;
            }
            getWindow().getAttributes().flags |= 67108864;
        }
    }
}
