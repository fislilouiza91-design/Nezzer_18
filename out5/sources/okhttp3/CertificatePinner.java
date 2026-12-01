package okhttp3;

import java.security.Principal;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class CertificatePinner {

    @NotNull
    public final Set<b> a;

    @Nullable
    public final ez1.c b;
    public static final a d = new a();

    @JvmField
    @NotNull
    public static final CertificatePinner c = new CertificatePinner(kotlin.collections.y.m0(new ArrayList()), null);

    public static final class a {
        @JvmStatic
        @NotNull
        public static String a(@NotNull X509Certificate certificate) {
            kotlin.jvm.internal.i.f(certificate, "certificate");
            StringBuilder sb = new StringBuilder("sha256/");
            ByteString.Companion companion = ByteString.INSTANCE;
            PublicKey publicKey = certificate.getPublicKey();
            kotlin.jvm.internal.i.e(publicKey, "publicKey");
            byte[] encoded = publicKey.getEncoded();
            kotlin.jvm.internal.i.e(encoded, "publicKey.encoded");
            int length = encoded.length;
            companion.getClass();
            gz1.b.b(encoded.length, 0, length);
            sb.append(new ByteString(kotlin.collections.l.d(0, length, encoded)).sha256().base64());
            return sb.toString();
        }
    }

    public static final class b {
        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            bVar.getClass();
            bVar.getClass();
            bVar.getClass();
            return true;
        }

        public final int hashCode() {
            throw null;
        }

        @NotNull
        public final String toString() {
            throw null;
        }
    }

    public CertificatePinner(@NotNull Set<b> pins, @Nullable ez1.c cVar) {
        kotlin.jvm.internal.i.f(pins, "pins");
        this.a = pins;
        this.b = cVar;
    }

    public final void a(@NotNull final String hostname, @NotNull final List<? extends Certificate> peerCertificates) throws SSLPeerUnverifiedException {
        kotlin.jvm.internal.i.f(hostname, "hostname");
        kotlin.jvm.internal.i.f(peerCertificates, "peerCertificates");
        b(hostname, new kv1.a<List<? extends X509Certificate>>() { // from class: okhttp3.CertificatePinner$check$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kv1.a
            @NotNull
            public final List<? extends X509Certificate> invoke() throws SSLPeerUnverifiedException {
                ez1.c cVar = this.this$0.b;
                List<Certificate> listA = cVar != null ? cVar.a(hostname, peerCertificates) : peerCertificates;
                ArrayList arrayList = new ArrayList(kotlin.collections.s.m(listA));
                for (Certificate certificate : listA) {
                    if (certificate == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                    }
                    arrayList.add((X509Certificate) certificate);
                }
                return arrayList;
            }
        });
    }

    public final void b(@NotNull String hostname, @NotNull kv1.a<? extends List<? extends X509Certificate>> aVar) throws SSLPeerUnverifiedException {
        kotlin.jvm.internal.i.f(hostname, "hostname");
        EmptyList<b> emptyList = EmptyList.INSTANCE;
        Iterator<T> it = this.a.iterator();
        if (it.hasNext()) {
            ((b) it.next()).getClass();
            kotlin.text.t.t(null, "**.", false);
            throw null;
        }
        if (emptyList.isEmpty()) {
            return;
        }
        List<? extends X509Certificate> listInvoke = aVar.invoke();
        for (X509Certificate x509Certificate : listInvoke) {
            Iterator it2 = emptyList.iterator();
            if (it2.hasNext()) {
                ((b) it2.next()).getClass();
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : listInvoke) {
            sb.append("\n    ");
            d.getClass();
            sb.append(a.a(x509Certificate2));
            sb.append(": ");
            Principal subjectDN = x509Certificate2.getSubjectDN();
            kotlin.jvm.internal.i.e(subjectDN, "element.subjectDN");
            sb.append(subjectDN.getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(hostname);
        sb.append(":");
        for (b bVar : emptyList) {
            sb.append("\n    ");
            sb.append(bVar);
        }
        String string = sb.toString();
        kotlin.jvm.internal.i.e(string, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(string);
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof CertificatePinner)) {
            return false;
        }
        CertificatePinner certificatePinner = (CertificatePinner) obj;
        return kotlin.jvm.internal.i.a(certificatePinner.a, this.a) && kotlin.jvm.internal.i.a(certificatePinner.b, this.b);
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() + 1517) * 41;
        ez1.c cVar = this.b;
        return iHashCode + (cVar != null ? cVar.hashCode() : 0);
    }
}
