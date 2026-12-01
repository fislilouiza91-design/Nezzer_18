package com.aliexpress.module.share.service.pojo;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class GetEarnedRewardResult implements Serializable {
    public EarnedRewardPojo result;

    public static class EarnedRewardPojo {
        public String errorCode;
        public String errorMsg;
        public boolean success;
        public int unEarnedRewardValue;
        public boolean userLogin;
    }
}
