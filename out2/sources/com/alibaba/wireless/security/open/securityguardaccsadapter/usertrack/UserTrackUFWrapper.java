package com.alibaba.wireless.security.open.securityguardaccsadapter.usertrack;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Handler;
import android.os.Process;
import androidx.appcompat.widget.k;
import androidx.core.app.a0;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alibaba.wireless.security.framework.IRouterComponent;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.dynamicdatastore.IDynamicDataStoreComponent;
import com.alibaba.wireless.security.open.middletier.IUnifiedSecurityComponent;
import com.alibaba.wireless.security.open.securityguardaccsadapter.OrangeAdapter;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.orange.OConfigListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class UserTrackUFWrapper {
    private static boolean DEBUG = false;
    private static int DEFAULT_UPDATE_PERIODS = 30;
    private static final String DYNAMIC_KEY = "ut-uf-factors";
    private static int ERROR_GET_UNKNOWN = 2998;
    private static int ERROR_INIT_UNKNOWN = 2998;
    private static int ERROR_INVALID_INIT_ERROR = 2903;
    private static int ERROR_INVALID_PARA = 2901;
    private static int ERROR_INVALID_STORE_MSG = 2902;
    private static final String KEY_API = "api";
    private static final String KEY_APPKEY = "appkey";
    private static final String KEY_AUTH_CODE = "authCode";
    private static final String KEY_BIZ_ID = "bizId";
    private static final String KEY_DATA = "data";
    private static final String KEY_ENV = "env";
    private static final String KEY_FLAG = "flag";
    private static final String KEY_USE_WUA = "useWua";
    private static final String KEY_X_MINI_WUA = "x-mini-wua";
    private static final String KEY_X_SGEXT = "x-sgext";
    private static final String KEY_X_SIGN = "x-sign";
    private static final String KEY_X_UMT = "x-umt";
    private static final String KEY_X_US = "x-us";
    private static int ORANGE_UT_ANDROID = 25;
    private static final int UF_BIZ_UT = 1;
    private static final int UF_FLAG_UT = 3;
    private static final String UT_API_INPUT = "usertrack.uf.wrapper";
    private static final String UT_FILE_NAME = "ut_u211";
    private static volatile IRouterComponent gGlobalRounterComponent = null;
    private static boolean initedManager = false;
    private static String mAppkey = null;
    private static Context mContext = null;
    private static String mCurProcessName = null;
    private static IDynamicDataStoreComponent mDynamicDataStoreComp = null;
    private static Handler mHandler = null;
    private static Timer mTimer = null;
    private static TimerTask mTimerTask = null;
    private static int mUTFileSW = -1;
    private static IUnifiedSecurityComponent mUnifiedSecurityComp;
    private static int mUpdatePeriod;

    private static void Logd(String str) {
    }

    public static String getCurProcessName(Context context) {
        String str = mCurProcessName;
        if (str != null) {
            return str;
        }
        if (context == null) {
            return InitSecurityBridge.BLANK_STRING;
        }
        int iMyPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == iMyPid) {
                String str2 = runningAppProcessInfo.processName;
                mCurProcessName = str2;
                return str2;
            }
        }
        return InitSecurityBridge.BLANK_STRING;
    }

    private static IRouterComponent getRouterComponent() {
        if (gGlobalRounterComponent == null) {
            synchronized (OConfigListener.class) {
                if (gGlobalRounterComponent == null) {
                    try {
                        gGlobalRounterComponent = SecurityGuardManager.getInstance(OrangeAdapter.gContext).getSGPluginManager().getRouter();
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return gGlobalRounterComponent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void getUFFactorsAndUpdateStore() {
        Context context;
        try {
            HashMap<String, String> uFInMainProcess = getUFInMainProcess();
            if (uFInMainProcess == null) {
                return;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(uFInMainProcess.get(KEY_X_SIGN));
            stringBuffer.append("&");
            stringBuffer.append(uFInMainProcess.get(KEY_X_MINI_WUA));
            stringBuffer.append("&");
            stringBuffer.append(uFInMainProcess.get(KEY_X_SGEXT));
            stringBuffer.append("&");
            stringBuffer.append(uFInMainProcess.get(KEY_X_UMT));
            stringBuffer.append("&");
            stringBuffer.append(uFInMainProcess.get(KEY_X_US));
            String string = stringBuffer.toString();
            if (!isEmpty(string)) {
                mDynamicDataStoreComp.putStringDDpEx(DYNAMIC_KEY, string, 0);
                if (getUTFileSW() == 1 && (context = mContext) != null) {
                    writeToAppFilesDir(context, UT_FILE_NAME, string);
                }
            }
            updatePeriod();
        } catch (SecException unused) {
        }
    }

    private static HashMap<String, String> getUFInChannelProcess() throws SecException {
        String fromAppFilesDir;
        Context context;
        try {
            fromAppFilesDir = mDynamicDataStoreComp.getStringDDpEx(DYNAMIC_KEY, 0);
        } catch (SecException e) {
            e.getMessage();
            fromAppFilesDir = null;
        }
        if (isEmpty(fromAppFilesDir) && getUTFileSW() == 1 && (context = mContext) != null) {
            fromAppFilesDir = readFromAppFilesDir(context, UT_FILE_NAME);
        }
        if (isEmpty(fromAppFilesDir)) {
            throw new SecException(ERROR_INVALID_PARA);
        }
        String[] strArrSplit = fromAppFilesDir.split("&");
        if (strArrSplit == null || strArrSplit.length != 5) {
            throw new SecException(ERROR_INVALID_STORE_MSG);
        }
        HashMap<String, String> map = new HashMap<>();
        map.put(KEY_X_SIGN, strArrSplit[0]);
        map.put(KEY_X_MINI_WUA, strArrSplit[1]);
        map.put(KEY_X_SGEXT, strArrSplit[2]);
        map.put(KEY_X_UMT, strArrSplit[3]);
        map.put(KEY_X_US, strArrSplit[4]);
        return map;
    }

    private static HashMap<String, String> getUFInMainProcess() throws SecException {
        if (mUnifiedSecurityComp == null) {
            throw new SecException(ERROR_INVALID_INIT_ERROR);
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("data", mAppkey);
        map.put(KEY_ENV, 0);
        map.put(KEY_APPKEY, mAppkey);
        map.put(KEY_API, UT_API_INPUT);
        map.put(KEY_USE_WUA, Boolean.FALSE);
        map.put(KEY_BIZ_ID, 1);
        map.put(KEY_FLAG, 3);
        return mUnifiedSecurityComp.getSecurityFactors(map);
    }

    public static HashMap<String, String> getUFWrapper() throws SecException {
        try {
            if (initedManager) {
                return isMainProcess(mContext, false) ? getUFInMainProcess() : getUFInChannelProcess();
            }
            return null;
        } catch (SecException e) {
            throw e;
        } catch (Exception unused) {
            throw new SecException(ERROR_GET_UNKNOWN);
        }
    }

    private static int getUTFileSW() {
        try {
            if (mUTFileSW == -1 && gGlobalRounterComponent != null) {
                mUTFileSW = ((Integer) gGlobalRounterComponent.doCommand(13204, 0, "acd_u_528", 0, 0)).intValue();
            }
        } catch (Throwable unused) {
        }
        int i = mUTFileSW;
        if (i == -1) {
            return 0;
        }
        return i;
    }

    public static void init(Context context, String str) throws SecException {
        try {
            initMethod(context, str);
            if (isMainProcess(mContext, false)) {
                runPeriodTask(DEFAULT_UPDATE_PERIODS);
            }
        } catch (SecException e) {
            throw e;
        } catch (Exception unused) {
            throw new SecException(ERROR_INIT_UNKNOWN);
        }
    }

    private static void initMethod(Context context, String str) throws SecException {
        if (initedManager) {
            return;
        }
        mContext = context;
        mAppkey = str;
        SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(context);
        if (!isMainProcess(mContext, false)) {
            mDynamicDataStoreComp = (IDynamicDataStoreComponent) securityGuardManager.getInterface(IDynamicDataStoreComponent.class);
            initedManager = true;
            return;
        }
        mUnifiedSecurityComp = (IUnifiedSecurityComponent) securityGuardManager.getInterface(IUnifiedSecurityComponent.class);
        mUnifiedSecurityComp.init(k.b(KEY_AUTH_CODE, InitSecurityBridge.BLANK_STRING));
        mDynamicDataStoreComp = (IDynamicDataStoreComponent) securityGuardManager.getInterface(IDynamicDataStoreComponent.class);
        initedManager = true;
    }

    private static boolean isEmpty(String str) {
        return str == null || str.isEmpty();
    }

    public static boolean isMainProcess(Context context, boolean z) {
        if (context != null) {
            try {
                String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.processName;
                String curProcessName = getCurProcessName(context);
                if (!isEmpty(str) && !isEmpty(curProcessName)) {
                    return curProcessName.equalsIgnoreCase(str);
                }
            } catch (Throwable unused) {
            }
        }
        return z;
    }

    public static String readFromAppFilesDir(Context context, String str) {
        File file = new File(new File(context.getFilesDir(), ".uu212"), str);
        file.getAbsolutePath();
        if (!file.exists()) {
            file.getAbsolutePath();
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        return sb.toString().trim();
                    }
                    sb.append(line);
                    sb.append("\n");
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
                e.getMessage();
                return null;
            }
        } catch (IOException e) {
            e.getMessage();
            return null;
        }
    }

    private static void runPeriodTask(final int i) {
        if (mHandler == null) {
            mHandler = new Handler(a0.b("UFW").getLooper());
        }
        if (mHandler != null) {
            mHandler.postDelayed(new Runnable() { // from class: com.alibaba.wireless.security.open.securityguardaccsadapter.usertrack.UserTrackUFWrapper.1
                @Override // java.lang.Runnable
                public void run() {
                    UserTrackUFWrapper.runPeriodTaskImpl(i);
                }
            }, 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void runPeriodTaskImpl(int i) {
        if (mTimer == null) {
            if (i > 0) {
                mTimer = new Timer("UFW-timer");
                TimerTask timerTask = new TimerTask() { // from class: com.alibaba.wireless.security.open.securityguardaccsadapter.usertrack.UserTrackUFWrapper.2
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        UserTrackUFWrapper.getUFFactorsAndUpdateStore();
                    }
                };
                mTimerTask = timerTask;
                mTimer.schedule(timerTask, 0L, i * SecExceptionCode.SEC_ERROR_ATLAS_ENC);
            }
        } else if (i != mUpdatePeriod) {
            if (i > 0) {
                mTimerTask.cancel();
                TimerTask timerTask2 = new TimerTask() { // from class: com.alibaba.wireless.security.open.securityguardaccsadapter.usertrack.UserTrackUFWrapper.3
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        UserTrackUFWrapper.getUFFactorsAndUpdateStore();
                    }
                };
                mTimerTask = timerTask2;
                mTimer.schedule(timerTask2, 0L, i * SecExceptionCode.SEC_ERROR_ATLAS_ENC);
            } else {
                mTimerTask.cancel();
            }
        }
        mUpdatePeriod = i;
    }

    private static void updatePeriod() {
        IRouterComponent routerComponent = getRouterComponent();
        if (routerComponent != null) {
            try {
                runPeriodTask(((Integer) routerComponent.doCommand(13001, Integer.valueOf(ORANGE_UT_ANDROID))).intValue());
            } catch (Exception unused) {
            }
        }
    }

    public static void writeToAppFilesDir(Context context, String str, String str2) {
        File file = new File(context.getFilesDir(), ".uu212");
        file.getAbsolutePath();
        if (file.exists() || file.mkdirs()) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(file, str));
                try {
                    fileOutputStream.write(str2.getBytes(StandardCharsets.UTF_8));
                    fileOutputStream.close();
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                e.getMessage();
            }
        }
    }
}
