package com.alibaba.aliexpresshd.push.pojo;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class NotificationSettingsResult {
    public SettingResult data;

    public static class ChannelItem implements Serializable {
        public String channelTitle;
        public String channelType;
        public String statusType;
        public String subPageTitle;
    }

    public static class HeadInfo implements Serializable {
        public String pageTitle;
        public String phoneBindPrivacyPolicy;
        public String phoneBindStatus;
    }

    public static class SettingResult implements Serializable {
        public ArrayList<ChannelItem> channelList;
        public HeadInfo headInfo;
    }
}
