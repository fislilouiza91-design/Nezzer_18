package com.huawei.hms.support.feature.service;

import android.content.Intent;
import com.huawei.hms.common.HuaweiApiInterface;
import vl1.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface AuthService extends HuaweiApiInterface {
    f<Void> cancelAuthorization();

    Intent getSignInIntent();

    f<Void> signOut();
}
