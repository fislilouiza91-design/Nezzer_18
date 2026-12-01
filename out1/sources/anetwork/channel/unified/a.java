package anetwork.channel.unified;

import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.cache.Cache;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.alivfssdk.cache.IAVFSCache;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import u3.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f4365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Cache f4366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f4367c;

    @Override // l3.a
    public final void cancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "936669259")) {
            iSurgeon.surgeon$dispatch("936669259", new Object[]{this});
        } else {
            this.f4367c = true;
            this.f4365a.f4419a.f4338i.ret = 2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:33:0x00af  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c3  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        boolean zEquals;
        char c10;
        Cache.Entry entry;
        boolean z10;
        int length;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1252781434")) {
            iSurgeon.surgeon$dispatch("1252781434", new Object[]{this});
            return;
        }
        if (this.f4367c) {
            return;
        }
        RequestStatistic requestStatistic = this.f4365a.f4419a.f4338i;
        if (requestStatistic.reqTaskStart <= 0) {
            requestStatistic.reqTaskStart = System.currentTimeMillis();
        }
        if (this.f4366b != null) {
            String strC = this.f4365a.f4419a.c();
            l3.c cVar = this.f4365a.f4419a.f4331b;
            String str = (String) Collections.unmodifiableMap(cVar.f14517f).get("Cache-Control");
            boolean zEquals2 = "no-store".equals(str);
            long jCurrentTimeMillis = System.currentTimeMillis();
            aVar = null;
            a3.a aVar = null;
            if (zEquals2) {
                ((b3.a) this.f4366b).c(strC);
                entry = null;
                zEquals = false;
            } else {
                zEquals = "no-cache".equals(str);
                b3.a aVar2 = (b3.a) this.f4366b;
                aVar2.getClass();
                if (b3.a.f4463d) {
                    try {
                        IAVFSCache iAVFSCache = aVar2.f4469c;
                        if (iAVFSCache != null) {
                            entry = (Cache.Entry) iAVFSCache.objectForKey(q.d(strC));
                        } else {
                            c10 = 2;
                        }
                    } catch (Exception e10) {
                        c10 = 2;
                        ALog.d("anet.AVFSCacheImpl", "get cache failed", null, e10, new Object[0]);
                    }
                    entry = null;
                    String str2 = this.f4365a.f4421c;
                    if (entry != null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z10);
                    Long lValueOf = Long.valueOf(requestStatistic.cacheTime);
                    if (entry != null) {
                        length = entry.data.length;
                    } else {
                        length = 0;
                    }
                    Integer numValueOf = Integer.valueOf(length);
                    Object[] objArr = new Object[8];
                    objArr[0] = "hit";
                    objArr[1] = boolValueOf;
                    objArr[c10] = "cost";
                    objArr[3] = lValueOf;
                    objArr[4] = "length";
                    objArr[5] = numValueOf;
                    objArr[6] = "key";
                    objArr[7] = strC;
                    ALog.f("anet.CacheTask", "read cache", str2, objArr);
                } else {
                    entry = null;
                }
                c10 = 2;
                String str3 = this.f4365a.f4421c;
                if (entry != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                Boolean boolValueOf2 = Boolean.valueOf(z10);
                Long lValueOf2 = Long.valueOf(requestStatistic.cacheTime);
                if (entry != null) {
                    length = entry.data.length;
                } else {
                    length = 0;
                }
                Integer numValueOf2 = Integer.valueOf(length);
                Object[] objArr2 = new Object[8];
                objArr2[0] = "hit";
                objArr2[1] = boolValueOf2;
                objArr2[c10] = "cost";
                objArr2[3] = lValueOf2;
                objArr2[4] = "length";
                objArr2[5] = numValueOf2;
                objArr2[6] = "key";
                objArr2[7] = strC;
                ALog.f("anet.CacheTask", "read cache", str3, objArr2);
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            requestStatistic.cacheTime = jCurrentTimeMillis2 - jCurrentTimeMillis;
            if (entry == null || zEquals || !entry.isFresh()) {
                if (this.f4367c) {
                    return;
                }
                f fVar = new f(this.f4365a, zEquals2 ? null : this.f4366b, entry);
                this.f4365a.f4423e = fVar;
                fVar.run();
                return;
            }
            if (this.f4365a.f4422d.compareAndSet(false, true)) {
                this.f4365a.d();
                requestStatistic.ret = 1;
                requestStatistic.statusCode = 200;
                requestStatistic.netErrorCode = 200;
                requestStatistic.msg = "SUCCESS";
                requestStatistic.protocolType = "cache";
                requestStatistic.rspEnd = jCurrentTimeMillis2;
                g3.a.f13434b.a(requestStatistic.span, "netRspRecvEnd", null);
                requestStatistic.processTime = jCurrentTimeMillis2 - requestStatistic.start;
                g gVar = this.f4365a;
                ALog.f("anet.CacheTask", "hit fresh cache", gVar.f4421c, "URL", gVar.f4419a.f4331b.f14513b.f16359e);
                Map<String, List<String>> map = entry.responseHeaders;
                if (map != null) {
                    map.put("x-protocol", Arrays.asList(requestStatistic.protocolType));
                }
                this.f4365a.f4420b.onResponseCode(200, entry.responseHeaders);
                a4.a aVar3 = this.f4365a.f4420b;
                byte[] bArr = entry.data;
                int length2 = bArr.length;
                int length3 = bArr.length;
                if (length3 >= 0 && length3 <= bArr.length) {
                    aVar = new a3.a(bArr, length3);
                }
                aVar3.onDataReceiveSize(1, length2, aVar);
                this.f4365a.f4420b.onFinish(new DefaultFinishEvent(200, "SUCCESS", cVar));
            }
        }
    }
}
