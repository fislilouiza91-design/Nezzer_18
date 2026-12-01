package com.taobao.accs.asp;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UtilityImpl;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public class APreferencesManager {
    private static final String TAG = "APreferencesManager";
    private static Context sContext;
    private static final HashMap<String, SharedPreferences> sSharedPrefsCache = new HashMap<>();
    private static final AtomicBoolean isInit = new AtomicBoolean(false);

    private APreferencesManager() {
    }

    public static SharedPreferences getMultiProcessSharedPreferences(String str) {
        return getSharedPreferences(sContext, str, 0);
    }

    public static SharedPreferences getSharedPreferences(@NonNull Context context, String str, int i) {
        return replaceSharePreferences(context, str, context.getSharedPreferences(str, i));
    }

    private static void init(Context context) {
        if (isInit.compareAndSet(false, true)) {
            sContext = context;
            PrefsIPCChannel.getInstance().register(context);
        }
    }

    public static void recoverPreferences() {
        synchronized (APreferencesManager.class) {
            try {
                for (SharedPreferences sharedPreferences : sSharedPrefsCache.values()) {
                    if (sharedPreferences instanceof EdgeSharedPreferences) {
                        ((EdgeSharedPreferences) sharedPreferences).registerChannelListener();
                    }
                }
            } catch (Throwable th) {
                ALog.e(TAG, "recoverPreferences error.", th, new Object[0]);
            }
        }
    }

    public static SharedPreferences replaceSharePreferences(@NonNull Context context, @NonNull String str, @NonNull SharedPreferences sharedPreferences) {
        SharedPreferences coreSharedPreferences;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("SharedPreferences name can not be empty");
        }
        if (context != null && !UtilityImpl.isDualApp(context)) {
            init(context);
            if (OrangeAdapter.isAspEnable(context) && !TextUtils.isEmpty(Utils.getCoreProviderProcess()) && PrefsIPCChannel.getInstance().isCoreProcessReady()) {
                synchronized (APreferencesManager.class) {
                    try {
                        HashMap<String, SharedPreferences> map = sSharedPrefsCache;
                        coreSharedPreferences = map.get(str);
                        if (coreSharedPreferences == null) {
                            coreSharedPreferences = Utils.isCoreProcess() ? new CoreSharedPreferences(context, str, sharedPreferences) : new EdgeSharedPreferences(context, str, sharedPreferences);
                            map.put(str, coreSharedPreferences);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return coreSharedPreferences;
            }
        }
        return sharedPreferences;
    }
}
