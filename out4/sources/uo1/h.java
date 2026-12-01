package uo1;

import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.aliexpress.common.util.ToastUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final String a;

    @StringRes
    public final int b;
    public final boolean c;
    public final ToastUtil.ToastType d;

    public h(@Nullable String str, @StringRes int i, boolean z, ToastUtil.ToastType toastType) {
        this.a = str;
        this.b = i;
        this.c = z;
        this.d = toastType;
    }
}
