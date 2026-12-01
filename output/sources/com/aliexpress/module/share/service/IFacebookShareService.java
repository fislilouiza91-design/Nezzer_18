package com.aliexpress.module.share.service;

import com.facebook.share.model.ShareLinkContent;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class IFacebookShareService implements Serializable {
    public abstract ShareLinkContent getShareLinkContent(String str, String str2);
}
