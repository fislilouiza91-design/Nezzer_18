package y0;

import aq0.a0;
import c1.n;
import com.aliexpress.framework.pojo.b;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.InetAddress;
import java.net.Socket;
import java.util.Objects;
import javax.net.ssl.HandshakeCompletedEvent;
import javax.net.ssl.HandshakeCompletedListener;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends SSLSocketFactory {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17054c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SSLSocketFactory f17052a = (SSLSocketFactory) SSLSocketFactory.getDefault();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17055d = "taobao_hybrid_8.5.0";

    /* JADX INFO: renamed from: y0.a$a, reason: collision with other inner class name */
    public class C0230a implements HandshakeCompletedListener {
        @Override // javax.net.ssl.HandshakeCompletedListener
        public final void handshakeCompleted(HandshakeCompletedEvent handshakeCompletedEvent) {
            n.a();
            handshakeCompletedEvent.getCipherSuite();
            n.a();
            Objects.toString(handshakeCompletedEvent.getSession());
            n.a();
            handshakeCompletedEvent.getSession().getPeerHost();
            n.a();
        }
    }

    public a(String str, int i10) {
        this.f17053b = str;
        this.f17054c = i10;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i10) throws IOException {
        return createSocket((Socket) null, str, i10, true);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        return this.f17052a.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        return this.f17052a.getSupportedCipherSuites();
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i10, InetAddress inetAddress, int i11) throws IOException {
        return createSocket((Socket) null, str, i10, true);
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i10) throws IOException {
        return createSocket((Socket) null, inetAddress.getHostName(), i10, true);
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i10, InetAddress inetAddress2, int i11) throws IOException {
        return createSocket((Socket) null, inetAddress.getHostName(), i10, true);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket socket, String str, int i10, boolean z10) throws IOException {
        byte[] bytes;
        int i11;
        String str2;
        String str3 = this.f17053b;
        int i12 = this.f17054c;
        Socket socket2 = new Socket(str3, i12);
        OutputStream outputStream = socket2.getOutputStream();
        String strA = android.taobao.windvane.jsbridge.a.a(b.d(i10, "CONNECT ", str, ":", " HTTP/1.1\nUser-Agent: "), this.f17055d, "\nHost:", str, "\r\n\r\n");
        try {
            bytes = strA.getBytes("ASCII7");
        } catch (UnsupportedEncodingException unused) {
            bytes = strA.getBytes();
        }
        outputStream.write(bytes);
        outputStream.flush();
        byte[] bArr = new byte[200];
        InputStream inputStream = socket2.getInputStream();
        int i13 = 0;
        int i14 = 0;
        boolean z11 = false;
        while (i13 < 2) {
            int i15 = inputStream.read();
            if (i15 < 0) {
                throw new IOException("Unexpected EOF from proxy");
            }
            if (i15 == 10) {
                i13++;
                z11 = true;
            } else if (i15 != 13) {
                if (!z11 && i14 < 200) {
                    bArr[i14] = (byte) i15;
                    i14++;
                }
                i13 = 0;
            }
        }
        try {
            i11 = 0;
            try {
                str2 = new String(bArr, 0, i14, "ASCII7");
            } catch (UnsupportedEncodingException unused2) {
                str2 = new String(bArr, i11, i14);
            }
        } catch (UnsupportedEncodingException unused3) {
            i11 = 0;
        }
        if (str2.toLowerCase().indexOf("200 connection established") != -1) {
            SSLSocket sSLSocket = (SSLSocket) this.f17052a.createSocket(socket2, str, i10, z10);
            sSLSocket.addHandshakeCompletedListener(new C0230a());
            sSLSocket.startHandshake();
            return sSLSocket;
        }
        throw new IOException(a0.b(b.d(i12, "Unable to tunnel through ", str3, ":", ".  Proxy returns \""), str2, "\""));
    }
}
