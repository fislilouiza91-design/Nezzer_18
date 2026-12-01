package com.taobao.message.common.inter.service.model.pdo.layout;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ChatMessageNativeLayout extends ChatMessageLayout {
    public ChatMessageDowngrade downgrade;

    public static class ChatMessageDowngrade implements Serializable {
        public static final int DOWNGRADE_TYPE_NATIVE = 0;
        public static final int DOWNGRADE_TYPE_NONE = -1;
        public static final int DOWNGRADE_TYPE_WEEX = 1;
        public int chatMessageDowngradeType;
        public int chatMessageLayoutCardType;
        public Map<String, Object> datas;
    }
}
