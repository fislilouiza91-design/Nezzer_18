package mm;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;
    public final String b;

    public a(int i, String str) {
        this.b = str;
        this.a = i;
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1796431655")) {
            return (String) iSurgeon.surgeon$dispatch("1796431655", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("VKError (");
        int i = this.a;
        switch (i) {
            case -106:
                sb.append("Other error");
            case -105:
                sb.append("HTTP failed");
                break;
            case -104:
                sb.append("JSON failed");
                break;
            case -103:
                sb.append("Request wasn't prepared");
                break;
            case -102:
                sb.append("Canceled");
                break;
            case -101:
                sb.append("API error");
                break;
            default:
                sb.append(String.format("code: %d; ", Integer.valueOf(i)));
                break;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "576978745")) {
            iSurgeon2.surgeon$dispatch("576978745", new Object[]{this, sb});
        } else {
            String str = this.b;
            if (str != null) {
                sb.append("; ".concat(str));
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
