package com.aliexpress.android.home.base.lawfulpermission.ru;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import com.alibaba.aliexpresshd.home.manager.v;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.Map;
import kotlin.f;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class DataModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a b = new a();

    @NotNull
    public static final kotlin.e<DataModel> c = f.b(new kv1.a<DataModel>() { // from class: com.aliexpress.android.home.base.lawfulpermission.ru.DataModel$Companion$instance$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final DataModel m614invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-179207999") ? (DataModel) iSurgeon.surgeon$dispatch("-179207999", new Object[]{this}) : new DataModel();
        }
    });

    @NotNull
    public static final String d = "ru_version_control";

    @NotNull
    public static final String e = "ru_lawful_control_version";

    @NotNull
    public static final String f = "lawful_control_version";

    @NotNull
    public final e0<Boolean> a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final DataModel a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1480066677") ? (DataModel) iSurgeon.surgeon$dispatch("-1480066677", new Object[]{this}) : (DataModel) DataModel.c.getValue();
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-892194171") ? (String) iSurgeon.surgeon$dispatch("-892194171", new Object[]{this}) : DataModel.d;
        }
    }

    public static final class b implements OConfigListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public static void a(DataModel dataModel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1118174209")) {
                iSurgeon.surgeon$dispatch("-1118174209", new Object[]{dataModel});
            } else {
                a aVar = DataModel.b;
                dataModel.c();
            }
        }

        public final void onConfigUpdate(@NotNull String str, @NotNull Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1750013450")) {
                iSurgeon.surgeon$dispatch("1750013450", new Object[]{this, str, map});
                return;
            }
            i.f(str, "namespace");
            i.f(map, "map");
            if (DataModel.b.b().equals(str)) {
                new Handler(Looper.getMainLooper()).post(new v(DataModel.this, 1));
            }
        }
    }

    public DataModel() {
        b bVar = new b();
        this.a = new e0<>();
        OrangeConfig.getInstance().registerListener(new String[]{d}, bVar, false);
    }

    public final long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1127737752")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1127737752", new Object[]{this})).longValue();
        }
        String config = OrangeConfig.getInstance().getConfig(d, f, "0");
        i.e(config, "getInstance().getConfig(…MESPACE, ORANGE_KEY, \"0\")");
        try {
            return Long.parseLong(config);
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    @NotNull
    public final LiveData<Boolean> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "928820910")) {
            return (LiveData) iSurgeon.surgeon$dispatch("928820910", new Object[]{this});
        }
        c();
        return this.a;
    }

    public final void c() {
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "866283242")) {
            iSurgeon.surgeon$dispatch("866283242", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "583962123")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("583962123", new Object[]{this})).booleanValue();
        } else if (a() > ib0.a.c().i(e, 0L)) {
            zBooleanValue = true;
        }
        e0<Boolean> e0Var = this.a;
        if (e0Var.d() == null) {
            e0Var.m(Boolean.valueOf(zBooleanValue));
        } else {
            if (i.a(e0Var.d(), Boolean.valueOf(zBooleanValue))) {
                return;
            }
            e0Var.m(Boolean.valueOf(zBooleanValue));
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1445543494")) {
            iSurgeon.surgeon$dispatch("-1445543494", new Object[]{this});
            return;
        }
        ib0.a aVarC = ib0.a.c();
        String str = e;
        long jI = aVarC.i(str, 0L);
        long jA = a();
        if (jI < jA) {
            ib0.a.c().x(str, jA);
        }
        this.a.m(Boolean.FALSE);
    }
}
