package com.aliexpress.module.shippingaddress.pojo;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AddressInfo implements Serializable {
    public String code;
    public boolean hasChildren;
    public DetailInfo i18nMap;
    public String id;
    public String language;
    public String level;
    public String name;
    public String type;

    public static class DetailInfo implements Serializable {
        public String cityNavTitle;
        public String provinceNavTitle;
        public String tipBegin;
        public String tipEnd;
        public String tipLink;
    }
}
