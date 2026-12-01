package com.taobao.message.opensdk.component.panel.model;

import android.text.TextUtils;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.opensdk.component.panel.helper.ActionEventHelper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ExtendTool extends ActionEventHelper.ActionEvent {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String iconId;
    public int iconResId;
    public boolean isLocalData;
    public boolean isShowNewIcon;
    public String title;

    public ExtendTool(String str, String str2, boolean z, @DrawableRes int i, @NonNull String str3, boolean z2) {
        super(str3);
        this.title = str;
        this.iconId = str2;
        this.iconResId = i;
        this.isShowNewIcon = z;
        this.isLocalData = z2;
    }

    public boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1069271749")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1069271749", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof ExtendTool)) {
            ExtendTool extendTool = (ExtendTool) obj;
            if (TextUtils.equals(extendTool.action(), action()) && TextUtils.equals(extendTool.title, this.title)) {
                return true;
            }
        }
        return false;
    }
}
