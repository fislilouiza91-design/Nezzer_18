package te;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.Constants;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.ConnectException;
import java.net.MalformedURLException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f69123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f69124b;

    public c(int i12, String str) {
        this.f69123a = i12;
        this.f69124b = str;
    }

    public static String a(Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-984393115")) {
            return (String) iSurgeon.surgeon$dispatch("-984393115", new Object[]{th2});
        }
        if (th2 == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder("");
        sb2.append(th2.toString());
        String property = System.getProperty("line.separator");
        sb2.append(property);
        for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
            sb2.append(stackTraceElement);
            sb2.append(property);
        }
        return sb2.toString();
    }

    public static c b(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "166606212")) {
            return (c) iSurgeon.surgeon$dispatch("166606212", new Object[]{Integer.valueOf(i12)});
        }
        if (i12 == 400) {
            return new c(4003, i12 + "");
        }
        if (i12 == 403) {
            return new c(4002, i12 + "");
        }
        if (i12 == 404) {
            return new c(4001, i12 + "");
        }
        if (i12 == 503) {
            return new c(4004, i12 + "");
        }
        if (i12 == 502) {
            return new c(4005, i12 + "");
        }
        if (i12 == 302) {
            return new c(4005, i12 + "");
        }
        return new c(4010, i12 + "");
    }

    public static c c(Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "296221174")) {
            return (c) iSurgeon.surgeon$dispatch("296221174", new Object[]{th2});
        }
        if (th2 == null) {
            return new c(1, "unKnow");
        }
        if (th2 instanceof SocketException) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-287220086")) {
                return (c) iSurgeon2.surgeon$dispatch("-287220086", new Object[]{th2});
            }
            if (th2 instanceof ConnectException) {
                return new c(1004, th2.getMessage());
            }
            if (th2.getMessage().contains("ECONNRESET")) {
                return new c(1001, th2.getMessage());
            }
            if (th2.getMessage().contains("readAsciiLine")) {
                return new c(1002, th2.getMessage());
            }
            return th2.getMessage().contains("readUtf8LineStrict") ? new c(1003, th2.getMessage()) : new c(1010, th2.getMessage());
        }
        if (th2 instanceof UnknownHostException) {
            return new c(2001, th2.getMessage());
        }
        if (th2 instanceof SocketTimeoutException) {
            return new c(3001, th2.getMessage());
        }
        if (!(th2 instanceof IOException)) {
            return new c(1, th2.getMessage());
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1691132073")) {
            return (c) iSurgeon3.surgeon$dispatch("-1691132073", new Object[]{th2});
        }
        if (th2 instanceof FileNotFoundException) {
            return new c(6001, "open failed ENOENT (No such file or directory)");
        }
        return th2 instanceof MalformedURLException ? new c(6002, th2.getMessage()) : new c(6010, th2.getMessage());
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-672188288")) {
            return (String) iSurgeon.surgeon$dispatch("-672188288", new Object[]{this});
        }
        return this.f69123a + Constants.Symbol.COLON + this.f69124b;
    }
}
