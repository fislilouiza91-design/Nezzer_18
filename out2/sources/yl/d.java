package yl;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmOceanServerHeaderException;
import com.alibaba.sky.auth.user.pojo.CheckIfAccountExistResult;
import com.alibaba.sky.auth.user.pojo.LoginConfigs;
import com.alibaba.sky.auth.user.pojo.PopularEmailSuffix;
import com.alibaba.sky.auth.user.pojo.RegisterCheckRules;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static volatile d b;
    public final Handler a = new Handler(Looper.getMainLooper());

    public class a implements d61.f.a<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;
        public final /* synthetic */ zl.j b;

        /* JADX INFO: renamed from: yl.d$a$a, reason: collision with other inner class name */
        public class C0241a implements zl.j<RegisterCheckRules> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public C0241a() {
            }

            @Override // zl.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final void onSuccess(RegisterCheckRules registerCheckRules) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1281876186")) {
                    iSurgeon.surgeon$dispatch("-1281876186", new Object[]{this, registerCheckRules});
                } else {
                    a.this.b.onSuccess(registerCheckRules);
                }
            }

            @Override // zl.j
            public final void onFailed(int i, String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2106173011")) {
                    iSurgeon.surgeon$dispatch("-2106173011", new Object[]{this, Integer.valueOf(i), str});
                } else {
                    a.this.b.onFailed(i, str);
                }
            }
        }

        public a(String str, zl.j jVar) {
            this.a = str;
            this.b = jVar;
        }

        public final Object run(d61.f.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2069362311")) {
                return iSurgeon.surgeon$dispatch("-2069362311", new Object[]{this, bVar});
            }
            d.a(d.this, this.a, new C0241a());
            return null;
        }
    }

    public class b implements d61.f.a<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;
        public final /* synthetic */ zl.j b;

        public b(String str, zl.j jVar) {
            this.a = str;
            this.b = jVar;
        }

        public final Object run(d61.f.b bVar) {
            zl.j jVar = this.b;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "346474039")) {
                return iSurgeon.surgeon$dispatch("346474039", new Object[]{this, bVar});
            }
            bm.o oVar = new bm.o();
            oVar.b(this.a);
            try {
                CheckIfAccountExistResult checkIfAccountExistResult = (CheckIfAccountExistResult) oVar.request();
                if (checkIfAccountExistResult.isSuccess()) {
                    jVar.onSuccess(checkIfAccountExistResult);
                } else {
                    jVar.onFailed(checkIfAccountExistResult.getCode(), checkIfAccountExistResult.getCodeInfo());
                }
                return null;
            } catch (GdmBaseException e) {
                if (e instanceof GdmOceanServerHeaderException) {
                    GdmOceanServerHeaderException gdmOceanServerHeaderException = e;
                    if ("500".equals(gdmOceanServerHeaderException.code)) {
                        try {
                            jVar.onFailed(Integer.parseInt(gdmOceanServerHeaderException.serverErrorCode), gdmOceanServerHeaderException.getMessage());
                        } catch (NumberFormatException e2) {
                            jVar.onFailed(0, com.aidc.immortal.a.a.getString(2131890958));
                            HashMap map = new HashMap();
                            map.put("errCode", String.valueOf(0));
                            map.put("errMsg", e2.getMessage());
                            aj1.j.e("AEMember_register_signin_continue_failed", map);
                            dm.j.a("AeExtraApi_GetNextProcedureAction_Error", e2);
                        }
                    } else {
                        jVar.onFailed(0, com.aidc.immortal.a.a.getString(2131890958));
                        HashMap map2 = new HashMap();
                        map2.put("errCode", String.valueOf(0));
                        map2.put("errMsg", gdmOceanServerHeaderException.getMessage());
                        aj1.j.e("AEMember_register_signin_continue_failed", map2);
                    }
                } else {
                    jVar.onFailed(0, com.aidc.immortal.a.a.getString(2131890958));
                    HashMap map3 = new HashMap();
                    map3.put("errCode", String.valueOf(0));
                    map3.put("errMsg", e.getMessage());
                    aj1.j.e("AEMember_register_signin_continue_failed", map3);
                }
                dm.j.a("AeExtraApi_GetNextProcedureAction_Error", e);
                return null;
            }
        }
    }

    public static void a(d dVar, String str, a.C0241a c0241a) {
        dVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1878488121")) {
            iSurgeon.surgeon$dispatch("1878488121", new Object[]{dVar, str, c0241a});
            return;
        }
        bm.j jVar = new bm.j();
        jVar.b(str);
        jVar.asyncRequest(new e(dVar, c0241a));
    }

    public static d c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1678075504")) {
            return (d) iSurgeon.surgeon$dispatch("1678075504", new Object[0]);
        }
        if (b == null) {
            synchronized (d.class) {
                try {
                    if (b == null) {
                        b = new d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public final void b(String str, zl.j<RegisterCheckRules> jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1249682606")) {
            iSurgeon.surgeon$dispatch("-1249682606", new Object[]{this, str, jVar});
        } else {
            d61.e.b().b(new a(str, jVar));
        }
    }

    public final void d(zl.a aVar, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "474300493")) {
            iSurgeon.surgeon$dispatch("474300493", new Object[]{this, aVar, map});
        } else {
            d61.e.b().b(new c(this, aVar, map));
        }
    }

    public final void e(c.a aVar, HashMap map) {
        LoginConfigs loginConfigs;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1249356557")) {
            iSurgeon.surgeon$dispatch("1249356557", new Object[]{this, aVar, map});
            return;
        }
        vl.c cVar = new vl.c();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null) {
                cVar.putRequest((String) entry.getKey(), (String) entry.getValue());
            }
        }
        try {
            loginConfigs = (LoginConfigs) cVar.request();
        } catch (GdmBaseException e) {
            e.printStackTrace();
            dm.j.a("AeExtraApi_GetLoginConfigsCallbackImpl_Request_Error", e);
            loginConfigs = null;
        } catch (Exception e2) {
            e2.printStackTrace();
            dm.j.a("AeExtraApi_GetLoginConfigsCallbackImpl_Request_Error", e2);
            loginConfigs = null;
        }
        if (loginConfigs != null) {
            aVar.a(loginConfigs);
        } else {
            aVar.b();
        }
    }

    public final void f(String str, zl.j<CheckIfAccountExistResult> jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "70645951")) {
            iSurgeon.surgeon$dispatch("70645951", new Object[]{this, str, jVar});
        } else {
            d61.e.b().b(new b(str, jVar));
        }
    }

    public final void g(String str, SkyLoginOrRegisterFragment.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1216671087")) {
            iSurgeon.surgeon$dispatch("1216671087", new Object[]{this, str, bVar});
        } else {
            d61.e.b().b(new yl.b(this, str, bVar));
        }
    }

    public final void h(String str, yl.b.a aVar) {
        PopularEmailSuffix popularEmailSuffix;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-281688529")) {
            iSurgeon.surgeon$dispatch("-281688529", new Object[]{this, str, aVar});
            return;
        }
        try {
            bm.m mVar = new bm.m();
            mVar.b(str);
            popularEmailSuffix = (PopularEmailSuffix) mVar.request();
        } catch (Exception e) {
            dm.j.a("AeExtraApi_GetPopularEmailSuffixImpl_Request_Error", e);
            popularEmailSuffix = null;
        } catch (GdmBaseException e2) {
            dm.j.a("AeExtraApi_GetPopularEmailSuffixImpl_Request_Error", e2);
            popularEmailSuffix = null;
        }
        if (popularEmailSuffix != null) {
            aVar.b(popularEmailSuffix);
        } else {
            aVar.a();
        }
    }
}
