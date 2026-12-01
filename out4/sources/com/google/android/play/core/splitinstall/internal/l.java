package com.google.android.play.core.splitinstall.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.AssetManager;
import android.content.res.XmlResourceParser;
import android.os.Build;
import androidx.annotation.Nullable;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l {
    public final wj1.f a;
    public final Context b;
    public final j c;

    @Nullable
    public PackageInfo d;

    public l(Context context, wj1.f fVar) {
        j jVar = new j();
        this.a = fVar;
        this.b = context;
        this.c = jVar;
    }

    public final boolean a(File[] fileArr) throws XmlPullParserException, IOException {
        long j;
        PackageInfo packageInfoC = c();
        long longVersionCode = Build.VERSION.SDK_INT >= 28 ? packageInfoC.getLongVersionCode() : packageInfoC.versionCode;
        try {
            Constructor declaredConstructor = AssetManager.class.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            AssetManager assetManager = (AssetManager) declaredConstructor.newInstance(new Object[0]);
            int length = fileArr.length;
            do {
                length--;
                if (length < 0) {
                    return true;
                }
                File file = fileArr[length];
                j jVar = this.c;
                XmlResourceParser xmlResourceParserOpenXmlResourceParser = assetManager.openXmlResourceParser(((Integer) i0.f(assetManager, file.getPath(), Integer.class, "addAssetPath", String.class)).intValue(), "AndroidManifest.xml");
                jVar.a = xmlResourceParserOpenXmlResourceParser;
                if (xmlResourceParserOpenXmlResourceParser == null) {
                    throw new XmlPullParserException("Manifest file needs to be loaded before parsing.");
                }
                while (true) {
                    int next = jVar.a.next();
                    if (next != 2) {
                        if (next != 1) {
                        }
                    }
                    throw new XmlPullParserException("Couldn't find manifest entry at top-level.");
                }
                if (!jVar.a.getName().equals("manifest")) {
                    throw new XmlPullParserException("Couldn't find manifest entry at top-level.");
                }
                String attributeValue = jVar.a.getAttributeValue("http://schemas.android.com/apk/res/android", "versionCode");
                String attributeValue2 = jVar.a.getAttributeValue("http://schemas.android.com/apk/res/android", "versionCodeMajor");
                if (attributeValue == null) {
                    throw new XmlPullParserException("Manifest entry doesn't contain 'versionCode' attribute.");
                }
                try {
                    int i = Integer.parseInt(attributeValue);
                    if (attributeValue2 == null) {
                        j = i;
                    } else {
                        try {
                            j = (((long) Integer.parseInt(attributeValue2)) << 32) | (((long) i) & 4294967295L);
                        } catch (NumberFormatException e) {
                            throw new XmlPullParserException(android.taobao.windvane.embed.a.c("Couldn't parse versionCodeMajor to int: ", e.getMessage()));
                        }
                    }
                } catch (NumberFormatException e2) {
                    throw new XmlPullParserException(android.taobao.windvane.embed.a.c("Couldn't parse versionCode to int: ", e2.getMessage()));
                }
            } while (longVersionCode == j);
            return false;
        } catch (Exception e3) {
            throw new zzbl("Failed to invoke default constructor on class ".concat(AssetManager.class.getName()), e3);
        }
    }

    public final boolean b(File[] fileArr) {
        X509Certificate x509Certificate;
        PackageInfo packageInfoC = c();
        ArrayList<X509Certificate> arrayList = null;
        if (packageInfoC != null && packageInfoC.signatures != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Signature signature : packageInfoC.signatures) {
                try {
                    x509Certificate = (X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(signature.toByteArray()));
                } catch (CertificateException unused) {
                    x509Certificate = null;
                }
                if (x509Certificate != null) {
                    arrayList2.add(x509Certificate);
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            int length = fileArr.length;
            loop1: while (true) {
                length--;
                if (length < 0) {
                    return true;
                }
                try {
                    X509Certificate[][] x509CertificateArrA = q0.a(fileArr[length].getAbsolutePath());
                    if (x509CertificateArrA == null || x509CertificateArrA.length == 0 || x509CertificateArrA[0].length == 0 || arrayList.isEmpty()) {
                        break;
                        break;
                        break;
                        break;
                    }
                    for (X509Certificate x509Certificate2 : arrayList) {
                        for (X509Certificate[] x509CertificateArr : x509CertificateArrA) {
                            if (!x509CertificateArr[0].equals(x509Certificate2)) {
                            }
                        }
                    }
                } catch (Exception unused2) {
                }
            }
        }
        return false;
    }

    @Nullable
    public final PackageInfo c() {
        Context context = this.b;
        if (this.d == null) {
            try {
                this.d = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }
        return this.d;
    }
}
