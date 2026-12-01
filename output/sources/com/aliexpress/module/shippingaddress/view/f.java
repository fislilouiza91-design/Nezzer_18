package com.aliexpress.module.shippingaddress.view;

import com.aliexpress.framework.pojo.MailingAddress;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface f {
    void addNewAddress(Boolean bool, String str, boolean z12, boolean z13);

    void chooseShippingAddress(MailingAddress mailingAddress, String str, String str2, boolean z12, boolean z13, boolean z14);

    void deleteShippingAddress();

    void hideTitle();

    void setIsClickEditFlag(boolean z12);

    void showTitle();
}
