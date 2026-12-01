package bc0;

import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.navigation.service.pojo.WeexUrlConvertRule;
import com.taobao.ju.track.impl.TrackImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f5809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f5810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f5811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f5812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f5813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f5814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f5815g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f5816h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5817i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5818j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5819k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f5820l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f5821m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5822n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5823o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5824p = false;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f5825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f5826b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f5827c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f5828d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f5829e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f5830f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f5831g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f5832h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f5833i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f5834j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f5835k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f5836l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public String f5837m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f5838n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f5839o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f5840p = false;

        public final q a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1166282689")) {
                return (q) iSurgeon.surgeon$dispatch("-1166282689", new Object[]{this});
            }
            q qVar = new q();
            qVar.f5809a = this.f5825a;
            qVar.f5810b = this.f5826b;
            qVar.f5811c = this.f5827c;
            qVar.f5812d = this.f5828d;
            qVar.f5813e = this.f5829e;
            qVar.f5814f = this.f5830f;
            qVar.f5815g = this.f5831g;
            qVar.f5816h = this.f5832h;
            qVar.f5817i = this.f5833i;
            qVar.f5818j = this.f5834j;
            qVar.f5819k = this.f5835k;
            qVar.f5820l = this.f5836l;
            qVar.f5821m = this.f5837m;
            qVar.f5822n = this.f5838n;
            qVar.f5823o = this.f5839o;
            qVar.f5824p = this.f5840p;
            return qVar;
        }

        public final a b(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-40405342")) {
                return (a) iSurgeon.surgeon$dispatch("-40405342", new Object[]{this, str});
            }
            if (str == null || str.isEmpty()) {
                str = ",";
            }
            this.f5828d = str;
            return this;
        }

        public final a c(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-570925939")) {
                return (a) iSurgeon.surgeon$dispatch("-570925939", new Object[]{this, str});
            }
            if (str == null || str.isEmpty()) {
                str = WeexUrlConvertRule.KEY_QUERY_PATH_VALUE;
            }
            this.f5829e = str;
            return this;
        }

        public final a d(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "328689248")) {
                return (a) iSurgeon.surgeon$dispatch("328689248", new Object[]{this, str});
            }
            if (str == null || str.isEmpty()) {
                str = "USD";
            }
            this.f5832h = str;
            return this;
        }

        public final a e(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1814502187")) {
                return (a) iSurgeon.surgeon$dispatch("-1814502187", new Object[]{this, Integer.valueOf(i12)});
            }
            this.f5835k = i12;
            return this;
        }

        public final a f(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "282085665")) {
                return (a) iSurgeon.surgeon$dispatch("282085665", new Object[]{this, str});
            }
            this.f5836l = str;
            return this;
        }

        public final a g(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1698282337")) {
                return (a) iSurgeon.surgeon$dispatch("-1698282337", new Object[]{this, str});
            }
            if (str == null || str.isEmpty()) {
                str = TrackImpl.PARAM_INTERNAL_SPM_SPLIT;
            }
            this.f5830f = str;
            return this;
        }

        public final a h(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1442478431")) {
                return (a) iSurgeon.surgeon$dispatch("1442478431", new Object[]{this, Integer.valueOf(i12)});
            }
            this.f5834j = i12;
            return this;
        }

        public final a i(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1475319436")) {
                return (a) iSurgeon.surgeon$dispatch("1475319436", new Object[]{this, Integer.valueOf(i12)});
            }
            this.f5833i = i12;
            return this;
        }

        public final a j(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-694696167")) {
                return (a) iSurgeon.surgeon$dispatch("-694696167", new Object[]{this, str});
            }
            this.f5837m = str;
            return this;
        }

        public final a k(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1254310389")) {
                return (a) iSurgeon.surgeon$dispatch("-1254310389", new Object[]{this, str});
            }
            this.f5827c = str;
            return this;
        }

        public final a l(boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1411721917")) {
                return (a) iSurgeon.surgeon$dispatch("1411721917", new Object[]{this, Boolean.valueOf(z12)});
            }
            this.f5840p = z12;
            return this;
        }

        public final a m(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1686203395")) {
                return (a) iSurgeon.surgeon$dispatch("-1686203395", new Object[]{this, str});
            }
            if (str == null || str.isEmpty()) {
                str = Constants.Event.PARAM_DIRECTION_LEFT;
            }
            this.f5831g = str;
            return this;
        }

        public final a n(float f12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "436396910")) {
                return (a) iSurgeon.surgeon$dispatch("436396910", new Object[]{this, Float.valueOf(f12)});
            }
            this.f5826b = f12;
            return this;
        }

        public final a o(boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1704517051")) {
                return (a) iSurgeon.surgeon$dispatch("1704517051", new Object[]{this, Boolean.valueOf(z12)});
            }
            this.f5839o = z12;
            return this;
        }

        public final a p(boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "205082981")) {
                return (a) iSurgeon.surgeon$dispatch("205082981", new Object[]{this, Boolean.valueOf(z12)});
            }
            this.f5838n = z12;
            return this;
        }

        public final a q(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "590519587")) {
                return (a) iSurgeon.surgeon$dispatch("590519587", new Object[]{this, str});
            }
            this.f5825a = str;
            return this;
        }
    }
}
