package com.aliexpress.module.view.im.redpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class RedPackageEntity implements Serializable {
    public RedPackageBody result;

    public static class PackageBody implements Serializable {
        public String actionCode;
        public String keyName;
        public String status;
        public String voucherId;
    }

    public static class RedPackageBody implements Serializable {
        public PackageBody redpackage;
        public ShopBody shopTag;
    }

    public static class ShopBody implements Serializable {
        public String shopActivityTag;
        public String shopActivityUrl;
    }
}
