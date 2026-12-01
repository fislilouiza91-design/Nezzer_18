package anet.channel.strategy;

import android.taobao.windvane.extra.uc.v;
import android.text.TextUtils;
import androidx.credentials.d1;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserDeviceLevel;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class IPConnStrategy implements d, Serializable, Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int SOURCE_AMDC = 0;
    public static final int SOURCE_CUSTOMIZED = 2;
    public static final int SOURCE_LOCAL_DNS = 1;
    public static final int SOURCE_PRESET_IP = 3;
    public static final int TYPE_IP_TO_HOST = -1;
    public static final int TYPE_NORMAL = 1;
    public static final int TYPE_STATIC_BANDWITDH = 0;
    private static final long serialVersionUID = -2492035520806142510L;
    public Map<String, String> addonHeaders;
    public String cdnType;
    public volatile int cto;
    public volatile int heartbeat;
    public String ip;
    public String ipSortType;
    transient boolean isToRemove;
    public int port;
    public ConnProtocol protocol;
    public volatile int retry;
    public volatile int rto;
    public volatile String unit;
    public volatile int status = -1;
    volatile int ipType = 1;
    volatile int ipSource = 1;
    public volatile List<ProxyStrategy> proxyStrategies = Collections.EMPTY_LIST;
    public volatile int supportMultiPath = 0;

    private IPConnStrategy(String str, int i10, ConnProtocol connProtocol, int i11, int i12, int i13, int i14, String str2) {
        this.unit = null;
        this.ip = str;
        this.port = i10;
        this.protocol = connProtocol;
        this.cto = i11;
        this.rto = i12;
        this.retry = i13;
        this.heartbeat = i14;
        this.unit = str2;
    }

    public static IPConnStrategy create(String str, q.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1812694026")) {
            return (IPConnStrategy) iSurgeon.surgeon$dispatch("-1812694026", new Object[]{str, aVar});
        }
        ConnProtocol connProtocolValueOf = ConnProtocol.valueOf(aVar);
        if (connProtocolValueOf == null) {
            return null;
        }
        return create(str, aVar.f4081a, connProtocolValueOf, aVar.f4083c, aVar.f4084d, aVar.f4085e, aVar.f4086f, aVar.f4092l);
    }

    public void changeProtocol(ConnProtocol connProtocol) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "136445062")) {
            iSurgeon.surgeon$dispatch("136445062", new Object[]{this, connProtocol});
        } else {
            this.protocol = connProtocol;
        }
    }

    public boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1153501889")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1153501889", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof IPConnStrategy)) {
            IPConnStrategy iPConnStrategy = (IPConnStrategy) obj;
            boolean z10 = this.port == iPConnStrategy.port && this.ip.equals(iPConnStrategy.ip) && this.protocol.equals(iPConnStrategy.protocol);
            if (this.proxyStrategies == null || this.proxyStrategies.isEmpty() ? !(!z10 || (iPConnStrategy.proxyStrategies != null && !iPConnStrategy.proxyStrategies.isEmpty())) : !(!z10 || !this.proxyStrategies.equals(iPConnStrategy.proxyStrategies))) {
                if (this.supportMultiPath == iPConnStrategy.supportMultiPath) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // anet.channel.strategy.d
    public Map<String, String> getAddonHeaders() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "702411427") ? (Map) iSurgeon.surgeon$dispatch("702411427", new Object[]{this}) : this.addonHeaders;
    }

    @Override // anet.channel.strategy.d
    public String getCdnType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-894842063") ? (String) iSurgeon.surgeon$dispatch("-894842063", new Object[]{this}) : this.cdnType;
    }

    @Override // anet.channel.strategy.d
    public int getConnectionTimeout() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "422286054") ? ((Integer) iSurgeon.surgeon$dispatch("422286054", new Object[]{this})).intValue() : this.cto;
    }

    @Override // anet.channel.strategy.d
    public int getHeartbeat() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1045907219") ? ((Integer) iSurgeon.surgeon$dispatch("-1045907219", new Object[]{this})).intValue() : this.heartbeat;
    }

    @Override // anet.channel.strategy.d
    public String getIp() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-417482701") ? (String) iSurgeon.surgeon$dispatch("-417482701", new Object[]{this}) : this.ip;
    }

    @Override // anet.channel.strategy.d
    public String getIpSortType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1874251189") ? (String) iSurgeon.surgeon$dispatch("-1874251189", new Object[]{this}) : this.ipSortType;
    }

    @Override // anet.channel.strategy.d
    public int getIpSource() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1217324005") ? ((Integer) iSurgeon.surgeon$dispatch("1217324005", new Object[]{this})).intValue() : this.ipSource;
    }

    public String getIpSourceStr() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1276916391")) {
            return (String) iSurgeon.surgeon$dispatch("-1276916391", new Object[]{this});
        }
        if (this.ipSource == 0) {
            return "AMDC";
        }
        if (this.ipSource == 1) {
            return "localDns";
        }
        if (this.ipSource == 2) {
            return "customized";
        }
        return this.ipSource == 3 ? "preset" : AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN;
    }

    @Override // anet.channel.strategy.d
    public int getIpType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "825864806") ? ((Integer) iSurgeon.surgeon$dispatch("825864806", new Object[]{this})).intValue() : this.ipType;
    }

    @Override // anet.channel.strategy.d
    public int getPort() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1680403110") ? ((Integer) iSurgeon.surgeon$dispatch("1680403110", new Object[]{this})).intValue() : this.port;
    }

    @Override // anet.channel.strategy.d
    public ConnProtocol getProtocol() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1251898488") ? (ConnProtocol) iSurgeon.surgeon$dispatch("-1251898488", new Object[]{this}) : this.protocol;
    }

    @Override // anet.channel.strategy.d
    public List<ProxyStrategy> getProxyStrategies() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-242116752") ? (List) iSurgeon.surgeon$dispatch("-242116752", new Object[]{this}) : this.proxyStrategies;
    }

    @Override // anet.channel.strategy.d
    public int getReadTimeout() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1001389150") ? ((Integer) iSurgeon.surgeon$dispatch("1001389150", new Object[]{this})).intValue() : this.rto;
    }

    @Override // anet.channel.strategy.d
    public int getRetryTimes() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-269654711") ? ((Integer) iSurgeon.surgeon$dispatch("-269654711", new Object[]{this})).intValue() : this.retry;
    }

    @Override // anet.channel.strategy.d
    public int getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1121998293") ? ((Integer) iSurgeon.surgeon$dispatch("1121998293", new Object[]{this})).intValue() : this.status;
    }

    public int getUniqueId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-793088261") ? ((Integer) iSurgeon.surgeon$dispatch("-793088261", new Object[]{this})).intValue() : hashCode();
    }

    @Override // anet.channel.strategy.d
    public String getUnit() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1810237392") ? (String) iSurgeon.surgeon$dispatch("1810237392", new Object[]{this}) : this.unit;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-267083656")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-267083656", new Object[]{this})).intValue();
        }
        int iHashCode = this.protocol.hashCode() + ((d1.a(527, 31, this.ip) + this.port) * 31);
        if (this.proxyStrategies != null && !this.proxyStrategies.isEmpty()) {
            iHashCode = (iHashCode * 31) + this.proxyStrategies.hashCode();
        }
        return (iHashCode * 31) + this.supportMultiPath;
    }

    @Override // anet.channel.strategy.d
    public boolean isSupportMultiPath() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "717872875")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("717872875", new Object[]{this})).booleanValue();
        }
        return this.supportMultiPath == 1;
    }

    public void setIpSortType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-82128141")) {
            iSurgeon.surgeon$dispatch("-82128141", new Object[]{this, str});
            return;
        }
        if (TextUtils.isEmpty(this.ipSortType)) {
            this.ipSortType = str;
            return;
        }
        if (!this.ipSortType.contains(str)) {
            StringBuilder sbB = v.b(str, "|");
            sbB.append(this.ipSortType);
            this.ipSortType = sbB.toString();
        } else {
            if (this.ipSortType.startsWith(str)) {
                return;
            }
            StringBuilder sbB2 = v.b(str, "|");
            sbB2.append(this.ipSortType.replace("|" + str, CodeInputView.EMPTY_TEXT));
            this.ipSortType = sbB2.toString();
        }
    }

    public void setIpSource(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-6879139")) {
            iSurgeon.surgeon$dispatch("-6879139", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.ipSource = i10;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1784470900")) {
            return (String) iSurgeon.surgeon$dispatch("-1784470900", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append('{');
        sb2.append(this.ip);
        if (this.ipType == 0) {
            sb2.append("(*)");
        }
        sb2.append(' ');
        sb2.append(this.port);
        sb2.append(' ');
        sb2.append(this.protocol);
        if (isSupportMultiPath()) {
            sb2.append(" mp");
        }
        if (this.proxyStrategies != null && !this.proxyStrategies.isEmpty()) {
            sb2.append(" proxy");
            sb2.append(this.proxyStrategies);
        }
        sb2.append('}');
        return sb2.toString();
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public IPConnStrategy m96clone() throws CloneNotSupportedException {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-840865131") ? (IPConnStrategy) iSurgeon.surgeon$dispatch("-840865131", new Object[]{this}) : (IPConnStrategy) super.clone();
    }

    public static IPConnStrategy create(String str, q.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "756293024")) {
            return (IPConnStrategy) iSurgeon.surgeon$dispatch("756293024", new Object[]{str, cVar});
        }
        ConnProtocol connProtocolValueOf = ConnProtocol.valueOf(cVar);
        if (connProtocolValueOf == null) {
            return null;
        }
        return create(str, cVar.f4096a, connProtocolValueOf, cVar.f4098c, cVar.f4099d, cVar.f4100e, cVar.f4101f);
    }

    public static IPConnStrategy create(String str, int i10, ConnProtocol connProtocol, int i11, int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2054549889")) {
            return (IPConnStrategy) iSurgeon.surgeon$dispatch("-2054549889", new Object[]{str, Integer.valueOf(i10), connProtocol, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
        }
        if (TextUtils.isEmpty(str) || connProtocol == null || i10 <= 0) {
            return null;
        }
        return create(str, i10, connProtocol, i11, i12, i13, i14, null);
    }

    public static IPConnStrategy create(String str, int i10, ConnProtocol connProtocol, int i11, int i12, int i13, int i14, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1309743691")) {
            return (IPConnStrategy) iSurgeon.surgeon$dispatch("-1309743691", new Object[]{str, Integer.valueOf(i10), connProtocol, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), str2});
        }
        if (TextUtils.isEmpty(str) || connProtocol == null || i10 <= 0) {
            return null;
        }
        return new IPConnStrategy(str, i10, connProtocol, i11, i12, i13, i14, str2);
    }
}
