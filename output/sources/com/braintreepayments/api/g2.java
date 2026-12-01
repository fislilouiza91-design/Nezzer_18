package com.braintreepayments.api;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g2 extends SSLSocketFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SSLSocketFactory f41133a;

    /* JADX WARN: Bottom block not found for handler: all -> 0x003c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public g2(java.io.ByteArrayInputStream r6) throws javax.net.ssl.SSLException {
        /*
            r5 = this;
            r5.<init>()
            java.lang.String r0 = java.security.KeyStore.getDefaultType()     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            java.security.KeyStore r0 = java.security.KeyStore.getInstance(r0)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            r1 = 0
            r0.load(r1, r1)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            java.lang.String r2 = "X.509"
            java.security.cert.CertificateFactory r2 = java.security.cert.CertificateFactory.getInstance(r2)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            java.util.Collection r2 = r2.generateCertificates(r6)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
        L1d:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            if (r3 == 0) goto L40
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            java.security.cert.Certificate r3 = (java.security.cert.Certificate) r3     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            boolean r4 = r3 instanceof java.security.cert.X509Certificate     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            if (r4 == 0) goto L1d
            r4 = r3
            java.security.cert.X509Certificate r4 = (java.security.cert.X509Certificate) r4     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            java.security.Principal r4 = r4.getSubjectDN()     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            java.lang.String r4 = r4.getName()     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            r0.setCertificateEntry(r4, r3)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            goto L1d
        L3c:
            r0 = move-exception
            goto L6c
        L3e:
            r0 = move-exception
            goto L62
        L40:
            java.lang.String r2 = javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm()     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            javax.net.ssl.TrustManagerFactory r2 = javax.net.ssl.TrustManagerFactory.getInstance(r2)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            r2.init(r0)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            java.lang.String r0 = "TLS"
            javax.net.ssl.SSLContext r0 = javax.net.ssl.SSLContext.getInstance(r0)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            javax.net.ssl.TrustManager[] r2 = r2.getTrustManagers()     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            r0.init(r1, r2, r1)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            javax.net.ssl.SSLSocketFactory r0 = r0.getSocketFactory()     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            r5.f41133a = r0     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            r6.close()     // Catch: java.lang.Throwable -> L61
        L61:
            return
        L62:
            javax.net.ssl.SSLException r1 = new javax.net.ssl.SSLException     // Catch: java.lang.Throwable -> L3c
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L3c
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L3c
            throw r1     // Catch: java.lang.Throwable -> L3c
        L6c:
            r6.close()     // Catch: java.lang.Throwable -> L6f
        L6f:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braintreepayments.api.g2.<init>(java.io.ByteArrayInputStream):void");
    }

    public static void a(Socket socket) {
        if (socket instanceof SSLSocket) {
            SSLSocket sSLSocket = (SSLSocket) socket;
            ArrayList arrayList = new ArrayList(Arrays.asList(sSLSocket.getSupportedProtocols()));
            arrayList.retainAll(Collections.singletonList("TLSv1.2"));
            sSLSocket.setEnabledProtocols((String[]) arrayList.toArray(new String[arrayList.size()]));
        }
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket socket, String str, int i12, boolean z12) throws IOException {
        Socket socketCreateSocket = this.f41133a.createSocket(socket, str, i12, z12);
        a(socketCreateSocket);
        return socketCreateSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        return this.f41133a.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        return this.f41133a.getSupportedCipherSuites();
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i12) throws IOException {
        Socket socketCreateSocket = this.f41133a.createSocket(str, i12);
        a(socketCreateSocket);
        return socketCreateSocket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i12, InetAddress inetAddress, int i13) throws IOException {
        Socket socketCreateSocket = this.f41133a.createSocket(str, i12, inetAddress, i13);
        a(socketCreateSocket);
        return socketCreateSocket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i12) throws IOException {
        Socket socketCreateSocket = this.f41133a.createSocket(inetAddress, i12);
        a(socketCreateSocket);
        return socketCreateSocket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i12, InetAddress inetAddress2, int i13) throws IOException {
        Socket socketCreateSocket = this.f41133a.createSocket(inetAddress, i12, inetAddress2, i13);
        a(socketCreateSocket);
        return socketCreateSocket;
    }
}
