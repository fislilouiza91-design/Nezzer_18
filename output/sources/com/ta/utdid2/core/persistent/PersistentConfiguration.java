package com.ta.utdid2.core.persistent;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import com.ta.audid.utils.UtdidLogger;
import com.ta.utdid2.android.utils.StringUtils;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class PersistentConfiguration {
    private static final String KEY_TIMESTAMP2 = "t2";
    private static final String KEY_TYPE = "type";
    private static final String KEY_UTDID2 = "UTDID2";
    private static final String TAG = "PersistentConfiguration";
    private MySharedPreferences mMySp;
    private SharedPreferences mSp;

    public PersistentConfiguration(Context context, String str, String str2) {
        String externalStorageState = null;
        this.mSp = null;
        this.mMySp = null;
        if (context == null) {
            return;
        }
        this.mSp = context.getSharedPreferences(str2, 0);
        try {
            externalStorageState = Environment.getExternalStorageState();
        } catch (Exception e12) {
            UtdidLogger.e(TAG, e12, new Object[0]);
        }
        boolean z12 = !StringUtils.isEmpty(externalStorageState) && (externalStorageState.equals("mounted") || externalStorageState.equals("mounted_ro"));
        UtdidLogger.d(TAG, "PersistentConfiguration canRead", Boolean.valueOf(z12));
        if (!z12 || StringUtils.isEmpty(str)) {
            return;
        }
        try {
            TransactionXMLFile transactionXMLFile = getTransactionXMLFile(str);
            if (transactionXMLFile != null) {
                this.mMySp = transactionXMLFile.getMySharedPreferences(str2, 0);
            }
        } catch (Exception unused) {
        }
    }

    private File getRootFolder(String str) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory == null) {
            return null;
        }
        File file = new File(com.aliexpress.framework.base.a.a(externalStorageDirectory.getAbsolutePath(), File.separator, str));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    private TransactionXMLFile getTransactionXMLFile(String str) {
        File rootFolder = getRootFolder(str);
        if (rootFolder != null) {
            return new TransactionXMLFile(rootFolder.getAbsolutePath());
        }
        return null;
    }

    public boolean copyMySPToSP(int i12) {
        boolean zCommit;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        if (this.mMySp == null || (sharedPreferences = this.mSp) == null || (editorEdit = sharedPreferences.edit()) == null) {
            zCommit = false;
        } else {
            editorEdit.clear();
            editorEdit.putString(KEY_UTDID2, this.mMySp.getString(KEY_UTDID2, ""));
            editorEdit.putInt("type", i12);
            editorEdit.putLong(KEY_TIMESTAMP2, this.mMySp.getLong(KEY_TIMESTAMP2, 0L));
            try {
                zCommit = editorEdit.commit();
            } catch (Exception unused) {
                zCommit = false;
            }
        }
        UtdidLogger.d(TAG, "copyMySPToSP", Boolean.valueOf(zCommit));
        return zCommit;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0040  */
    public boolean copySPToMySP() {
        boolean zCommit;
        if (this.mSp == null || this.mMySp == null) {
            zCommit = false;
        } else {
            UtdidLogger.d(TAG, "copySPToMySP");
            MySharedPreferences.MyEditor myEditorEdit = this.mMySp.edit();
            if (myEditorEdit != null) {
                myEditorEdit.clear();
                myEditorEdit.putString(KEY_UTDID2, this.mSp.getString(KEY_UTDID2, ""));
                myEditorEdit.putLong(KEY_TIMESTAMP2, this.mSp.getLong(KEY_TIMESTAMP2, 0L));
                try {
                    zCommit = myEditorEdit.commit();
                } catch (Exception unused) {
                    zCommit = false;
                }
            } else {
                zCommit = false;
            }
        }
        UtdidLogger.d(TAG, "copySPToMySP", Boolean.valueOf(zCommit));
        return zCommit;
    }

    public int getTypeFromSp() {
        SharedPreferences sharedPreferences = this.mSp;
        int i12 = sharedPreferences != null ? sharedPreferences.getInt("type", 0) : 0;
        UtdidLogger.d(TAG, "getTypeFromSp type", Integer.valueOf(i12));
        return i12;
    }

    public String getUtdidFromMySp() {
        MySharedPreferences mySharedPreferences = this.mMySp;
        String string = mySharedPreferences != null ? mySharedPreferences.getString(KEY_UTDID2, "") : "";
        UtdidLogger.d(TAG, "getUtdidFromMySp utdid", string);
        return string;
    }

    public String getUtdidFromSp() {
        SharedPreferences sharedPreferences = this.mSp;
        String string = sharedPreferences != null ? sharedPreferences.getString(KEY_UTDID2, "") : "";
        UtdidLogger.d(TAG, "getUtdidFromSp utdid", string);
        return string;
    }

    public void updateUtdidToSp(String str) {
        if (this.mSp != null) {
            UtdidLogger.d(TAG, "updateUtdidToSp utdid", str);
            SharedPreferences.Editor editorEdit = this.mSp.edit();
            editorEdit.putString(KEY_UTDID2, str);
            if (this.mSp.getLong(KEY_TIMESTAMP2, 0L) == 0) {
                editorEdit.putLong(KEY_TIMESTAMP2, System.currentTimeMillis());
            }
            try {
                editorEdit.commit();
            } catch (Exception unused) {
            }
        }
    }

    public void writeUtdidToMySp(String str) {
        if (this.mMySp != null) {
            UtdidLogger.d(TAG, "writeUtdidToMySp utdid", str);
            MySharedPreferences.MyEditor myEditorEdit = this.mMySp.edit();
            myEditorEdit.putString(KEY_UTDID2, str);
            if (this.mMySp.getLong(KEY_TIMESTAMP2, 0L) == 0) {
                myEditorEdit.putLong(KEY_TIMESTAMP2, System.currentTimeMillis());
            }
            try {
                myEditorEdit.commit();
            } catch (Exception unused) {
            }
        }
    }

    public void writeUtdidToSp(String str, int i12) {
        if (this.mSp != null) {
            UtdidLogger.d(TAG, "writeUtdidToSp utdid", str);
            SharedPreferences.Editor editorEdit = this.mSp.edit();
            editorEdit.putString(KEY_UTDID2, str);
            editorEdit.putInt("type", i12);
            if (this.mSp.getLong(KEY_TIMESTAMP2, 0L) == 0) {
                editorEdit.putLong(KEY_TIMESTAMP2, System.currentTimeMillis());
            }
            try {
                editorEdit.commit();
            } catch (Exception unused) {
            }
        }
    }
}
