package com.taobao.message.kit.procotol;

import androidx.annotation.Keep;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Keep
public class ProtocolInfo {
    public String body;
    public Object bodyEntity;
    public HeadInfo header;

    @Keep
    public static class HeadInfo implements Serializable {
        public String accessCode;
        public int namespace;
        public int type;
        public String version;
    }
}
