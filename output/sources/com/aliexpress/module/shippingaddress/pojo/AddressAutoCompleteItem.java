package com.aliexpress.module.shippingaddress.pojo;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AddressAutoCompleteItem implements Serializable {
    public static final int TYPE_AUTO_COMPLETE = 1;
    public static final int TYPE_CURRENT_INPUT = 0;
    public static final int TYPE_EMPTY_RESULT = 2;
    public String desc;
    public String id;
    public double latitude;
    public double longitude;
    public String title;
    public int type;
}
