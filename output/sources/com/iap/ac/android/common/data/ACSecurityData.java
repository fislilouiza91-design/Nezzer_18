package com.iap.ac.android.common.data;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iap.ac.android.common.log.ACLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ACSecurityData {
    private static final String TAG = "ACSecurityData";
    private IDataEncrypt dataEncrypt;
    private IDataStorage dataStorage;

    private ACSecurityData(IDataStorage iDataStorage, IDataEncrypt iDataEncrypt) {
        this.dataStorage = iDataStorage;
        this.dataEncrypt = iDataEncrypt;
    }

    public static ACSecurityData newInstance(@NonNull IDataStorage iDataStorage, @Nullable IDataEncrypt iDataEncrypt) {
        return new ACSecurityData(iDataStorage, iDataEncrypt);
    }

    private void noStorageImplError() {
        ACLog.e(TAG, "No storage implementation found. Please setDataStorage first.");
    }

    public boolean clear() {
        IDataStorage iDataStorage = this.dataStorage;
        if (iDataStorage != null) {
            return iDataStorage.clear();
        }
        noStorageImplError();
        return false;
    }

    public boolean delete(String str) {
        IDataStorage iDataStorage = this.dataStorage;
        if (iDataStorage != null) {
            return iDataStorage.delete(str);
        }
        noStorageImplError();
        return false;
    }

    public String get(String str) {
        IDataEncrypt iDataEncrypt;
        IDataStorage iDataStorage = this.dataStorage;
        if (iDataStorage == null) {
            noStorageImplError();
            return null;
        }
        String str2 = iDataStorage.get(str);
        return (TextUtils.isEmpty(str2) || (iDataEncrypt = this.dataEncrypt) == null) ? str2 : iDataEncrypt.decrypt(str2);
    }

    public boolean save(String str, String str2) {
        if (this.dataStorage == null) {
            noStorageImplError();
            return false;
        }
        IDataEncrypt iDataEncrypt = this.dataEncrypt;
        if (iDataEncrypt != null) {
            str2 = iDataEncrypt.encrypt(str2);
        } else {
            ACLog.w(TAG, "No implementation of data encryption found. Will not encrypt the data. Please setDataEncrypt if you want to encrypt the data.");
        }
        return this.dataStorage.save(str, str2);
    }

    public void setDataEncrypt(IDataEncrypt iDataEncrypt) {
        this.dataEncrypt = iDataEncrypt;
    }

    public void setDataStorage(IDataStorage iDataStorage) {
        this.dataStorage = iDataStorage;
    }
}
