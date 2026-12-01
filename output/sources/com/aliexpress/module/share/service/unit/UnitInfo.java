package com.aliexpress.module.share.service.unit;

import android.graphics.drawable.Drawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.share.service.ShareConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class UnitInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean checkInstalled;
    private String className;
    private String displayName;
    private boolean fromMorePage = false;
    private Drawable iconDrawable;
    private String pkgId;

    public String getChannelName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "133161525") ? (String) iSurgeon.surgeon$dispatch("133161525", new Object[]{this}) : ShareConstants.getSnsNameByPkgId(this.pkgId);
    }

    public String getClassName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "427843242") ? (String) iSurgeon.surgeon$dispatch("427843242", new Object[]{this}) : this.className;
    }

    public String getDisplayName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "590475508") ? (String) iSurgeon.surgeon$dispatch("590475508", new Object[]{this}) : this.displayName;
    }

    public Drawable getIconDrawable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1519601248") ? (Drawable) iSurgeon.surgeon$dispatch("1519601248", new Object[]{this}) : this.iconDrawable;
    }

    public String getPkgId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "23355022") ? (String) iSurgeon.surgeon$dispatch("23355022", new Object[]{this}) : this.pkgId;
    }

    public boolean isCheckInstalled() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-702834261") ? ((Boolean) iSurgeon.surgeon$dispatch("-702834261", new Object[]{this})).booleanValue() : this.checkInstalled;
    }

    public boolean isFromMorePage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1698951983") ? ((Boolean) iSurgeon.surgeon$dispatch("1698951983", new Object[]{this})).booleanValue() : this.fromMorePage;
    }

    public void setCheckInstalled(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1887492001")) {
            iSurgeon.surgeon$dispatch("1887492001", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.checkInstalled = z12;
        }
    }

    public void setClassName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1586966260")) {
            iSurgeon.surgeon$dispatch("-1586966260", new Object[]{this, str});
        } else {
            this.className = str;
        }
    }

    public void setDisplayName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1175079678")) {
            iSurgeon.surgeon$dispatch("-1175079678", new Object[]{this, str});
        } else {
            this.displayName = str;
        }
    }

    public void setFromMorePage(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2019623837")) {
            iSurgeon.surgeon$dispatch("2019623837", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.fromMorePage = z12;
        }
    }

    public void setIconDrawable(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1568115378")) {
            iSurgeon.surgeon$dispatch("1568115378", new Object[]{this, drawable});
        } else {
            this.iconDrawable = drawable;
        }
    }

    public void setPkgId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1079594072")) {
            iSurgeon.surgeon$dispatch("-1079594072", new Object[]{this, str});
        } else {
            this.pkgId = str;
        }
    }
}
