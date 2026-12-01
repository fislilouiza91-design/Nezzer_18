package com.ta.utdid2.device;

import android.content.Context;
import android.os.Environment;
import android.provider.Settings;
import android.taobao.windvane.extra.uc.i;
import android.text.TextUtils;
import aq0.a0;
import com.ta.audid.Variables;
import com.ta.audid.utils.FileUtils;
import com.ta.audid.utils.MutiProcessLock;
import com.ta.audid.utils.RC4;
import com.ta.audid.utils.UtdidLogger;
import com.ta.utdid2.android.utils.AESUtils;
import com.ta.utdid2.android.utils.Base64;
import com.ta.utdid2.android.utils.IntUtils;
import com.ta.utdid2.android.utils.PhoneInfoUtils;
import com.ta.utdid2.android.utils.StringUtils;
import com.ta.utdid2.core.persistent.PersistentConfiguration;
import com.taobao.accs.connection.ConnectionServiceManager;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Random;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class UTUtdid {
    private static final String S_GLOBAL_DIR = ".UTSystemConfig";
    private static final String S_GLOBAL_PERSISTENT_CONFIG_DIR;
    private static final String S_GLOBAL_PERSISTENT_CONFIG_KEY = "Alvin2";
    private static final String S_UTDID_DIR;
    private static final String TAG = "UTUtdid";
    private static final int TYPE_CREATE = 6;
    private static final int TYPE_DEFAULT = 0;
    private static final int TYPE_DIR = 4;
    private static final int TYPE_ECDID = 5;
    private static final int TYPE_MYSP = 3;
    private static final int TYPE_OLD = 1;
    static final int TYPE_SERVER_APP = 7;
    static final int TYPE_SERVER_SDCARD = 9;
    static final int TYPE_SERVER_SETTINGS = 8;
    private static final int TYPE_SETTINGS = 2;
    private static final String UM_SETTINGS_STORAGE_NEW = "mqBRboGZkQPcAkyk";
    private static final String UM_SETTINGS_STORAGE_OLD = "dxCRMxhQkdGePGnp";
    private static final int U_SIZE = 18;
    private static UTUtdid mInstance;
    private static int mType;
    private Context mContext;
    private PersistentConfiguration mPersistentConfiguration;
    private static Pattern mPattern = Pattern.compile("[^0-9a-zA-Z=/+]+");
    private static final Object CREATE_LOCK = new Object();
    private String mUtdid = null;
    private boolean mInvalidUtdidDir = false;

    public class a implements h {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // com.ta.utdid2.device.UTUtdid.h
        public final void a() throws Throwable {
            UTUtdid uTUtdid = UTUtdid.this;
            String str = this.a;
            uTUtdid.saveUtdidToNewSettings(str);
            uTUtdid.mPersistentConfiguration.copySPToMySP();
            uTUtdid.writeUtdidDir(str);
            cj.a.e(str);
        }
    }

    public class b implements h {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // com.ta.utdid2.device.UTUtdid.h
        public final void a() {
            UTUtdid uTUtdid = UTUtdid.this;
            String utdidFromSp = uTUtdid.mPersistentConfiguration.getUtdidFromSp();
            String str = this.a;
            if (str.equals(utdidFromSp)) {
                return;
            }
            uTUtdid.mPersistentConfiguration.updateUtdidToSp(str);
        }
    }

    public class c implements h {
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        @Override // com.ta.utdid2.device.UTUtdid.h
        public final void a() throws Throwable {
            UTUtdid uTUtdid = UTUtdid.this;
            String str = this.a;
            uTUtdid.saveUtdidToNewSettings(str);
            String utdidFromMySp = uTUtdid.mPersistentConfiguration.getUtdidFromMySp();
            if (!UTUtdid.isValidUtdid(utdidFromMySp) && uTUtdid.mPersistentConfiguration.copySPToMySP()) {
                utdidFromMySp = str;
            }
            String utdidDir = uTUtdid.readUtdidDir();
            if (UTUtdid.isValidUtdid(utdidFromMySp) && !utdidFromMySp.equals(utdidDir)) {
                uTUtdid.writeUtdidDir(utdidFromMySp);
            }
            if (!UTUtdid.isValidUtdid(cj.a.c())) {
                cj.a.e(str);
            } else {
                cj.a.d(0);
                cj.a.d(2);
            }
        }
    }

    public class d implements h {
        public final /* synthetic */ String a;

        public d(String str) {
            this.a = str;
        }

        @Override // com.ta.utdid2.device.UTUtdid.h
        public final void a() throws Throwable {
            UTUtdid uTUtdid = UTUtdid.this;
            String str = this.a;
            uTUtdid.saveUtdidToNewSettings(str);
            String utdidDir = uTUtdid.readUtdidDir();
            if (UTUtdid.isValidUtdid(str) && !str.equals(utdidDir)) {
                uTUtdid.writeUtdidDir(str);
            }
            if (!UTUtdid.isValidUtdid(cj.a.c())) {
                cj.a.e(str);
            } else {
                cj.a.d(0);
                cj.a.d(2);
            }
        }
    }

    public class e implements h {
        public final /* synthetic */ String a;

        public e(String str) {
            this.a = str;
        }

        @Override // com.ta.utdid2.device.UTUtdid.h
        public final void a() {
            UTUtdid uTUtdid = UTUtdid.this;
            String str = this.a;
            uTUtdid.saveUtdidToNewSettings(str);
            uTUtdid.mPersistentConfiguration.copySPToMySP();
            if (!UTUtdid.isValidUtdid(cj.a.c())) {
                cj.a.e(str);
            } else {
                cj.a.d(0);
                cj.a.d(2);
            }
        }
    }

    public class f implements h {
        public final /* synthetic */ String a;

        public f(String str) {
            this.a = str;
        }

        @Override // com.ta.utdid2.device.UTUtdid.h
        public final void a() throws Throwable {
            UTUtdid uTUtdid = UTUtdid.this;
            String str = this.a;
            uTUtdid.saveUtdidToNewSettings(str);
            uTUtdid.mPersistentConfiguration.copySPToMySP();
            uTUtdid.writeUtdidDir(str);
            cj.a.d(0);
            cj.a.d(2);
        }
    }

    public static class g implements Runnable {
        public final /* synthetic */ h a;

        public g(h hVar) {
            this.a = hVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (!MutiProcessLock.trylockSyncUtdid()) {
                    MutiProcessLock.releaseSyncUtdid();
                } else {
                    this.a.a();
                    MutiProcessLock.releaseSyncUtdid();
                }
            } catch (Throwable unused) {
                MutiProcessLock.releaseSyncUtdid();
            }
        }
    }

    public interface h {
        void a();
    }

    static {
        StringBuilder sb = new StringBuilder(S_GLOBAL_DIR);
        String str = File.separator;
        S_GLOBAL_PERSISTENT_CONFIG_DIR = a0.b(sb, str, "Global");
        S_UTDID_DIR = i.b(".7934039a", str, ".u");
        mType = 0;
    }

    private UTUtdid(Context context) {
        this.mPersistentConfiguration = null;
        this.mContext = context;
        Variables.getInstance().initContext(context);
        this.mPersistentConfiguration = new PersistentConfiguration(context, S_GLOBAL_PERSISTENT_CONFIG_DIR, S_GLOBAL_PERSISTENT_CONFIG_KEY);
    }

    private static String calcHmac(byte[] bArr) throws Exception {
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(new SecretKeySpec(RC4.rc4(new byte[]{69, 114, 116, -33, 125, -54, -31, 86, -11, 11, -78, -96, -17, -99, 64, 23, -95, -126, -82, -64, 113, 116, -16, -103, 49, -30, 9, -39, 33, -80, -68, -78, -117, 53, 30, -122, 64, -104, 74, -49, 106, 85, -38, -93}), mac.getAlgorithm()));
        return Base64.encodeToString(mac.doFinal(bArr), 2);
    }

    private byte[] generateUtdid() throws Exception {
        String imei;
        UtdidLogger.d(TAG, "generateUtdid");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNextInt = new Random().nextInt();
        byte[] bytes = IntUtils.getBytes(iCurrentTimeMillis);
        byte[] bytes2 = IntUtils.getBytes(iNextInt);
        byteArrayOutputStream.write(bytes, 0, 4);
        byteArrayOutputStream.write(bytes2, 0, 4);
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(0);
        try {
            imei = PhoneInfoUtils.getImei(this.mContext);
        } catch (Exception unused) {
            imei = "" + new Random().nextInt();
        }
        byteArrayOutputStream.write(IntUtils.getBytes(StringUtils.hashCode(imei)), 0, 4);
        byteArrayOutputStream.write(IntUtils.getBytes(StringUtils.hashCode(calcHmac(byteArrayOutputStream.toByteArray()))));
        return byteArrayOutputStream.toByteArray();
    }

    public static int getType() {
        return mType;
    }

    private String getUtdidFromNewSettings() {
        try {
            return Settings.System.getString(this.mContext.getContentResolver(), UM_SETTINGS_STORAGE_NEW);
        } catch (Exception unused) {
            return "";
        }
    }

    private String getUtdidFromOldSettings() {
        String string;
        String str = null;
        try {
            string = Settings.System.getString(this.mContext.getContentResolver(), UM_SETTINGS_STORAGE_OLD);
        } catch (Exception unused) {
            string = null;
        }
        try {
            if (StringUtils.isEmpty(string)) {
                return "";
            }
            String strDecrypt = AESUtils.decrypt(string);
            if (!StringUtils.isEmpty(strDecrypt)) {
                try {
                    str = new String(Base64.decode(strDecrypt, 0));
                } catch (IllegalArgumentException unused2) {
                }
            }
            if (isValidUtdid(str)) {
                UtdidLogger.d(TAG, "OldSettings_1", str);
                saveUtdidToNewSettings(str);
                return str;
            }
            String strDecrypt2 = AESUtils.decrypt(string);
            if (isValidUtdid(strDecrypt2)) {
                UtdidLogger.d(TAG, "OldSettings_2", strDecrypt2);
                saveUtdidToNewSettings(strDecrypt2);
                return strDecrypt2;
            }
            String strDecrypt3 = AESUtils.decrypt(string);
            if (!isValidUtdid(strDecrypt3)) {
                return "";
            }
            UtdidLogger.d(TAG, "OldSettings_3", strDecrypt3);
            saveUtdidToNewSettings(strDecrypt3);
            return strDecrypt3;
        } catch (Throwable th) {
            UtdidLogger.se(TAG, th, new Object[0]);
            return "";
        }
    }

    private String getValueForUpdate() {
        String utdid = readUtdid();
        if (isValidUtdid(utdid)) {
            if (TextUtils.isEmpty(utdid) || !utdid.endsWith("\n")) {
                this.mUtdid = utdid;
            } else {
                this.mUtdid = anet.channel.session.h.b(1, 0, utdid);
            }
            return this.mUtdid;
        }
        try {
            byte[] bArrGenerateUtdid = generateUtdid();
            if (bArrGenerateUtdid == null) {
                return null;
            }
            String strEncodeToString = Base64.encodeToString(bArrGenerateUtdid, 2);
            this.mUtdid = strEncodeToString;
            mType = 6;
            writeNewUtdidAsync(strEncodeToString);
            return this.mUtdid;
        } catch (Exception e2) {
            UtdidLogger.e("", e2, new Object[0]);
            return null;
        }
    }

    public static UTUtdid instance(Context context) {
        if (context != null && mInstance == null) {
            synchronized (CREATE_LOCK) {
                try {
                    if (mInstance == null) {
                        mInstance = new UTUtdid(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mInstance;
    }

    public static boolean isValidUtdid(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.endsWith("\n")) {
            str = anet.channel.session.h.b(1, 0, str);
        }
        if (24 == str.length()) {
            return !mPattern.matcher(str).find();
        }
        return false;
    }

    private static boolean mkUtdidDir(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        if (file.exists()) {
            UtdidLogger.sd(TAG, "path is exits", str);
            return true;
        }
        boolean zMkdirs = file.mkdirs();
        UtdidLogger.sd(TAG, "mkUtdidDir path", str, "mkdirs success", Boolean.valueOf(zMkdirs));
        return zMkdirs;
    }

    private String readUtdid() {
        String utdidFromNewSettings = getUtdidFromNewSettings();
        if (isValidUtdid(utdidFromNewSettings)) {
            mType = 2;
            UtdidLogger.d(TAG, "utdid type", 2);
            writeSpFromSettingsAsync(utdidFromNewSettings);
            return utdidFromNewSettings;
        }
        String utdidFromOldSettings = getUtdidFromOldSettings();
        if (isValidUtdid(utdidFromOldSettings)) {
            mType = 2;
            UtdidLogger.d(TAG, "utdid type", 2);
            writeSpFromSettingsAsync(utdidFromOldSettings);
            return utdidFromOldSettings;
        }
        String utdidFromSp = this.mPersistentConfiguration.getUtdidFromSp();
        if (isValidUtdid(utdidFromSp)) {
            int typeFromSp = this.mPersistentConfiguration.getTypeFromSp();
            if (typeFromSp == 0) {
                mType = 1;
            } else {
                mType = typeFromSp;
            }
            UtdidLogger.d(TAG, "get utdid from sp. type", Integer.valueOf(mType));
            startSyncThread(new c(utdidFromSp));
            return utdidFromSp;
        }
        String utdidFromMySp = this.mPersistentConfiguration.getUtdidFromMySp();
        if (isValidUtdid(utdidFromMySp)) {
            mType = 3;
            UtdidLogger.d(TAG, "utdid type", 3);
            this.mPersistentConfiguration.copyMySPToSP(mType);
            startSyncThread(new d(utdidFromMySp));
            return utdidFromMySp;
        }
        String utdidDir = readUtdidDir();
        if (isValidUtdid(utdidDir)) {
            mType = 4;
            UtdidLogger.d(TAG, "utdid type", 4);
            this.mPersistentConfiguration.writeUtdidToSp(utdidDir, mType);
            startSyncThread(new e(utdidDir));
            return utdidDir;
        }
        String strC = cj.a.c();
        if (!isValidUtdid(strC)) {
            UtdidLogger.d(TAG, "read utdid is null");
            return null;
        }
        mType = 5;
        UtdidLogger.d(TAG, "utdid type", 5);
        this.mPersistentConfiguration.writeUtdidToSp(strC, mType);
        startSyncThread(new f(strC));
        return strC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String readUtdidDir() {
        UtdidLogger.d(TAG, "readUtdidDir");
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bArr = new byte[18];
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.getExternalStorageDirectory().getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        String strA = b.b.a(S_UTDID_DIR, str, "u", sb);
        for (int i = 0; i < 18; i++) {
            String str2 = strA + i;
            UtdidLogger.sd(TAG, "uDir", str2);
            if (!FileUtils.checkFileExistOnly(str2)) {
                UtdidLogger.sd(TAG, "checkFileExistOnly", Boolean.FALSE);
                return null;
            }
            byte utdidSubDir = readUtdidSubDir(str2);
            bArr[i] = utdidSubDir;
            UtdidLogger.sd(TAG, "readUtdidDir", Byte.valueOf(utdidSubDir), "mInvalidUtdidDir", Boolean.valueOf(this.mInvalidUtdidDir));
            if (this.mInvalidUtdidDir) {
                return null;
            }
        }
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        UtdidLogger.d(TAG, "readUtdidDir", strEncodeToString, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return strEncodeToString;
    }

    private byte readUtdidSubDir(String str) {
        int i;
        StringBuilder sb = new StringBuilder(str);
        byte b2 = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            sb.append(File.separator);
            sb.append("1");
            if (FileUtils.checkFileExistOnly(sb.toString())) {
                i = (b2 << 1) | 1;
            } else {
                int length = sb.length();
                sb.replace(length - 1, length, ConnectionServiceManager.TYPE_NONE);
                i = b2 << 1;
            }
            b2 = (byte) i;
        }
        String string = sb.toString();
        UtdidLogger.sd(TAG, "readUtdidDir", string);
        if (FileUtils.checkFileExistOnly(string)) {
            UtdidLogger.sd(TAG, "readUtdidDir b", Byte.valueOf(b2));
            return b2;
        }
        UtdidLogger.sd(TAG, "readUtdidDir false");
        this.mInvalidUtdidDir = true;
        return (byte) 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveUtdidToNewSettings(String str) {
        if (isValidUtdid(str)) {
            try {
                Settings.System.putString(this.mContext.getContentResolver(), UM_SETTINGS_STORAGE_NEW, str);
            } catch (Exception unused) {
            }
        }
    }

    public static void setType(int i) {
        mType = i;
    }

    public static void startSyncThread(h hVar) {
        new Thread(new g(hVar)).start();
    }

    private void writeNewUtdidAsync(String str) {
        if (isValidUtdid(str)) {
            mType = 6;
            UtdidLogger.d(TAG, "utdid type:", 6);
            this.mPersistentConfiguration.writeUtdidToSp(str, mType);
            startSyncThread(new a(str));
        }
    }

    private void writeSpFromSettingsAsync(String str) {
        if (isValidUtdid(str)) {
            startSyncThread(new b(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeUtdidDir(String str) throws Throwable {
        byte[] bArrDecode;
        boolean z;
        UtdidLogger.d(TAG, "writeUtdidDir", str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (isValidUtdid(str) && (bArrDecode = Base64.decode(str, 2)) != null && bArrDecode.length == 18) {
            String str2 = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + S_UTDID_DIR;
            try {
                UtdidLogger.se(TAG, "delete baseDir", str2);
                FileUtils.delete(str2);
                UtdidLogger.se(TAG, "delete baseDir success");
                try {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < 18; i++) {
                        sb.delete(0, sb.length());
                        sb.append(str2);
                        sb.append(File.separator);
                        sb.append("u");
                        sb.append(i);
                        byte b2 = bArrDecode[i];
                        for (int i2 = 0; i2 < 8; i2++) {
                            sb.append(File.separator);
                            sb.append((int) ((byte) (((byte) (b2 >> (7 - i2))) & 1)));
                        }
                        String string = sb.toString();
                        UtdidLogger.sd(TAG, "mk dir", string);
                        if (!mkUtdidDir(string)) {
                            UtdidLogger.d(TAG, "writeUtdidDir success", Boolean.FALSE);
                            return;
                        }
                        String strValueOf = String.valueOf((int) b2);
                        UtdidLogger.sd(TAG, "writeUtdidDir content", strValueOf);
                        FileUtils.saveFile(string + "/success", strValueOf);
                    }
                    z = true;
                } catch (Exception e2) {
                    UtdidLogger.se(TAG, e2, new Object[0]);
                    z = false;
                }
                UtdidLogger.d(TAG, "writeUtdidDir success", Boolean.valueOf(z), "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (Throwable th) {
                UtdidLogger.se(TAG, "delete baseDir fail");
                UtdidLogger.se(TAG, th, new Object[0]);
            }
        }
    }

    public synchronized String getValue() {
        String str = this.mUtdid;
        if (str != null) {
            return str;
        }
        return getValueForUpdate();
    }
}
