package com.aliexpress.module.shippingaddress.pojo;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class MailingAddressResult {
    public ArrayList<CompatMailingAddress> addressList;
    public Global global;
    public String limitTip;
    public long newMailingAddressId;
    public int remain;
    public PickupPointMailingAddress selfPickupAddress;

    public static class Global implements Serializable {
        public String customType;
        public NewDialogData deleteConfirmDialog;
        public NewDialogData dialogData;
        public String subButtonText;
    }
}
