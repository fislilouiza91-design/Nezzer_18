package com.taobao.accs.net;

import anet.channel.entity.ConnType;
import anet.channel.strategy.d;
import anet.channel.strategy.n;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import r3.e;
import r3.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class HttpDnsProvider {
    private static final String TAG = "HttpDnsProvider";
    private int mCurrStrategyPos = 0;
    private List<d> mStrategys = new ArrayList();

    public HttpDnsProvider(String str) {
        g.f().b(new g.a() { // from class: com.taobao.accs.net.HttpDnsProvider.1
            public void onEvent(e eVar) {
                ThreadPoolExecutorFactory.schedule(new Runnable() { // from class: com.taobao.accs.net.HttpDnsProvider.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        n.a().q();
                    }
                }, 2000L, TimeUnit.MILLISECONDS);
            }
        });
        getAvailableStrategy(str);
    }

    public void forceUpdateStrategy(String str) {
        n.a().f(str);
    }

    public List<d> getAvailableStrategy(String str) {
        List<d> listH;
        if ((this.mCurrStrategyPos == 0 || this.mStrategys.isEmpty()) && (listH = n.a().h(str)) != null && !listH.isEmpty()) {
            this.mStrategys.clear();
            for (d dVar : listH) {
                ConnType connTypeE = ConnType.e(dVar.getProtocol());
                if ((connTypeE.c() ? ConnType.TypeLevel.HTTP : ConnType.TypeLevel.SPDY) == ConnType.TypeLevel.SPDY && connTypeE.d()) {
                    this.mStrategys.add(dVar);
                }
            }
        }
        return this.mStrategys;
    }

    public d getStrategy() {
        return getStrategy(this.mStrategys);
    }

    public int getStrategyPos() {
        return this.mCurrStrategyPos;
    }

    public void updateStrategyPos() {
        this.mCurrStrategyPos++;
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.d(TAG, "updateStrategyPos StrategyPos:" + this.mCurrStrategyPos, new Object[0]);
        }
    }

    public d getStrategy(List<d> list) {
        if (list == null || list.isEmpty()) {
            ALog.d(TAG, "strategys null or 0", new Object[0]);
            return null;
        }
        int i = this.mCurrStrategyPos;
        if (i < 0 || i >= list.size()) {
            this.mCurrStrategyPos = 0;
        }
        return list.get(this.mCurrStrategyPos);
    }
}
