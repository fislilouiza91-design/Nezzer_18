package com.aliexpress.module.addon.service;

import android.content.Context;
import com.alibaba.droid.ripper.c;
import com.aliexpress.module.addon.service.floor.ICardFloorContainer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class IAddOnService extends c {
    public abstract ICardFloorContainer getCardFloorContainer(Context context);
}
