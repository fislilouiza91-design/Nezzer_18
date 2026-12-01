package com.google.firebase.installations.local;

import androidx.annotation.NonNull;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import mk1.e;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class PersistedInstallation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f46531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final e f46532b;

    public enum RegistrationStatus {
        ATTEMPT_MIGRATION,
        NOT_GENERATED,
        UNREGISTERED,
        REGISTERED,
        REGISTER_ERROR
    }

    public PersistedInstallation(@NonNull e eVar) {
        this.f46532b = eVar;
    }

    public final File a() {
        if (this.f46531a == null) {
            synchronized (this) {
                try {
                    if (this.f46531a == null) {
                        e eVar = this.f46532b;
                        eVar.a();
                        this.f46531a = new File(eVar.f61947a.getFilesDir(), "PersistedInstallation." + this.f46532b.d() + ".json");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f46531a;
    }

    @NonNull
    public final void b(@NonNull a aVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", aVar.f46533b);
            jSONObject.put("Status", aVar.f46534c.ordinal());
            jSONObject.put("AuthToken", aVar.f46535d);
            jSONObject.put("RefreshToken", aVar.f46536e);
            jSONObject.put("TokenCreationEpochInSecs", aVar.f46538g);
            jSONObject.put("ExpiresInSecs", aVar.f46537f);
            jSONObject.put("FisError", aVar.f46539h);
            e eVar = this.f46532b;
            eVar.a();
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", eVar.f61947a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (fileCreateTempFile.renameTo(a())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    @NonNull
    public final a c() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(a());
            while (true) {
                try {
                    int i12 = fileInputStream.read(bArr, 0, 16384);
                    if (i12 < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i12);
                } catch (Throwable th2) {
                    try {
                        fileInputStream.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("Fid", null);
        RegistrationStatus registrationStatus = RegistrationStatus.ATTEMPT_MIGRATION;
        int iOptInt = jSONObject.optInt("Status", registrationStatus.ordinal());
        String strOptString2 = jSONObject.optString("AuthToken", null);
        String strOptString3 = jSONObject.optString("RefreshToken", null);
        long jOptLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String strOptString4 = jSONObject.optString("FisError", null);
        int i13 = b.f46547a;
        if (registrationStatus == null) {
            throw new NullPointerException("Null registrationStatus");
        }
        RegistrationStatus registrationStatus2 = RegistrationStatus.values()[iOptInt];
        if (registrationStatus2 != null) {
            return new a(strOptString, registrationStatus2, strOptString2, strOptString3, jOptLong2, jOptLong, strOptString4);
        }
        throw new NullPointerException("Null registrationStatus");
    }
}
