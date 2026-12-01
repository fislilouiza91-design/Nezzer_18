package com.ta.utdid2.device;

import android.content.Context;
import android.text.TextUtils;
import com.ta.audid.Constants;
import com.ta.audid.Variables;
import com.ta.audid.device.AppUtdidDecoder;
import com.ta.audid.device.UtdidObj;
import com.ta.audid.store.UtdidContentBuilder;
import com.ta.audid.store.UtdidContentSqliteStore;
import com.ta.audid.upload.UtdidKeyFile;
import com.ta.audid.upload.UtdidUploadTask;
import com.ta.audid.utils.AppInfoUtils;
import com.ta.audid.utils.MutiProcessLock;
import com.ta.audid.utils.TaskExecutor;
import com.ta.audid.utils.UtdidLogger;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AppUtdid {
    private static final String TAG = "AppUtdid";
    private String mUtdid = "";
    private static final AppUtdid mInstance = new AppUtdid();
    private static long mCollectDelayTime = 30000;

    public class a implements UTUtdid.h {
        public final /* synthetic */ String a;
        public final /* synthetic */ Context b;

        public a(Context context, String str) {
            this.a = str;
            this.b = context;
        }

        @Override // com.ta.utdid2.device.UTUtdid.h
        public final void a() throws Throwable {
            String str = this.a;
            UtdidObj utdidObjDecode = AppUtdidDecoder.decode(str);
            Context context = this.b;
            String utdidFromSettings = UtdidKeyFile.getUtdidFromSettings(context);
            if (TextUtils.isEmpty(utdidFromSettings)) {
                UtdidKeyFile.writeUtdidToSettings(context, str);
            } else {
                UtdidObj utdidObjDecode2 = AppUtdidDecoder.decode(utdidFromSettings);
                if (!utdidObjDecode2.isValid() || utdidObjDecode2.getTimestamp() < utdidObjDecode.getTimestamp()) {
                    UtdidKeyFile.writeUtdidToSettings(context, str);
                }
            }
            String sdcardUtdidFile = UtdidKeyFile.readSdcardUtdidFile();
            if (TextUtils.isEmpty(sdcardUtdidFile)) {
                UtdidKeyFile.writeSdcardUtdidFile(str);
                return;
            }
            UtdidObj utdidObjDecode3 = AppUtdidDecoder.decode(sdcardUtdidFile);
            if (!utdidObjDecode3.isValid() || utdidObjDecode3.getTimestamp() < utdidObjDecode.getTimestamp()) {
                UtdidKeyFile.writeSdcardUtdidFile(str);
            }
        }
    }

    public class b implements UTUtdid.h {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // com.ta.utdid2.device.UTUtdid.h
        public final void a() throws Throwable {
            String str = this.a;
            UtdidKeyFile.writeAppUtdidFile(str);
            String sdcardUtdidFile = UtdidKeyFile.readSdcardUtdidFile();
            if (TextUtils.isEmpty(sdcardUtdidFile)) {
                UtdidKeyFile.writeSdcardUtdidFile(str);
                return;
            }
            UtdidObj utdidObjDecode = AppUtdidDecoder.decode(str);
            UtdidObj utdidObjDecode2 = AppUtdidDecoder.decode(sdcardUtdidFile);
            if (!utdidObjDecode2.isValid() || utdidObjDecode2.getTimestamp() < utdidObjDecode.getTimestamp()) {
                UtdidKeyFile.writeSdcardUtdidFile(str);
            }
        }
    }

    public class c implements UTUtdid.h {
        public final /* synthetic */ String a;
        public final /* synthetic */ Context b;

        public c(Context context, String str) {
            this.a = str;
            this.b = context;
        }

        @Override // com.ta.utdid2.device.UTUtdid.h
        public final void a() {
            String str = this.a;
            UtdidKeyFile.writeAppUtdidFile(str);
            UtdidKeyFile.writeUtdidToSettings(this.b, str);
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ Context a;

        public d(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context context = this.a;
            if (!UtdidKeyFile.enableUpload(context)) {
                UtdidLogger.d("", "unable upload!");
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(UtdidContentBuilder.buildUtdidFp(AppUtdid.this.mUtdid));
            UtdidContentSqliteStore.getInstance().insertStringList(arrayList);
            new UtdidUploadTask(context).run();
        }
    }

    private AppUtdid() {
    }

    public static AppUtdid getInstance() {
        return mInstance;
    }

    private String getV5Utdid() {
        Context context = Variables.getInstance().getContext();
        if (context == null) {
            return "";
        }
        String appUtdidFile = UtdidKeyFile.readAppUtdidFile();
        if (UTUtdid.isValidUtdid(appUtdidFile)) {
            UtdidLogger.d(TAG, "read utdid from V5AppFile");
            UTUtdid.setType(7);
            UTUtdid.startSyncThread(new a(context, appUtdidFile));
            return appUtdidFile;
        }
        String utdidFromSettings = UtdidKeyFile.getUtdidFromSettings(context);
        if (UTUtdid.isValidUtdid(utdidFromSettings)) {
            UtdidLogger.d(TAG, "read utdid from V5Settings");
            UTUtdid.setType(8);
            UTUtdid.startSyncThread(new b(utdidFromSettings));
            return utdidFromSettings;
        }
        String sdcardUtdidFile = UtdidKeyFile.readSdcardUtdidFile();
        if (!UTUtdid.isValidUtdid(sdcardUtdidFile)) {
            return null;
        }
        UtdidLogger.d(TAG, "read utdid from V5Sdcard");
        UTUtdid.setType(9);
        UTUtdid.startSyncThread(new c(context, sdcardUtdidFile));
        return sdcardUtdidFile;
    }

    public static void setCollectDelayTime(long j) {
        if (j >= 0) {
            mCollectDelayTime = j;
        }
    }

    private void uploadAppUtdid() {
        UtdidLogger.d();
        if (TextUtils.isEmpty(this.mUtdid)) {
            return;
        }
        try {
            Context context = Variables.getInstance().getContext();
            if (AppInfoUtils.isMainProcess(context)) {
                TaskExecutor.getInstance().schedule(null, new d(context), mCollectDelayTime);
            }
        } catch (Throwable th) {
            UtdidLogger.d("", th);
        }
    }

    public synchronized String getCurrentAppUtdid() {
        return this.mUtdid;
    }

    public synchronized String getUtdid(Context context) {
        if (!TextUtils.isEmpty(this.mUtdid)) {
            return this.mUtdid;
        }
        try {
            MutiProcessLock.lockUtdidFile();
            String v5Utdid = getV5Utdid();
            if (TextUtils.isEmpty(v5Utdid)) {
                v5Utdid = UTUtdid.instance(context).getValue();
            }
            if (TextUtils.isEmpty(v5Utdid)) {
                MutiProcessLock.releaseUtdidFile();
                return Constants.UTDID_INVALID;
            }
            this.mUtdid = v5Utdid;
            uploadAppUtdid();
            String str = this.mUtdid;
            MutiProcessLock.releaseUtdidFile();
            return str;
        } catch (Throwable th) {
            try {
                UtdidLogger.e(TAG, th, new Object[0]);
                return Constants.UTDID_INVALID;
            } finally {
                MutiProcessLock.releaseUtdidFile();
            }
        }
        throw th;
    }
}
