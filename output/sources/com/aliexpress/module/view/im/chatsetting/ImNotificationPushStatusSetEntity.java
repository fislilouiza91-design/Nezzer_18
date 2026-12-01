package com.aliexpress.module.view.im.chatsetting;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ImNotificationPushStatusSetEntity implements Serializable {
    public SessionDataBody sessionData;

    public static class SessionDataBody implements Serializable {
        public String isPush;
    }
}
