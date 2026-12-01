package com.aliexpress.android.globalhouyiadapter;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.norm.ITrackLogAdapter;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class s implements ITrackLogAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.globalhouyi.norm.ILogAdapter
    public final void Logd(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1096911113")) {
            iSurgeon.surgeon$dispatch("1096911113", new Object[]{this, str, objArr});
        }
    }

    @Override // com.aliexpress.android.globalhouyi.norm.ILogAdapter
    public final void Loge(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-838749174")) {
            iSurgeon.surgeon$dispatch("-838749174", new Object[]{this, str, objArr});
        }
    }

    @Override // com.aliexpress.android.globalhouyi.norm.ILogAdapter
    public final void Logi(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "8544270")) {
            iSurgeon.surgeon$dispatch("8544270", new Object[]{this, str, objArr});
        }
    }

    @Override // com.aliexpress.android.globalhouyi.norm.ITrackLogAdapter
    public final void Loge(boolean z, String str, String str2, String str3, String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-443923361")) {
            iSurgeon.surgeon$dispatch("-443923361", new Object[]{this, Boolean.valueOf(z), str, str2, str3, str4});
            return;
        }
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(", category: ");
            sb.append(str2);
            sb.append(", uuid: ");
            sb.append(str3);
            LogUtil.e("AETrackLogAdapter", a0.b(sb, ", ", str4), new Object[0]);
        }
    }

    @Override // com.aliexpress.android.globalhouyi.norm.ITrackLogAdapter
    public final void Logi(boolean z, String str, String str2, String str3, String str4, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "153809902")) {
            iSurgeon.surgeon$dispatch("153809902", new Object[]{this, Boolean.valueOf(z), str, str2, str3, str4, objArr});
            return;
        }
        if (z) {
            if (objArr != null) {
                try {
                    if (objArr.length != 0) {
                        str4 = String.format(str4, objArr);
                    }
                } catch (Throwable th) {
                    c40.l.b("AETrackLogAdapter_Logi", th);
                    LogUtil.e("AETrackLogAdapter", th, new Object[0]);
                    str4 = null;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(", category: ");
            sb.append(str2);
            sb.append(", uuid: ");
            sb.append(str3);
            LogUtil.i("AETrackLogAdapter", a0.b(sb, ", ", str4), new Object[0]);
        }
    }
}
