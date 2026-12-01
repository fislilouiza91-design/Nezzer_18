package du;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.ae_dai_wrapper.service.UserTrackActionType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final Object e;
    public final String[] f;
    public final UserTrackActionType g;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public String a;
        public String b;
        public String c;
        public int d;
        public Object e;
        public String[] f;
        public UserTrackActionType g;

        public final f a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "252676404") ? (f) iSurgeon.surgeon$dispatch("252676404", new Object[]{this}) : new f(this);
        }

        public final a b(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2076852415")) {
                return (a) iSurgeon.surgeon$dispatch("2076852415", new Object[]{this, str});
            }
            this.b = str;
            return this;
        }

        public final a c(String... strArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-317887717")) {
                return (a) iSurgeon.surgeon$dispatch("-317887717", new Object[]{this, strArr});
            }
            this.f = strArr;
            return this;
        }

        public final a d(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "19007234")) {
                return (a) iSurgeon.surgeon$dispatch("19007234", new Object[]{this, str});
            }
            this.c = str;
            return this;
        }

        public final a e(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-707299117")) {
                return (a) iSurgeon.surgeon$dispatch("-707299117", new Object[]{this, obj});
            }
            this.e = obj;
            return this;
        }

        public final a f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1377838677") ? (a) iSurgeon.surgeon$dispatch("-1377838677", new Object[]{this, 0}) : this;
        }

        public final a g(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-510786452")) {
                return (a) iSurgeon.surgeon$dispatch("-510786452", new Object[]{this, Integer.valueOf(i)});
            }
            this.d = i;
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
            this.a = str;
            return this;
        }

        public final a j(UserTrackActionType userTrackActionType) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "503261372")) {
                return (a) iSurgeon.surgeon$dispatch("503261372", new Object[]{this, userTrackActionType});
            }
            this.g = userTrackActionType;
            return this;
        }
    }

    public f(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
    }

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1291331807") ? (String) iSurgeon.surgeon$dispatch("1291331807", new Object[]{this}) : this.b;
    }

    public final String[] b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1672812007") ? (String[]) iSurgeon.surgeon$dispatch("1672812007", new Object[]{this}) : this.f;
    }

    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1320130758") ? (String) iSurgeon.surgeon$dispatch("1320130758", new Object[]{this}) : this.c;
    }

    public final Object d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1702911559") ? iSurgeon.surgeon$dispatch("-1702911559", new Object[]{this}) : this.e;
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
        return InstrumentAPI.support(iSurgeon, "-123481272") ? ((Integer) iSurgeon.surgeon$dispatch("-123481272", new Object[]{this})).intValue() : this.d;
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
        return InstrumentAPI.support(iSurgeon, "-1783187260") ? (String) iSurgeon.surgeon$dispatch("-1783187260", new Object[]{this}) : this.a;
    }

    public final UserTrackActionType j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1828147806") ? (UserTrackActionType) iSurgeon.surgeon$dispatch("1828147806", new Object[]{this}) : this.g;
    }
}
