package o5;

import android.text.TextUtils;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15035a;

    public i() {
        this.f15035a = CodeInputView.EMPTY_TEXT;
    }

    public static void a(URL url, String str, HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1226648637")) {
            iSurgeon.surgeon$dispatch("-1226648637", new Object[]{url, str, map});
            return;
        }
        if (map != null) {
            try {
                map.put("host", url.getHost());
                map.put("connType", "h2");
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                map.put("degrade", "true");
                map.put("extraMsg", str);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004e A[RETURN] */
    public static String b(String str) {
        String strReplace;
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-59237208")) {
            return (String) iSurgeon.surgeon$dispatch("-59237208", new Object[]{str});
        }
        try {
            Map<String, Object> mapE = m4.a.e();
            if (mapE != null && !mapE.isEmpty()) {
                for (String str3 : mapE.keySet()) {
                    if (str.contains(str3) && (str2 = (String) mapE.get(str3)) != null) {
                        strReplace = str.replace(str3, str2);
                        if (strReplace != null) {
                            return strReplace;
                        }
                    }
                }
                strReplace = null;
                if (strReplace != null) {
                    return strReplace;
                }
            }
        } catch (Throwable unused) {
        }
        return str;
    }

    public final byte[] c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "218433114") ? (byte[]) iSurgeon.surgeon$dispatch("218433114", new Object[]{this, str}) : d(str, null, null, null);
    }

    public final byte[] d(String str, String str2, AHETemplateItem aHETemplateItem, HashMap<String, String> map) {
        byte[] bArr;
        String strB = str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "776050335")) {
            return (byte[]) iSurgeon.surgeon$dispatch("776050335", new Object[]{this, strB, str2, aHETemplateItem, map});
        }
        boolean zIsEmpty = TextUtils.isEmpty(strB);
        String str3 = this.f15035a;
        if (zIsEmpty) {
            b5.b.e(strB + "下载链接为空");
            try {
                com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(str2);
                com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("Downloader", "Downloader_download", 60023);
                StringBuilder sb2 = new StringBuilder("下载链接为空");
                sb2.append(strB);
                if (!TextUtils.isEmpty(str3)) {
                    sb2.append(" extra: ");
                    sb2.append(str3);
                }
                sb2.append(" loader: http");
                aVar.f5163e = sb2.toString();
                hVar.f5155b = aHETemplateItem;
                hVar.f5156c.add(aVar);
                AHEAppMonitor.h(hVar);
                return null;
            } catch (Throwable th2) {
                n4.a.b(th2);
                return null;
            }
        }
        try {
            strB = b(strB);
            try {
                URL url = new URL(strB);
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                InputStream inputStream = httpURLConnection.getInputStream();
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
                bArr = null;
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr2 = new byte[2048];
                    while (true) {
                        int i10 = bufferedInputStream.read(bArr2);
                        String str4 = strB;
                        if (i10 == -1) {
                            httpURLConnection.disconnect();
                            inputStream.close();
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.flush();
                            a(url, str3, map);
                            return byteArray;
                        }
                        try {
                            byteArrayOutputStream.write(bArr2, 0, i10);
                            strB = str4;
                        } catch (IOException e10) {
                            e = e10;
                            strB = str4;
                        }
                        e = e10;
                        strB = str4;
                        try {
                            com.ahe.android.hybridengine.h hVar2 = new com.ahe.android.hybridengine.h(str2);
                            com.ahe.android.hybridengine.h.a aVar2 = new com.ahe.android.hybridengine.h.a("Downloader", "Downloader_download", 60024);
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("url: ");
                            sb3.append(strB);
                            sb3.append(" stack: ");
                            sb3.append(n4.a.a(e));
                            sb3.append(" loader: http");
                            if (!TextUtils.isEmpty(str3)) {
                                sb3.append(" extra: ");
                                sb3.append(str3);
                            }
                            aVar2.f5163e = sb3.toString();
                            hVar2.f5155b = aHETemplateItem;
                            hVar2.f5156c.add(aVar2);
                            AHEAppMonitor.h(hVar2);
                            return bArr;
                        } catch (Throwable th3) {
                            n4.a.b(th3);
                            return bArr;
                        }
                    }
                } catch (IOException e11) {
                    e = e11;
                }
            } catch (IOException e12) {
                e = e12;
                bArr = null;
            }
        } catch (IOException e13) {
            e = e13;
        }
    }

    public i(String str) {
        this.f15035a = str;
    }
}
