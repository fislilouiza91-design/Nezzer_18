package j0;

import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f14085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f14086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f14087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f14088e;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f14089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashMap f14090b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f14091c = 60000;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final HashMap f14092d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f14093e = CodeInputView.EMPTY_TEXT;

        public final c a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1450416418")) {
                return (c) iSurgeon.surgeon$dispatch("1450416418", new Object[]{this});
            }
            if (this.f14089a != null) {
                return new c(this);
            }
            throw new IllegalStateException("url == null");
        }

        public final void b(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2070014018")) {
            } else {
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                    return;
                }
                this.f14090b.put(str, str2);
            }
        }

        public final a c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1792261664") ? (a) iSurgeon.surgeon$dispatch("-1792261664", new Object[]{this, "GET"}) : this;
        }

        public final a d(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "313779668")) {
                return (a) iSurgeon.surgeon$dispatch("313779668", new Object[]{this, str});
            }
            if (str == null) {
                throw new IllegalArgumentException("url == null");
            }
            this.f14089a = str;
            return this;
        }
    }

    public c(a aVar) {
        this.f14084a = aVar.f14089a;
        this.f14085b = aVar.f14090b;
        this.f14086c = aVar.f14092d;
        this.f14087d = aVar.f14091c;
        this.f14088e = aVar.f14093e;
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1921478287")) {
            return (String) iSurgeon.surgeon$dispatch("-1921478287", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SsrRequest{url='");
        sb2.append(this.f14084a);
        sb2.append("', method='GET', headers=");
        sb2.append(this.f14085b);
        sb2.append(", extProperties=");
        sb2.append(this.f14086c);
        sb2.append(", timeoutMills=");
        return com.alibaba.fastjson.serializer.b.c(this.f14087d, ", seqNo='null'}", sb2);
    }
}
