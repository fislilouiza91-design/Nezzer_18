package b5;

import android.text.TextUtils;
import com.ahe.android.hybridengine.AHEngine;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2072162864")) {
            iSurgeon.surgeon$dispatch("-2072162864", new Object[]{str});
        } else if (AHEngine.y()) {
            j(str);
        }
    }

    public static void b(String str, String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-506788529")) {
            iSurgeon.surgeon$dispatch("-506788529", new Object[]{str, strArr});
        } else if (AHEngine.y()) {
            j(strArr);
        }
    }

    public static void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "184748143")) {
            iSurgeon.surgeon$dispatch("184748143", new Object[]{str});
        } else if (AHEngine.y()) {
            j(str);
        }
    }

    public static void d(String str, String str2, Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "475731228")) {
            iSurgeon.surgeon$dispatch("475731228", new Object[]{str, str2, th2});
        } else {
            AHEngine.y();
        }
    }

    public static void e(String str, Throwable th2, String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1036273785")) {
            iSurgeon.surgeon$dispatch("1036273785", new Object[]{str, th2, strArr});
        } else {
            j(strArr);
        }
    }

    public static void f(String str, String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1852518480")) {
            iSurgeon.surgeon$dispatch("1852518480", new Object[]{str, strArr});
        } else if (AHEngine.y()) {
            j(strArr);
            TextUtils.isEmpty(str);
        }
    }

    public static void g(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "552203874")) {
            iSurgeon.surgeon$dispatch("552203874", new Object[]{"AHEFullTrace", objArr});
            return;
        }
        if (AHEngine.y()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1166464378")) {
            } else if (objArr.length != 0) {
                if (objArr.length == 1) {
                    JSON.toJSONString(objArr[0]);
                } else {
                    for (Object obj : objArr) {
                        JSON.toJSONString(obj);
                    }
                }
            }
            TextUtils.isEmpty("AHEFullTrace");
        }
    }

    public static void h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "195339884")) {
            iSurgeon.surgeon$dispatch("195339884", new Object[]{str});
        } else if (AHEngine.y()) {
            j(str);
        }
    }

    public static void i(String str, String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1595155372")) {
            iSurgeon.surgeon$dispatch("-1595155372", new Object[]{str, strArr});
        } else if (AHEngine.y()) {
            j(strArr);
        }
    }

    public static void j(String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1060152646")) {
            return;
        }
        if (strArr.length == 0) {
            return;
        }
        if (strArr.length == 1) {
            String str = strArr[0];
            return;
        }
        for (String str2 : strArr) {
        }
    }

    public static void k(String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-998652494")) {
            iSurgeon.surgeon$dispatch("-998652494", new Object[]{strArr});
        } else if (AHEngine.y()) {
            j(strArr);
        }
    }

    public static void l(String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1296050139")) {
            iSurgeon.surgeon$dispatch("1296050139", new Object[]{strArr});
        } else if (AHEngine.y()) {
            j(strArr);
        }
    }

    public static void m(String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-647852557")) {
            iSurgeon.surgeon$dispatch("-647852557", new Object[]{strArr});
        } else if (AHEngine.y()) {
            j(strArr);
        }
    }

    public static void n(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1165125897")) {
            iSurgeon.surgeon$dispatch("-1165125897", new Object[]{objArr});
            return;
        }
        if (AHEngine.y()) {
            String strJoin = TextUtils.join(" ", objArr);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1879658807")) {
                iSurgeon2.surgeon$dispatch("1879658807", new Object[]{"AEHybridX_perform", strJoin});
            } else {
                if (strJoin == null || strJoin.length() == 0 || strJoin.length() <= 3072) {
                    return;
                }
                while (strJoin.length() > 3072) {
                    strJoin = strJoin.replace(strJoin.substring(0, 3072), CodeInputView.EMPTY_TEXT);
                }
            }
        }
    }

    public static void o(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "600362417")) {
            iSurgeon.surgeon$dispatch("600362417", new Object[]{str, str2});
        } else if (AHEngine.y()) {
            TextUtils.isEmpty(str);
        }
    }

    public static void p(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1106718887")) {
            iSurgeon.surgeon$dispatch("1106718887", new Object[]{str});
        } else if (AHEngine.y()) {
            b("AEHybridX", str);
        }
    }

    public static void q(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "975918386")) {
            iSurgeon.surgeon$dispatch("975918386", new Object[]{str});
        } else if (AHEngine.y()) {
            f("AEHybridX", str);
        }
    }

    public static void r(String str, String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1370371682")) {
            iSurgeon.surgeon$dispatch("1370371682", new Object[]{str, strArr});
        } else if (AHEngine.y()) {
            j(strArr);
        }
    }
}
