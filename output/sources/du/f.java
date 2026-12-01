package du;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.ae_dai_wrapper.service.UserTrackActionType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f51612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f51613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f51614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f51615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String[] f51616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final UserTrackActionType f51617g;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f51618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f51619b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f51620c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f51621d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Object f51622e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String[] f51623f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public UserTrackActionType f51624g;

        public final f a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "252676404") ? (f) iSurgeon.surgeon$dispatch("252676404", new Object[]{this}) : new f(this);
        }

        public final a b(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2076852415")) {
                return (a) iSurgeon.surgeon$dispatch("2076852415", new Object[]{this, str});
            }
            this.f51619b = str;
            return this;
        }

        public final a c(String... strArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-317887717")) {
                return (a) iSurgeon.surgeon$dispatch("-317887717", new Object[]{this, strArr});
            }
            this.f51623f = strArr;
            return this;
        }

        public final a d(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "19007234")) {
                return (a) iSurgeon.surgeon$dispatch("19007234", new Object[]{this, str});
            }
            this.f51620c = str;
            return this;
        }

        public final a e(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-707299117")) {
                return (a) iSurgeon.surgeon$dispatch("-707299117", new Object[]{this, obj});
            }
            this.f51622e = obj;
            return this;
        }

        public final a f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1377838677") ? (a) iSurgeon.surgeon$dispatch("-1377838677", new Object[]{this, 0}) : this;
        }

        public final a g(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-510786452")) {
                return (a) iSurgeon.surgeon$dispatch("-510786452", new Object[]{this, Integer.valueOf(i12)});
            }
            this.f51621d = i12;
            return this;
        }

        public final a h() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "899536663") ? (a) iSurgeon.surgeon$dispatch("899536663", new Object[]{this, null}) : this;
        }

        public final a i(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "507608388")) {
                return (a) iSurgeon.surgeon$dispatch("507608388", new Object[]{this, str});
            }
            this.f51618a = str;
            return this;
        }

        public final a j(UserTrackActionType userTrackActionType) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "503261372")) {
                return (a) iSurgeon.surgeon$dispatch("503261372", new Object[]{this, userTrackActionType});
            }
            this.f51624g = userTrackActionType;
            return this;
        }
    }

    public f(a aVar) {
        this.f51611a = aVar.f51618a;
        this.f51612b = aVar.f51619b;
        this.f51613c = aVar.f51620c;
        this.f51614d = aVar.f51621d;
        this.f51615e = aVar.f51622e;
        this.f51616f = aVar.f51623f;
        this.f51617g = aVar.f51624g;
    }

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1291331807") ? (String) iSurgeon.surgeon$dispatch("1291331807", new Object[]{this}) : this.f51612b;
    }

    public final String[] b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1672812007") ? (String[]) iSurgeon.surgeon$dispatch("1672812007", new Object[]{this}) : this.f51616f;
    }

    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1320130758") ? (String) iSurgeon.surgeon$dispatch("1320130758", new Object[]{this}) : this.f51613c;
    }

    public final Object d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1702911559") ? iSurgeon.surgeon$dispatch("-1702911559", new Object[]{this}) : this.f51615e;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-123511063")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-123511063", new Object[]{this})).intValue();
        }
        return 0;
    }

    public final int f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-123481272") ? ((Integer) iSurgeon.surgeon$dispatch("-123481272", new Object[]{this})).intValue() : this.f51614d;
    }

    public final View g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2013546043")) {
            return (View) iSurgeon.surgeon$dispatch("2013546043", new Object[]{this});
        }
        return null;
    }

    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "189237954")) {
            return (String) iSurgeon.surgeon$dispatch("189237954", new Object[]{this});
        }
        return null;
    }

    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1783187260") ? (String) iSurgeon.surgeon$dispatch("-1783187260", new Object[]{this}) : this.f51611a;
    }

    public final UserTrackActionType j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1828147806") ? (UserTrackActionType) iSurgeon.surgeon$dispatch("1828147806", new Object[]{this}) : this.f51617g;
    }
}
