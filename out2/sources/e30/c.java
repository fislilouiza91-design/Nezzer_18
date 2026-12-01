package e30;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import b30.e;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.norm.IConfigAdapter;
import com.aliexpress.android.globalhouyi.utils.Monitor;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Monitor.TargetClass
public final class c implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public volatile boolean a;
    public volatile String b;

    @Monitor.TargetField(name = "time_travel_sec")
    public volatile long c;

    public static class a {
        public static final c a;

        static {
            c cVar = new c();
            cVar.a = false;
            cVar.c = 0L;
            a = cVar;
        }
    }

    public static b g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1012465478")) {
            return (b) iSurgeon.surgeon$dispatch("-1012465478", new Object[0]);
        }
        return !PopLayer.m().x() ? d.e() : a.a;
    }

    @Override // e30.b
    public final Map<String, ?> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1184994374") ? (Map) iSurgeon.surgeon$dispatch("1184994374", new Object[]{this}) : e.f();
    }

    @Override // e30.b
    public final void b(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-671585894")) {
            iSurgeon.surgeon$dispatch("-671585894", new Object[]{this, Integer.valueOf(i), str});
        } else {
            e.a(i, str);
        }
    }

    @Override // e30.b
    public final void c(long j, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "7466364")) {
            iSurgeon.surgeon$dispatch("7466364", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2), Long.valueOf(j)});
            return;
        }
        try {
            if (z) {
                m(j, z2);
            } else {
                o();
            }
        } catch (Throwable th) {
            f.h("PopLayerMockSubAdapter.setMockTimeTravelSec.error", th);
        }
    }

    @Override // e30.b
    public final void clearMockCheckInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1528407769")) {
            iSurgeon.surgeon$dispatch("-1528407769", new Object[]{this});
        } else {
            e.c();
            e.z(InitSecurityBridge.BLANK_STRING);
        }
    }

    @Override // e30.b
    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-13303214")) {
            iSurgeon.surgeon$dispatch("-13303214", new Object[]{this, str});
        } else {
            e.z(str);
        }
    }

    public final void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "820625371")) {
            iSurgeon.surgeon$dispatch("820625371", new Object[]{this, str});
            return;
        }
        try {
            r30.c.L().i();
            PopLayer.m().a0();
            this.b = str;
            this.a = true;
            f.f("PopLayerMockSubAdapter.startMock.success", new Object[0]);
        } catch (Throwable th) {
            f.h("PopLayerMockSubAdapter.doMock.error", th);
        }
    }

    public final void f(com.aliexpress.android.globalhouyi.trigger.b bVar, IConfigAdapter iConfigAdapter) throws IllegalAccessException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1736922718")) {
            iSurgeon.surgeon$dispatch("1736922718", new Object[]{this, bVar, iConfigAdapter});
            return;
        }
        Field field = null;
        p30.b bVar2 = null;
        for (Field field2 : com.aliexpress.android.globalhouyi.trigger.b.class.getDeclaredFields()) {
            field2.setAccessible(true);
            if (field2.get(bVar) instanceof p30.b) {
                bVar2 = (p30.b) field2.get(bVar);
                for (Field field3 : p30.b.class.getDeclaredFields()) {
                    field3.setAccessible(true);
                    if (field3.get(bVar2) instanceof IConfigAdapter) {
                        field = field3;
                        break;
                    }
                }
            }
        }
        if (field != null) {
            field.set(bVar2, iConfigAdapter);
        }
    }

    @Override // e30.b
    public final Set getMockCheckedIndexIDs() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1635351591") ? (Set) iSurgeon.surgeon$dispatch("-1635351591", new Object[]{this, 2}) : e.q(2);
    }

    @Override // e30.b
    public final String getMockConfig() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "975969502") ? (String) iSurgeon.surgeon$dispatch("975969502", new Object[]{this}) : this.b;
    }

    @Override // e30.b
    public final String getMockParamData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1994650545") ? (String) iSurgeon.surgeon$dispatch("1994650545", new Object[]{this}) : e.r();
    }

    @Override // e30.b
    public final String getPersistentMockData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "799628029") ? (String) iSurgeon.surgeon$dispatch("799628029", new Object[]{this}) : e.h();
    }

    @Override // e30.b
    public final long getPersistentTimeTravelSec() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-505148291") ? ((Long) iSurgeon.surgeon$dispatch("-505148291", new Object[]{this})).longValue() : e.t();
    }

    @Override // e30.b
    public final long getTimeTravelSec() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "741588102") ? ((Long) iSurgeon.surgeon$dispatch("741588102", new Object[]{this})).longValue() : this.c;
    }

    public final void h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1023341439")) {
            iSurgeon.surgeon$dispatch("-1023341439", new Object[]{this, str});
        } else {
            e.y(str);
        }
    }

    public final void i(long j, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2056161618")) {
            iSurgeon.surgeon$dispatch("-2056161618", new Object[]{this, Long.valueOf(j), Boolean.valueOf(z)});
            return;
        }
        this.c = j;
        if (z) {
            e.A(j);
        } else {
            e.A(0L);
        }
    }

    @Override // e30.b
    public final boolean isConstraintMocking() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1210128983")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1210128983", new Object[]{this})).booleanValue();
        }
        try {
            JSONObject object = JSON.parseObject(e.r());
            if (object != null && object.containsKey("isConstraintMock")) {
                return object.getBoolean("isConstraintMock").booleanValue();
            }
        } catch (Throwable th) {
            f.h("PopGlobalInfoManager.isConstraintMocking.error.", th);
        }
        return false;
    }

    @Override // e30.b
    public final boolean isConstraintMockingDone() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "79177845")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("79177845", new Object[]{this})).booleanValue();
        }
        if (isConstraintMocking()) {
            Set mockCheckedIndexIDs = getMockCheckedIndexIDs();
            ArrayList arrayList = mockCheckedIndexIDs != null ? new ArrayList(mockCheckedIndexIDs) : new ArrayList();
            List<String> listI = r30.c.L().b.i();
            if (listI != null && !listI.isEmpty() && (arrayList.isEmpty() || !arrayList.equals(listI))) {
                return false;
            }
        }
        return true;
    }

    @Override // e30.b
    public final boolean isConstraintMockingForceCheck() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2131018054")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2131018054", new Object[]{this})).booleanValue();
        }
        try {
            JSONObject object = JSON.parseObject(getMockParamData());
            if (object != null && object.containsKey("isForceCheck")) {
                return object.getBoolean("isForceCheck").booleanValue();
            }
        } catch (Throwable th) {
            f.h("PopGlobalInfoManager.isConstraintMockingForceCheck.error.", th);
        }
        return false;
    }

    @Override // e30.b
    public final boolean isMocking() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1188617178") ? ((Boolean) iSurgeon.surgeon$dispatch("1188617178", new Object[]{this})).booleanValue() : this.a;
    }

    @Override // e30.b
    public final boolean isPersistentMocking() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-956730735") ? ((Boolean) iSurgeon.surgeon$dispatch("-956730735", new Object[]{this})).booleanValue() : true ^ TextUtils.isEmpty(getPersistentMockData());
    }

    public final void j(r30.c cVar, String str) throws IllegalAccessException, JSONException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-698398653")) {
            iSurgeon.surgeon$dispatch("-698398653", new Object[]{this, cVar, str});
        } else if (cVar.n().g() instanceof e30.a) {
            ((e30.a) cVar.n().g()).b = new org.json.JSONObject(str);
        } else {
            f(cVar.n(), new e30.a(cVar.n().g(), new org.json.JSONObject(str)));
        }
    }

    public final boolean k(r30.c cVar) throws IllegalAccessException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1087093419")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1087093419", new Object[]{this, cVar})).booleanValue();
        }
        if (!(cVar.n().g() instanceof e30.a)) {
            return false;
        }
        f(cVar.n(), ((e30.a) cVar.n().g()).a);
        return true;
    }

    public final synchronized void l(String str, String str2, boolean z, boolean z2) {
        try {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "506717868")) {
                iSurgeon.surgeon$dispatch("506717868", new Object[]{this, str, Boolean.valueOf(z), Boolean.valueOf(z2), str2});
                return;
            }
            try {
                if (z) {
                    h(str);
                } else {
                    h(InitSecurityBridge.BLANK_STRING);
                }
                clearMockCheckInfo();
                if (z2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-164038939")) {
                        iSurgeon2.surgeon$dispatch("-164038939", new Object[]{this, str2});
                    } else {
                        e.z(str2);
                    }
                }
                j(r30.c.L(), str);
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    new Handler(Looper.getMainLooper()).post(new com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.c(this, str, 3));
                } else {
                    e(str);
                }
            } catch (Throwable th) {
                f.h("PopLayerMockSubAdapter.startMock.error", th);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void m(long j, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1973644312")) {
            iSurgeon.surgeon$dispatch("1973644312", new Object[]{this, Long.valueOf(j), Boolean.valueOf(z)});
        } else {
            i(j, z);
            f.f("PopLayerMockSubAdapter.startMockTimeTravelSec.success", new Object[0]);
        }
    }

    public final synchronized void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1379827526")) {
            iSurgeon.surgeon$dispatch("-1379827526", new Object[]{this});
            return;
        }
        try {
            h(InitSecurityBridge.BLANK_STRING);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-164038939")) {
                iSurgeon2.surgeon$dispatch("-164038939", new Object[]{this, InitSecurityBridge.BLANK_STRING});
            } else {
                e.z(InitSecurityBridge.BLANK_STRING);
            }
            if (k(r30.c.L())) {
                PopLayer.m().a0();
                f.f("PopLayerMockSubAdapter.stopMock.success Page.", new Object[0]);
            }
            this.b = null;
            this.a = false;
            f.f("PopLayerMockSubAdapter.stopMock.success", new Object[0]);
        } catch (Throwable th) {
            f.h("PopLayerMockSubAdapter.stopMock.error", th);
        }
    }

    public final synchronized void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1338633306")) {
            iSurgeon.surgeon$dispatch("-1338633306", new Object[]{this});
        } else {
            i(0L, true);
        }
    }

    @Override // e30.b
    public final void putConfigMockData(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1227391895")) {
            iSurgeon.surgeon$dispatch("-1227391895", new Object[]{this, str});
        } else {
            e.y(str);
        }
    }

    @Override // e30.b
    public final void putPersistentTimeTravelSec(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-173126654")) {
            iSurgeon.surgeon$dispatch("-173126654", new Object[]{this, Long.valueOf(j)});
        } else {
            e.A(j);
        }
    }

    @Override // e30.b
    public final void setMock(boolean z, String str, boolean z2, boolean z3, long j, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "576589704")) {
            iSurgeon.surgeon$dispatch("576589704", new Object[]{this, Boolean.valueOf(z), str, Boolean.valueOf(z2), Boolean.valueOf(z3), Long.valueOf(j), str2});
            return;
        }
        try {
            if (z) {
                l(str, str2, z2, z3);
                m(j, z2);
            } else {
                n();
                o();
            }
        } catch (Throwable th) {
            f.h("PopLayerMockSubAdapter.setMock.error", th);
        }
    }
}
