package com.alibaba.sky.auth.user.pojo;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class BindVerifyRequestParams implements Serializable {
    private static final long serialVersionUID = -1734326446130885405L;
    public String account;
    public int bindType;
    public String countryCode;
    public boolean isBind;
    public String safeTicket;
}
