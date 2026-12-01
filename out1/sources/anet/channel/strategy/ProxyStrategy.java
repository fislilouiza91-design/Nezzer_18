package anet.channel.strategy;

import androidx.credentials.d1;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ProxyStrategy implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = -9024837279783197261L;
    public volatile String ip;
    public volatile int port;
    public volatile String protocol;

    private ProxyStrategy(String str, int i10, String str2) {
        this.ip = str;
        this.port = i10;
        this.protocol = str2;
    }

    public static ProxyStrategy create(String str, int i10, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-547388373") ? (ProxyStrategy) iSurgeon.surgeon$dispatch("-547388373", new Object[]{str, Integer.valueOf(i10), str2}) : new ProxyStrategy(str, i10, str2);
    }

    public boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-609701950")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-609701950", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof ProxyStrategy)) {
            ProxyStrategy proxyStrategy = (ProxyStrategy) obj;
            if (this.port == proxyStrategy.port && this.ip.equals(proxyStrategy.ip) && this.protocol.equals(proxyStrategy.protocol)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-524261511") ? ((Integer) iSurgeon.surgeon$dispatch("-524261511", new Object[]{this})).intValue() : this.protocol.hashCode() + ((d1.a(527, 31, this.ip) + this.port) * 31);
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-609215061")) {
            return (String) iSurgeon.surgeon$dispatch("-609215061", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("{");
        sb2.append(this.ip);
        sb2.append(' ');
        sb2.append(this.port);
        sb2.append(' ');
        return a0.b(sb2, this.protocol, "}");
    }
}
