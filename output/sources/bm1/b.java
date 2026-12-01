package bm1;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Build;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import org.apache.http.conn.ssl.BrowserCompatHostnameVerifier;
import org.apache.http.conn.ssl.StrictHostnameVerifier;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Deprecated
public final class b extends SSLSocketFactory {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public static final StrictHostnameVerifier f5978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile b f5979e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SSLContext f5980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f5981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f5982c;

    static {
        new BrowserCompatHostnameVerifier();
        f5978d = new StrictHostnameVerifier();
        f5979e = null;
    }

    public b(Context context) throws NoSuchAlgorithmException, IOException, KeyManagementException, CertificateException, KeyStoreException {
        this.f5980a = null;
        if (context == null) {
            return;
        }
        this.f5981b = context.getApplicationContext();
        this.f5980a = Build.VERSION.SDK_INT >= 29 ? SSLContext.getInstance("TLSv1.3") : SSLContext.getInstance("TLSv1.2");
        System.currentTimeMillis();
        if (android.taobao.windvane.connect.b.f792x == null) {
            android.taobao.windvane.connect.b.f792x = context.getApplicationContext();
        }
        if (d.f5985a == null) {
            synchronized (d.class) {
                try {
                    if (d.f5985a == null) {
                        InputStream inputStreamI = dm1.a.i(context);
                        d.f5985a = new e(inputStreamI == null ? context.getAssets().open("hmsrootcas.bks") : inputStreamI);
                        new dm1.b().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        System.currentTimeMillis();
        this.f5980a.init(null, new X509TrustManager[]{d.f5985a}, null);
    }

    public static b a(Context context) throws IllegalAccessException, NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, KeyManagementException, IllegalArgumentException {
        System.currentTimeMillis();
        if (context != null && android.taobao.windvane.connect.b.f792x == null) {
            android.taobao.windvane.connect.b.f792x = context.getApplicationContext();
        }
        if (f5979e == null) {
            synchronized (b.class) {
                try {
                    if (f5979e == null) {
                        f5979e = new b(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (f5979e.f5981b == null && context != null) {
            b bVar = f5979e;
            bVar.getClass();
            bVar.f5981b = context.getApplicationContext();
        }
        System.currentTimeMillis();
        return f5979e;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i12) throws IOException {
        Socket socketCreateSocket = this.f5980a.getSocketFactory().createSocket(str, i12);
        if (socketCreateSocket instanceof SSLSocket) {
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            a.a(sSLSocket);
            if (sSLSocket != null) {
                String[] strArr = a.f5976a;
                String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
                ArrayList arrayList = new ArrayList();
                List listAsList = Arrays.asList(strArr);
                for (String str2 : enabledCipherSuites) {
                    if (listAsList.contains(str2.toUpperCase(Locale.ENGLISH))) {
                        arrayList.add(str2);
                    }
                }
                if (arrayList.isEmpty()) {
                    String[] strArr2 = a.f5977b;
                    String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
                    ArrayList arrayList2 = new ArrayList();
                    for (String str3 : enabledCipherSuites2) {
                        String upperCase = str3.toUpperCase(Locale.ENGLISH);
                        int i13 = 0;
                        while (true) {
                            if (i13 >= 16) {
                                arrayList2.add(str3);
                                break;
                            }
                            if (upperCase.contains(strArr2[i13].toUpperCase(Locale.ENGLISH))) {
                                break;
                            }
                            i13++;
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        sSLSocket.setEnabledCipherSuites((String[]) arrayList2.toArray(new String[arrayList2.size()]));
                    }
                } else {
                    sSLSocket.setEnabledCipherSuites((String[]) arrayList.toArray(new String[arrayList.size()]));
                }
            }
            this.f5982c = (String[]) ((SSLSocket) socketCreateSocket).getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        return new String[0];
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        String[] strArr = this.f5982c;
        return strArr != null ? strArr : new String[0];
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i12) throws IOException {
        return createSocket(inetAddress.getHostAddress(), i12);
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i12, InetAddress inetAddress, int i13) throws IOException {
        return createSocket(str, i12);
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i12, InetAddress inetAddress2, int i13) throws IOException {
        return createSocket(inetAddress.getHostAddress(), i12);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket socket, String str, int i12, boolean z12) throws IOException {
        Socket socketCreateSocket = this.f5980a.getSocketFactory().createSocket(socket, str, i12, z12);
        if (socketCreateSocket instanceof SSLSocket) {
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            a.a(sSLSocket);
            if (sSLSocket != null) {
                String[] strArr = a.f5976a;
                String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
                ArrayList arrayList = new ArrayList();
                List listAsList = Arrays.asList(strArr);
                for (String str2 : enabledCipherSuites) {
                    if (listAsList.contains(str2.toUpperCase(Locale.ENGLISH))) {
                        arrayList.add(str2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    sSLSocket.setEnabledCipherSuites((String[]) arrayList.toArray(new String[arrayList.size()]));
                } else {
                    String[] strArr2 = a.f5977b;
                    String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
                    ArrayList arrayList2 = new ArrayList();
                    for (String str3 : enabledCipherSuites2) {
                        String upperCase = str3.toUpperCase(Locale.ENGLISH);
                        int i13 = 0;
                        while (true) {
                            if (i13 < 16) {
                                if (upperCase.contains(strArr2[i13].toUpperCase(Locale.ENGLISH))) {
                                    break;
                                }
                                i13++;
                            } else {
                                arrayList2.add(str3);
                                break;
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        sSLSocket.setEnabledCipherSuites((String[]) arrayList2.toArray(new String[arrayList2.size()]));
                    }
                }
            }
            this.f5982c = (String[]) ((SSLSocket) socketCreateSocket).getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }
}
