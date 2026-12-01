package com.taobao.message.opensdk.component.panel.model;

import androidx.annotation.DrawableRes;
import com.lazada.msg.ui.chattingReport.bean.RemoteExtendTool;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ExtendVO {
    public String action;
    public String iconId;

    @DrawableRes
    public int iconResId;
    public boolean isLocalData;
    public boolean isShowNewIcon;
    public RemoteExtendTool remoteExtendTool;
    public String title;

    public ExtendVO() {
    }

    public ExtendVO(String str, String str2, boolean z) {
        this.title = str;
        this.iconId = str2;
        this.isShowNewIcon = z;
    }

    public ExtendVO(String str, @DrawableRes int i, boolean z) {
        this.title = str;
        this.iconResId = i;
        this.isShowNewIcon = z;
    }
}
