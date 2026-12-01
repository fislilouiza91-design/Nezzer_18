package mm;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uc.webview.base.cyclone.BSError;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f61996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f61997b;

    public a(int i12, String str) {
        this.f61997b = str;
        this.f61996a = i12;
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1796431655")) {
            return (String) iSurgeon.surgeon$dispatch("1796431655", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("VKError (");
        int i12 = this.f61996a;
        switch (i12) {
            case -106:
                sb2.append("Other error");
            case -105:
                sb2.append("HTTP failed");
                break;
            case -104:
                sb2.append("JSON failed");
                break;
            case BSError.BSDIFF_INPUT_PATH_ATTR_NOT_SAME /* -103 */:
                sb2.append("Request wasn't prepared");
                break;
            case BSError.BSDIFF_INVALID_PARAMS /* -102 */:
                sb2.append("Canceled");
                break;
            case -101:
                sb2.append("API error");
                break;
            default:
                sb2.append(String.format("code: %d; ", Integer.valueOf(i12)));
                break;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "576978745")) {
            iSurgeon2.surgeon$dispatch("576978745", new Object[]{this, sb2});
        } else {
            String str = this.f61997b;
            if (str != null) {
                sb2.append("; ".concat(str));
            }
        }
        sb2.append(")");
        return sb2.toString();
    }
}
