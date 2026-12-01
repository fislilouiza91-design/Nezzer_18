package com.uc.webview.export.devtools;

import android.util.SparseArray;
import com.alibaba.wireless.security.SecExceptionCode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseArray f49294a;

    static {
        SparseArray sparseArray = new SparseArray(10);
        f49294a = sparseArray;
        sparseArray.append(SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, "&#x7B;");
        sparseArray.append(125, "&#x7D;");
        sparseArray.append(38, "&amp;");
        sparseArray.append(39, "&#x27;");
        sparseArray.append(34, "&quot;");
        sparseArray.append(92, "&#x5C;");
    }
}
