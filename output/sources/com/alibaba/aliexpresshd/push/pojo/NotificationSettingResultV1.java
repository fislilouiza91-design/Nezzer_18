package com.alibaba.aliexpresshd.push.pojo;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class NotificationSettingResultV1 {
    public ArrayList<DataList> data;

    public static class DataList implements Serializable {
        public String needPop;
        public String subCode;
        public String subTitle;
        public String subscribeStatus;
        public String title;
    }
}
