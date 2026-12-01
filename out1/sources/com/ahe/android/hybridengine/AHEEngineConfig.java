package com.ahe.android.hybridengine;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.videoc.AHEVideoControlConfig;
import com.ahe.jscore.sdk.context.AHEJSContextConfig;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.abilitykit.AKAbilityEngine;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class AHEEngineConfig {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f4776g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4777h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AHEJSContextConfig f4778i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f4779j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f4780k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f4781l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d f4782m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f4783n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final AHEOptimizeConfig f4784o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final b f4785p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f4786q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f4787r;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DownGradeType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RemoteTemplateDownloadNotificationType {
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4789b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4790c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f4791d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f4792e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f4793f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f4794g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f4795h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f4796i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f4797j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f4798k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public AHEJSContextConfig f4799l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public d f4800m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public AHEOptimizeConfig f4801n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final boolean f4802o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f4803p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public b f4804q;

        public a(String str) {
            this.f4788a = str;
            if (TextUtils.isEmpty(str)) {
                this.f4788a = "default_bizType";
            } else {
                this.f4788a = str;
            }
            this.f4791d = System.currentTimeMillis();
            this.f4790c = 1;
            this.f4792e = 100;
            this.f4793f = true;
            this.f4789b = 1000;
            this.f4794g = 100L;
            this.f4796i = -1;
            this.f4795h = CodeInputView.EMPTY_TEXT;
            this.f4799l = null;
            this.f4801n = null;
            this.f4802o = true;
            this.f4803p = false;
            this.f4798k = 1;
        }

        public final AHEEngineConfig a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1602989032") ? (AHEEngineConfig) iSurgeon.surgeon$dispatch("-1602989032", new Object[]{this}) : new AHEEngineConfig(this.f4788a, this);
        }

        public final a b(AHEJSContextConfig aHEJSContextConfig) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "100689119")) {
                return (a) iSurgeon.surgeon$dispatch("100689119", new Object[]{this, aHEJSContextConfig});
            }
            this.f4799l = aHEJSContextConfig;
            return this;
        }

        public final a c(d dVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-362760762")) {
                return (a) iSurgeon.surgeon$dispatch("-362760762", new Object[]{this, dVar});
            }
            this.f4800m = dVar;
            return this;
        }

        public final a d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "743496061")) {
                return (a) iSurgeon.surgeon$dispatch("743496061", new Object[]{this, 2});
            }
            this.f4790c = 2;
            return this;
        }

        public final a e(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "123203173")) {
                return (a) iSurgeon.surgeon$dispatch("123203173", new Object[]{this, Boolean.valueOf(z10)});
            }
            this.f4803p = z10;
            return this;
        }

        public final a f() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-235529793")) {
                return (a) iSurgeon.surgeon$dispatch("-235529793", new Object[]{this, Boolean.TRUE});
            }
            this.f4797j = true;
            return this;
        }

        public final a g(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-834328755")) {
                return (a) iSurgeon.surgeon$dispatch("-834328755", new Object[]{this, str});
            }
            this.f4795h = str;
            return this;
        }

        public final a h(AHEOptimizeConfig aHEOptimizeConfig) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1144656320")) {
                return (a) iSurgeon.surgeon$dispatch("1144656320", new Object[]{this, aHEOptimizeConfig});
            }
            this.f4801n = aHEOptimizeConfig;
            return this;
        }

        public final a i() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "541409959")) {
                return (a) iSurgeon.surgeon$dispatch("541409959", new Object[]{this, 2});
            }
            this.f4798k = 2;
            return this;
        }

        public final a j(b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "45741975")) {
                return (a) iSurgeon.surgeon$dispatch("45741975", new Object[]{this, bVar});
            }
            this.f4804q = bVar;
            return this;
        }

        public final a k(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "733869738")) {
                return (a) iSurgeon.surgeon$dispatch("733869738", new Object[]{this, Boolean.valueOf(z10)});
            }
            this.f4793f = z10;
            return this;
        }
    }

    public interface b {
        void a(Object obj, String str);

        Map<String, Object> b();
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f4805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f4806b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4807c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4808d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f4809e;
    }

    public interface d {
        void a(AHERuntimeContext aHERuntimeContext, c cVar);

        void b(AHERuntimeContext aHERuntimeContext, c cVar);
    }

    public AHEEngineConfig(@NonNull String str) {
        this(str, new a(str));
    }

    public final com.ahe.android.hybridengine.c a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1666585105")) {
            return (com.ahe.android.hybridengine.c) iSurgeon.surgeon$dispatch("1666585105", new Object[]{this});
        }
        return null;
    }

    public final f b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1360657025")) {
            return (f) iSurgeon.surgeon$dispatch("-1360657025", new Object[]{this});
        }
        return null;
    }

    public final AHEJSContextConfig c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-681379714") ? (AHEJSContextConfig) iSurgeon.surgeon$dispatch("-681379714", new Object[]{this}) : this.f4778i;
    }

    public final AKAbilityEngine d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1317073153")) {
            return (AKAbilityEngine) iSurgeon.surgeon$dispatch("-1317073153", new Object[]{this});
        }
        return null;
    }

    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "784381505") ? (String) iSurgeon.surgeon$dispatch("784381505", new Object[]{this}) : this.f4770a;
    }

    public final long f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1338028885") ? ((Long) iSurgeon.surgeon$dispatch("1338028885", new Object[]{this})).longValue() : this.f4772c;
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "148434782")) {
            ((Integer) iSurgeon.surgeon$dispatch("148434782", new Object[]{this})).getClass();
        }
    }

    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "385422708") ? (String) iSurgeon.surgeon$dispatch("385422708", new Object[]{this}) : this.f4777h;
    }

    public final d i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1220394065") ? (d) iSurgeon.surgeon$dispatch("-1220394065", new Object[]{this}) : this.f4782m;
    }

    public final AHEOptimizeConfig j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "199990683") ? (AHEOptimizeConfig) iSurgeon.surgeon$dispatch("199990683", new Object[]{this}) : this.f4784o;
    }

    public final int k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1095664195") ? ((Integer) iSurgeon.surgeon$dispatch("1095664195", new Object[]{this})).intValue() : this.f4771b;
    }

    public final int l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1691998732") ? ((Integer) iSurgeon.surgeon$dispatch("-1691998732", new Object[]{this})).intValue() : this.f4774e;
    }

    public final int m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1830903772") ? ((Integer) iSurgeon.surgeon$dispatch("-1830903772", new Object[]{this})).intValue() : this.f4781l;
    }

    public final b n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1301437234") ? (b) iSurgeon.surgeon$dispatch("1301437234", new Object[]{this}) : this.f4785p;
    }

    public final long o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1358329296") ? ((Long) iSurgeon.surgeon$dispatch("-1358329296", new Object[]{this})).longValue() : this.f4776g;
    }

    public final AHEVideoControlConfig<w5.c> p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-776159202")) {
            return (AHEVideoControlConfig) iSurgeon.surgeon$dispatch("-776159202", new Object[]{this});
        }
        return null;
    }

    public final boolean q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1048472023")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1048472023", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2117540006")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2117540006", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "187051439") ? ((Boolean) iSurgeon.surgeon$dispatch("187051439", new Object[]{this})).booleanValue() : this.f4786q;
    }

    public final boolean t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1827966222") ? ((Boolean) iSurgeon.surgeon$dispatch("-1827966222", new Object[]{this})).booleanValue() : this.f4787r;
    }

    public final boolean u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1709881360") ? ((Boolean) iSurgeon.surgeon$dispatch("-1709881360", new Object[]{this})).booleanValue() : this.f4780k;
    }

    public final boolean v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2028003316") ? ((Boolean) iSurgeon.surgeon$dispatch("-2028003316", new Object[]{this})).booleanValue() : this.f4779j;
    }

    public final boolean w() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-705619349")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-705619349", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean x() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "87273684")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("87273684", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1518848649") ? ((Boolean) iSurgeon.surgeon$dispatch("-1518848649", new Object[]{this})).booleanValue() : this.f4775f;
    }

    public final boolean z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-154112369")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-154112369", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public AHEEngineConfig(@NonNull String str, a aVar) {
        this.f4773d = 1;
        this.f4780k = true;
        this.f4781l = 1;
        this.f4786q = true;
        this.f4787r = false;
        this.f4770a = str;
        this.f4771b = aVar.f4789b;
        this.f4772c = aVar.f4791d;
        this.f4773d = aVar.f4790c;
        this.f4774e = aVar.f4792e;
        this.f4775f = aVar.f4793f;
        this.f4776g = Math.max(aVar.f4794g, 100L);
        if (TextUtils.isEmpty(str)) {
            this.f4770a = "default_bizType";
        }
        this.f4777h = aVar.f4795h;
        this.f4779j = aVar.f4797j;
        this.f4780k = true;
        this.f4781l = aVar.f4798k;
        this.f4786q = true;
        this.f4778i = aVar.f4799l;
        this.f4782m = aVar.f4800m;
        this.f4783n = aVar.f4802o;
        this.f4784o = aVar.f4801n;
        this.f4787r = aVar.f4803p;
        this.f4785p = aVar.f4804q;
    }
}
