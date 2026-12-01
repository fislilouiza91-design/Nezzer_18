package com.ahe.android.hybridengine;

import android.text.TextUtils;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AHETemplateItem f7258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f7259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f7260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7261e;

    public h(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f7257a = "NULL";
        } else {
            this.f7257a = str;
        }
        this.f7259c = new ArrayList();
        this.f7260d = "" + System.nanoTime();
    }

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1858925671") ? (String) iSurgeon.surgeon$dispatch("1858925671", new Object[]{this}) : this.f7260d;
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "175867375")) {
            iSurgeon.surgeon$dispatch("175867375", new Object[]{this, str});
        } else {
            this.f7260d = str;
        }
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1777624070")) {
            return (String) iSurgeon.surgeon$dispatch("1777624070", new Object[]{this});
        }
        return "AHEError{biztype='" + this.f7257a + "', AHETemplateItem=" + this.f7258b + ", AHEErrorInfoList=" + this.f7259c + '}';
    }

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f7262a = System.currentTimeMillis();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f7263b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f7264c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f7265d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f7266e;

        public a(String str, String str2, int i12) {
            this.f7264c = str;
            this.f7263b = str2;
            this.f7265d = i12;
        }

        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-97495514")) {
                return (String) iSurgeon.surgeon$dispatch("-97495514", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("AHEErrorInfo{timeStamp=");
            sb2.append(this.f7262a);
            sb2.append(", serviceId='");
            sb2.append(this.f7263b);
            sb2.append("', featureType='");
            sb2.append(this.f7264c);
            sb2.append("', code=");
            sb2.append(this.f7265d);
            sb2.append(", reason='");
            return aa0.z0.b(sb2, this.f7266e, '}');
        }

        public a(String str, String str2, int i12, String str3) {
            this.f7264c = str;
            this.f7263b = str2;
            this.f7265d = i12;
            this.f7266e = str3;
        }
    }
}
