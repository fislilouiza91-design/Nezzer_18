package com.alibaba.wireless.security.open.securityguardaccsadapter;

import android.content.Context;
import com.taobao.accs.client.GlobalClientInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AccsAdapter {
    private static final boolean DEBUG = false;
    private static final String TAG = "AccsAdapter";
    public static Context gContext;

    public static void registerListner(Context context) {
        if (context != null) {
            gContext = context;
            GlobalClientInfo.getInstance(context).registerListener("securityguard_accs_service", new AccsListner());
            GlobalClientInfo.getInstance(context).registerListener("security-nash-web", new AccsListnerBshop(gContext));
            GlobalClientInfo.getInstance(context).registerListener(AccsPipeListener.ACCS_SERVICE_ID, new AccsPipeListener());
        }
    }
}
