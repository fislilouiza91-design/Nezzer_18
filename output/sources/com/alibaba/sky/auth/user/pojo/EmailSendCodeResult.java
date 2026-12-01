package com.alibaba.sky.auth.user.pojo;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class EmailSendCodeResult implements Serializable {
    private static final long serialVersionUID = -6828583130098147451L;
    public int code;
    public String codeInfo;
    public VerifyResult returnObject;
    public boolean success;

    public static class VerifyResult {
        public String safeTicket;
    }
}
