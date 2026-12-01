package com.alibaba.sky.auth.snsuser.interf;

import androidx.annotation.NonNull;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface SnsContextProvider extends Serializable {
    @NonNull
    String getParentPage();
}
