package com.aliexpress.module.imsdk.api.pojo;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class NotificationTypeListResultV2 implements Serializable {
    public List<NotificationTypeDetail> result;

    public static class NotificationTypeDetail implements Serializable {
        public String channel;
        public List<SubNotificationTypeDetail> channels;
        public Date gmtCreate;
        public String iconURL;
        public String name;
        public String title;
        public String type;
        public long unreadCount;
    }

    public static class SubNotificationTypeDetail implements Serializable {
        public String channel;
        public Date gmtCreate;
        public String iconURL;
        public String name;
        public String title;
        public String type;
        public long unreadCount;
    }
}
