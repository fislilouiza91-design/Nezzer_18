package com.ahe.android.hybridengine;

import android.text.TextUtils;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AHETemplateItem f5155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f5156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f5157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5158e;

    public h(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f5154a = "NULL";
        } else {
            this.f5154a = str;
        }
        this.f5156c = new ArrayList();
        this.f5157d = CodeInputView.EMPTY_TEXT + System.nanoTime();
    }

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1858925671") ? (String) iSurgeon.surgeon$dispatch("1858925671", new Object[]{this}) : this.f5157d;
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "175867375")) {
            iSurgeon.surgeon$dispatch("175867375", new Object[]{this, str});
        } else {
            this.f5157d = str;
        }
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1777624070")) {
            return (String) iSurgeon.surgeon$dispatch("1777624070", new Object[]{this});
        }
        return "AHEError{biztype='" + this.f5154a + "', AHETemplateItem=" + this.f5155b + ", AHEErrorInfoList=" + this.f5156c + '}';
    }

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f5159a = System.currentTimeMillis();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f5160b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f5161c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f5162d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f5163e;

        public a(String str, String str2, int i10) {
            this.f5161c = str;
            this.f5160b = str2;
            this.f5162d = i10;
        }

        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-97495514")) {
                return (String) iSurgeon.surgeon$dispatch("-97495514", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("AHEErrorInfo{timeStamp=");
            sb2.append(this.f5159a);
            sb2.append(", serviceId='");
            sb2.append(this.f5160b);
            sb2.append("', featureType='");
            sb2.append(this.f5161c);
            sb2.append("', code=");
            sb2.append(this.f5162d);
            sb2.append(", reason='");
            return aa0.z0.b(sb2, this.f5163e, '}');
        }

        public a(String str, String str2, int i10, String str3) {
            this.f5161c = str;
            this.f5160b = str2;
            this.f5162d = i10;
            this.f5163e = str3;
        }
    }
}
