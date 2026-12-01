package com.taobao.message.uicommon.model;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.AnimRes;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.uicommon.listener.OnPageBackListener;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PageInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int TYPE_INTENT = 0;
    public static final int TYPE_URI = 1;
    public OnPageBackListener backListener;
    public Bundle bundle;

    @AnimRes
    public int enterAnimRes;

    @AnimRes
    public int exitAnimRes;
    public Intent intent;
    public boolean isRequest;
    public boolean isUseBaseAnim;
    public boolean isUseDefaultBaseAnim;
    public Object object;
    public int requestCode;
    public int type;
    public Uri uri;
    public String url;

    public PageInfo() {
        this.isUseBaseAnim = true;
        this.isUseDefaultBaseAnim = true;
    }

    public void setAnim(@AnimRes int i, @AnimRes int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "676381098")) {
            iSurgeon.surgeon$dispatch("676381098", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        this.enterAnimRes = i;
        this.exitAnimRes = i2;
        this.isUseBaseAnim = true;
        this.isUseDefaultBaseAnim = false;
    }

    public void setRequest(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1775484483")) {
            iSurgeon.surgeon$dispatch("1775484483", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.requestCode = i;
            this.isRequest = true;
        }
    }

    public PageInfo(Uri uri, Bundle bundle) {
        this.isUseBaseAnim = true;
        this.isUseDefaultBaseAnim = true;
        this.type = 1;
        this.uri = uri;
        this.bundle = bundle;
    }

    public PageInfo(String str, Bundle bundle) {
        this.isUseBaseAnim = true;
        this.isUseDefaultBaseAnim = true;
        this.type = 1;
        this.url = str;
        this.bundle = bundle;
    }

    public PageInfo(Intent intent) {
        this.isUseBaseAnim = true;
        this.isUseDefaultBaseAnim = true;
        this.type = 0;
        this.intent = intent;
    }
}
