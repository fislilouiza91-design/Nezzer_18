package com.huawei.hms.adapter;

import android.content.Context;
import com.huawei.hms.common.internal.Objects;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class OuterBinderAdapter extends BinderAdapter {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Object f46796j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static BinderAdapter f46797k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static String f46798l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static String f46799m;

    private OuterBinderAdapter(Context context, String str, String str2) {
        super(context, str, str2);
    }

    public static BinderAdapter getInstance(Context context, String str, String str2) {
        BinderAdapter binderAdapter;
        HMSLog.i("OuterBinderAdapter", "OuterBinderAdapter getInstance.");
        synchronized (f46796j) {
            try {
                if (f46797k == null) {
                    f46798l = str;
                    f46799m = str2;
                    f46797k = new OuterBinderAdapter(context, str, str2);
                } else if (!Objects.equal(f46798l, str) || !Objects.equal(f46799m, str2)) {
                    HMSLog.i("OuterBinderAdapter", "OuterBinderAdapter getInstance refresh adapter");
                    f46798l = str;
                    f46799m = str2;
                    f46797k.unBind();
                    f46797k = new OuterBinderAdapter(context, str, str2);
                }
                binderAdapter = f46797k;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return binderAdapter;
    }

    @Override // com.huawei.hms.adapter.BinderAdapter
    public int a() {
        return 1001;
    }

    @Override // com.huawei.hms.adapter.BinderAdapter
    public int b() {
        return 1002;
    }
}
