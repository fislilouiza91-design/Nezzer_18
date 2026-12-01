package anet.channel;

import android.content.Intent;
import android.text.TextUtils;
import anet.channel.entity.ConnType;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CopyOnWriteArraySet<i> f3741c = new CopyOnWriteArraySet<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SessionCenter f3742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Set<String> f3743b;

    /* JADX INFO: renamed from: anet.channel.a$a, reason: collision with other inner class name */
    public class RunnableC0035a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Intent f3744a;

        public RunnableC0035a(Intent intent) {
            this.f3744a = intent;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "130223470")) {
                iSurgeon.surgeon$dispatch("130223470", new Object[]{this});
                return;
            }
            Iterator<i> it = a.f3741c.iterator();
            while (it.hasNext()) {
                try {
                    it.next().onConnectionChanged(this.f3744a);
                } catch (Exception e10) {
                    ALog.d("awcn.AccsSessionManager", "notifyListener exception.", null, e10, new Object[0]);
                }
            }
        }
    }

    public final synchronized void a() {
        try {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "566083067")) {
                iSurgeon.surgeon$dispatch("566083067", new Object[]{this});
                return;
            }
            ALog.f("awcn.AccsSessionManager", "checkAndStartSession", null, new Object[0]);
            Collection<o> collectionC = this.f3742a.attributeManager.c();
            Set<String> treeSet = Collections.EMPTY_SET;
            if (!collectionC.isEmpty()) {
                treeSet = new TreeSet<>();
            }
            for (o oVar : collectionC) {
                if (oVar.f3862b) {
                    treeSet.add(u3.q.b(anet.channel.strategy.n.a().g(oVar.f3861a), "://", oVar.f3861a));
                }
            }
            for (String str : this.f3743b) {
                if (!treeSet.contains(str)) {
                    b(str, "accs check not need keepAlive");
                }
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1805064172") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1805064172", new Object[]{this})).booleanValue() : !(g.m() && b.w()) && NetworkStatusHelper.d()) {
                for (String str2 : treeSet) {
                    try {
                        this.f3742a.get(str2, ConnType.TypeLevel.SPDY, 0L);
                        ALog.e("awcn.AccsSessionManager", "checkAndStartSession retry session s=" + str2, null, new Object[0]);
                    } catch (Exception unused) {
                        ALog.e("start session failed", null, "host", str2);
                    }
                }
                this.f3743b = treeSet;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void b(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1354810315")) {
            iSurgeon.surgeon$dispatch("1354810315", new Object[]{this, str, str2});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SessionCenter sessionCenter = this.f3742a;
        ALog.f("awcn.AccsSessionManager", "closeSessions", sessionCenter.seqNum, "host", str);
        v sessionRequest = sessionCenter.getSessionRequest(str);
        Set<String> setG = r3.g.f().g();
        if (u3.a.f16338s.booleanValue() && setG.contains(sessionRequest.q())) {
            sessionRequest.g(str2);
        } else {
            sessionRequest.f(str2, false);
        }
    }

    public final synchronized void c(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "392566353")) {
            iSurgeon.surgeon$dispatch("392566353", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        ALog.f("awcn.AccsSessionManager", "forceCloseSession", this.f3742a.seqNum, "reCreate", Boolean.valueOf(z10));
        Iterator<String> it = this.f3743b.iterator();
        while (it.hasNext()) {
            b(it.next(), "accs forceCloseSession");
        }
        if (z10) {
            a();
        }
    }

    public final void d(Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-259394242")) {
            iSurgeon.surgeon$dispatch("-259394242", new Object[]{this, intent});
        } else {
            t3.b.g(new RunnableC0035a(intent));
        }
    }

    public final void e(i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "893417466")) {
            iSurgeon.surgeon$dispatch("893417466", new Object[]{this, iVar});
        } else if (iVar != null) {
            f3741c.add(iVar);
        }
    }

    public final void f(i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1170814099")) {
            iSurgeon.surgeon$dispatch("1170814099", new Object[]{this, iVar});
        } else {
            f3741c.remove(iVar);
        }
    }
}
