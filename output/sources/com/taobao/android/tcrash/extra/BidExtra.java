package com.taobao.android.tcrash.extra;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.taobao.android.tcrash.AnrUncaughtListener;
import com.taobao.android.tcrash.JvmUncaughtCrashListener;
import com.taobao.android.tcrash.core.NativeUncaughtCrashListener;
import com.taobao.android.tcrash.utils.Utils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class BidExtra implements JvmUncaughtCrashListener, NativeUncaughtCrashListener, AnrUncaughtListener {
    private final Context mContext;

    public BidExtra(Context context) {
        this.mContext = context;
    }

    private Map<String, Object> makeAbData() {
        try {
            HashMap map = new HashMap();
            String mTLString = Utils.getMTLString(this.mContext, "build_id");
            if (!TextUtils.isEmpty(mTLString)) {
                map.put("bid", mTLString);
            }
            return map;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.taobao.android.tcrash.AnrUncaughtListener
    @Nullable
    public Map<String, Object> onAnrUncaught() {
        return makeAbData();
    }

    @Override // com.taobao.android.tcrash.JvmUncaughtCrashListener
    @Nullable
    public Map<String, Object> onJvmUncaughtCrash(Thread thread, Throwable th2) {
        return makeAbData();
    }

    @Override // com.taobao.android.tcrash.core.NativeUncaughtCrashListener
    @Nullable
    public Map<String, Object> onNativeUncaughtCrash() {
        return makeAbData();
    }
}
