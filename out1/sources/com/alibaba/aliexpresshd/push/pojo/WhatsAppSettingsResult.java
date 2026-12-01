package com.alibaba.aliexpresshd.push.pojo;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WhatsAppSettingsResult {
    public SettingResult data;

    public static class PhoneInfo implements Serializable {
        public String phoneBindStatus;
        public String phoneNo;
        public String phoneNoText;
    }

    public static class SettingResult implements Serializable {
        public PhoneInfo headInfo;
        public ArrayList<SubscribeStatusItem> subscribeStatusList;
    }

    public static class SubscribeStatusItem implements Serializable {
        public String needPop;
        public String subCode;
        public String subTitle;
        public String subscribeStatus;
        public String title;
    }
}
