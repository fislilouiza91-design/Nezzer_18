package c70;

import androidx.fragment.app.FragmentActivity;
import com.alibaba.droid.ripper.c;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.viewmodel.recommend.AIStoreRcmdHelper$1;
import com.aliexpress.component.searchframework.outservice.rcmd.IRcmdService;
import com.aliexpress.component.searchframework.rcmd.detail.DetailStoreRcmdManager;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import ke.f;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kv1.a<IRcmdService> a;

    @Nullable
    public String b;

    @Nullable
    public FragmentActivity c;

    @Nullable
    public f d;

    @Nullable
    public DetailStoreRcmdManager e;
    public boolean f;

    public a() {
        this(null);
    }

    @Nullable
    public final DetailStoreRcmdManager a(@Nullable HashMap map) {
        Object obj;
        Set<Map.Entry> setEntrySet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1035332937")) {
            return (DetailStoreRcmdManager) iSurgeon.surgeon$dispatch("1035332937", new Object[]{this, map});
        }
        l lVar = null;
        if (this.c == null || this.d == null) {
            return null;
        }
        DetailStoreRcmdManager detailStoreRcmdManager = this.e;
        if (detailStoreRcmdManager != null) {
            return detailStoreRcmdManager;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1188283125")) {
            return (DetailStoreRcmdManager) iSurgeon2.surgeon$dispatch("-1188283125", new Object[]{this, map});
        }
        DetailStoreRcmdManager.a storeRcmdBuilder = ((IRcmdService) this.a.invoke()).getStoreRcmdBuilder();
        storeRcmdBuilder.e();
        storeRcmdBuilder.d(this.c);
        storeRcmdBuilder.f(this.d);
        if (map != null) {
            storeRcmdBuilder.a(new JSONObject(map));
        }
        try {
            JSONObject object = JSON.parseObject(this.b);
            if (object != null && (setEntrySet = object.entrySet()) != null) {
                for (Map.Entry entry : setEntrySet) {
                    storeRcmdBuilder.b((String) entry.getKey(), entry.getValue().toString());
                }
                lVar = l.a;
            }
            obj = Result.constructor-impl(lVar);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.toString();
        }
        DetailStoreRcmdManager detailStoreRcmdManagerC = storeRcmdBuilder.c();
        this.e = detailStoreRcmdManagerC;
        i.e(detailStoreRcmdManagerC, "built");
        return detailStoreRcmdManagerC;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-968691944") ? ((Boolean) iSurgeon.surgeon$dispatch("-968691944", new Object[]{this})).booleanValue() : this.f;
    }

    public final void c(@Nullable FragmentActivity fragmentActivity, @Nullable f fVar, @Nullable String str, @Nullable HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "578411185")) {
            iSurgeon.surgeon$dispatch("578411185", new Object[]{this, fragmentActivity, fVar, str, map, Boolean.TRUE});
            return;
        }
        this.c = fragmentActivity;
        this.d = fVar;
        this.b = str;
        this.f = true;
        DetailStoreRcmdManager detailStoreRcmdManagerA = a(map);
        if (detailStoreRcmdManagerA != null) {
            HashMap map2 = new HashMap();
            map2.put("supportNewDetail", "true");
            detailStoreRcmdManagerA.e(map2);
            detailStoreRcmdManagerA.i();
        }
    }

    public a(Object obj) {
        AIStoreRcmdHelper$1 aIStoreRcmdHelper$1 = new kv1.a<IRcmdService>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.recommend.AIStoreRcmdHelper$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final IRcmdService m778invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1097109243")) {
                    return (IRcmdService) iSurgeon.surgeon$dispatch("1097109243", new Object[]{this});
                }
                c serviceInstance = c.getServiceInstance(IRcmdService.class);
                i.e(serviceInstance, "getServiceInstance(IRcmdService::class.java)");
                return (IRcmdService) serviceInstance;
            }
        };
        i.f(aIStoreRcmdHelper$1, "rcmdServiceProvider");
        this.a = aIStoreRcmdHelper$1;
    }
}
