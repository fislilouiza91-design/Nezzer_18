package okhttp3.internal.platform;

import android.util.Log;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.s;
import okhttp3.Protocol;
import okhttp3.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class i {
    public static volatile i a;
    public static final Logger b;
    public static final a c = new a();

    public static final class a {
        @NotNull
        public static ArrayList a(@NotNull List protocols) {
            kotlin.jvm.internal.i.f(protocols, "protocols");
            ArrayList arrayList = new ArrayList();
            for (Object obj : protocols) {
                if (((Protocol) obj) != Protocol.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(s.m(arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Protocol) it.next()).getProtocol());
            }
            return arrayList2;
        }

        @NotNull
        public static byte[] b(@NotNull List protocols) {
            kotlin.jvm.internal.i.f(protocols, "protocols");
            gz1.g gVar = new gz1.g();
            for (String str : a(protocols)) {
                gVar.q0(str.length());
                gVar.w0(str);
            }
            return gVar.F(gVar.b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0092 A[PHI: r3
      0x0092: PHI (r3v4 okhttp3.internal.platform.i) = (r3v2 okhttp3.internal.platform.i), (r3v5 okhttp3.internal.platform.i) binds: [B:67:0x0196, B:26:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00be A[PHI: r2
      0x00be: PHI (r2v32 okhttp3.internal.platform.i) = 
      (r2v19 okhttp3.internal.platform.i)
      (r2v25 okhttp3.internal.platform.i)
      (r2v30 okhttp3.internal.platform.i)
      (r2v36 okhttp3.internal.platform.i)
     binds: [B:56:0x0121, B:50:0x010e, B:42:0x00e6, B:34:0x00bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00df  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:48:0x0107  */
    /* JADX WARN: Code duplicated, block: B:49:0x010d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0111  */
    /* JADX WARN: Code duplicated, block: B:54:0x011a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0120  */
    /* JADX WARN: Code duplicated, block: B:58:0x0124  */
    /* JADX WARN: Code duplicated, block: B:63:0x013c  */
    /* JADX WARN: Code duplicated, block: B:69:0x019a  */
    static {
        Provider provider;
        Provider provider2;
        i gVar;
        String jvmVersion;
        i iVar;
        i jdk8WithJettyBootPlatform = null;
        if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
            for (Map.Entry<String, String> entry : cz1.d.b.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                Logger logger = Logger.getLogger(key);
                if (cz1.d.a.add(logger)) {
                    kotlin.jvm.internal.i.e(logger, "logger");
                    logger.setUseParentHandlers(false);
                    logger.setLevel(Log.isLoggable(value, 3) ? Level.FINE : Log.isLoggable(value, 4) ? Level.INFO : Level.WARNING);
                    logger.addHandler(cz1.e.a);
                }
            }
            okhttp3.internal.platform.a.f.getClass();
            iVar = okhttp3.internal.platform.a.e ? new okhttp3.internal.platform.a() : null;
            if (iVar == null) {
                b.g.getClass();
                jdk8WithJettyBootPlatform = b.f ? new b() : null;
                kotlin.jvm.internal.i.c(jdk8WithJettyBootPlatform);
                iVar = jdk8WithJettyBootPlatform;
            }
        } else {
            Provider provider3 = Security.getProviders()[0];
            kotlin.jvm.internal.i.e(provider3, "Security.getProviders()[0]");
            if ("Conscrypt".equals(provider3.getName())) {
                d.f.getClass();
                gVar = d.e ? new d() : null;
                if (gVar != null) {
                    iVar = gVar;
                } else {
                    provider = Security.getProviders()[0];
                    kotlin.jvm.internal.i.e(provider, "Security.getProviders()[0]");
                    if ("BC".equals(provider.getName())) {
                        c.f.getClass();
                        if (c.e) {
                            gVar = new c();
                        } else {
                            gVar = null;
                        }
                        if (gVar != null) {
                            iVar = gVar;
                        } else {
                            provider2 = Security.getProviders()[0];
                            kotlin.jvm.internal.i.e(provider2, "Security.getProviders()[0]");
                            if ("OpenJSSE".equals(provider2.getName())) {
                                h.f.getClass();
                                if (h.e) {
                                    gVar = new h();
                                } else {
                                    gVar = null;
                                }
                                if (gVar != null) {
                                    iVar = gVar;
                                } else {
                                    g.e.getClass();
                                    if (g.d) {
                                        gVar = new g();
                                    } else {
                                        gVar = null;
                                    }
                                    if (gVar != null) {
                                        iVar = gVar;
                                    } else {
                                        jvmVersion = System.getProperty("java.specification.version", "unknown");
                                        try {
                                            kotlin.jvm.internal.i.e(jvmVersion, "jvmVersion");
                                            if (Integer.parseInt(jvmVersion) < 9) {
                                                try {
                                                    Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                                    Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                                    Class<?> clientProviderClass = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                                    Class<?> serverProviderClass = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                                    Method putMethod = cls.getMethod("put", SSLSocket.class, cls2);
                                                    Method getMethod = cls.getMethod(MtopConnection.REQ_MODE_GET, SSLSocket.class);
                                                    Method removeMethod = cls.getMethod("remove", SSLSocket.class);
                                                    kotlin.jvm.internal.i.e(putMethod, "putMethod");
                                                    kotlin.jvm.internal.i.e(getMethod, "getMethod");
                                                    kotlin.jvm.internal.i.e(removeMethod, "removeMethod");
                                                    kotlin.jvm.internal.i.e(clientProviderClass, "clientProviderClass");
                                                    kotlin.jvm.internal.i.e(serverProviderClass, "serverProviderClass");
                                                    jdk8WithJettyBootPlatform = new Jdk8WithJettyBootPlatform(putMethod, getMethod, removeMethod, clientProviderClass, serverProviderClass);
                                                } catch (ClassNotFoundException | NoSuchMethodException unused) {
                                                }
                                            }
                                        } catch (NumberFormatException unused2) {
                                        }
                                        if (jdk8WithJettyBootPlatform != null) {
                                            iVar = jdk8WithJettyBootPlatform;
                                        } else {
                                            iVar = new i();
                                        }
                                    }
                                }
                            } else {
                                g.e.getClass();
                                if (g.d) {
                                    gVar = new g();
                                } else {
                                    gVar = null;
                                }
                                if (gVar != null) {
                                    iVar = gVar;
                                } else {
                                    jvmVersion = System.getProperty("java.specification.version", "unknown");
                                    kotlin.jvm.internal.i.e(jvmVersion, "jvmVersion");
                                    if (Integer.parseInt(jvmVersion) < 9) {
                                        Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                        Class<?> cls4 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                        Class<?> clientProviderClass2 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                        Class<?> serverProviderClass2 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                        Method putMethod2 = cls3.getMethod("put", SSLSocket.class, cls4);
                                        Method getMethod2 = cls3.getMethod(MtopConnection.REQ_MODE_GET, SSLSocket.class);
                                        Method removeMethod2 = cls3.getMethod("remove", SSLSocket.class);
                                        kotlin.jvm.internal.i.e(putMethod2, "putMethod");
                                        kotlin.jvm.internal.i.e(getMethod2, "getMethod");
                                        kotlin.jvm.internal.i.e(removeMethod2, "removeMethod");
                                        kotlin.jvm.internal.i.e(clientProviderClass2, "clientProviderClass");
                                        kotlin.jvm.internal.i.e(serverProviderClass2, "serverProviderClass");
                                        jdk8WithJettyBootPlatform = new Jdk8WithJettyBootPlatform(putMethod2, getMethod2, removeMethod2, clientProviderClass2, serverProviderClass2);
                                    }
                                    if (jdk8WithJettyBootPlatform != null) {
                                        iVar = jdk8WithJettyBootPlatform;
                                    } else {
                                        iVar = new i();
                                    }
                                }
                            }
                        }
                    } else {
                        provider2 = Security.getProviders()[0];
                        kotlin.jvm.internal.i.e(provider2, "Security.getProviders()[0]");
                        if ("OpenJSSE".equals(provider2.getName())) {
                            h.f.getClass();
                            if (h.e) {
                                gVar = new h();
                            } else {
                                gVar = null;
                            }
                            if (gVar != null) {
                                iVar = gVar;
                            } else {
                                g.e.getClass();
                                if (g.d) {
                                    gVar = new g();
                                } else {
                                    gVar = null;
                                }
                                if (gVar != null) {
                                    iVar = gVar;
                                } else {
                                    jvmVersion = System.getProperty("java.specification.version", "unknown");
                                    kotlin.jvm.internal.i.e(jvmVersion, "jvmVersion");
                                    if (Integer.parseInt(jvmVersion) < 9) {
                                        Class<?> cls5 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                        Class<?> cls6 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                        Class<?> clientProviderClass3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                        Class<?> serverProviderClass3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                        Method putMethod3 = cls5.getMethod("put", SSLSocket.class, cls6);
                                        Method getMethod3 = cls5.getMethod(MtopConnection.REQ_MODE_GET, SSLSocket.class);
                                        Method removeMethod3 = cls5.getMethod("remove", SSLSocket.class);
                                        kotlin.jvm.internal.i.e(putMethod3, "putMethod");
                                        kotlin.jvm.internal.i.e(getMethod3, "getMethod");
                                        kotlin.jvm.internal.i.e(removeMethod3, "removeMethod");
                                        kotlin.jvm.internal.i.e(clientProviderClass3, "clientProviderClass");
                                        kotlin.jvm.internal.i.e(serverProviderClass3, "serverProviderClass");
                                        jdk8WithJettyBootPlatform = new Jdk8WithJettyBootPlatform(putMethod3, getMethod3, removeMethod3, clientProviderClass3, serverProviderClass3);
                                    }
                                    if (jdk8WithJettyBootPlatform != null) {
                                        iVar = jdk8WithJettyBootPlatform;
                                    } else {
                                        iVar = new i();
                                    }
                                }
                            }
                        } else {
                            g.e.getClass();
                            if (g.d) {
                                gVar = new g();
                            } else {
                                gVar = null;
                            }
                            if (gVar != null) {
                                iVar = gVar;
                            } else {
                                jvmVersion = System.getProperty("java.specification.version", "unknown");
                                kotlin.jvm.internal.i.e(jvmVersion, "jvmVersion");
                                if (Integer.parseInt(jvmVersion) < 9) {
                                    Class<?> cls7 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                    Class<?> cls8 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                    Class<?> clientProviderClass4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                    Class<?> serverProviderClass4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                    Method putMethod4 = cls7.getMethod("put", SSLSocket.class, cls8);
                                    Method getMethod4 = cls7.getMethod(MtopConnection.REQ_MODE_GET, SSLSocket.class);
                                    Method removeMethod4 = cls7.getMethod("remove", SSLSocket.class);
                                    kotlin.jvm.internal.i.e(putMethod4, "putMethod");
                                    kotlin.jvm.internal.i.e(getMethod4, "getMethod");
                                    kotlin.jvm.internal.i.e(removeMethod4, "removeMethod");
                                    kotlin.jvm.internal.i.e(clientProviderClass4, "clientProviderClass");
                                    kotlin.jvm.internal.i.e(serverProviderClass4, "serverProviderClass");
                                    jdk8WithJettyBootPlatform = new Jdk8WithJettyBootPlatform(putMethod4, getMethod4, removeMethod4, clientProviderClass4, serverProviderClass4);
                                }
                                if (jdk8WithJettyBootPlatform != null) {
                                    iVar = jdk8WithJettyBootPlatform;
                                } else {
                                    iVar = new i();
                                }
                            }
                        }
                    }
                }
            } else {
                provider = Security.getProviders()[0];
                kotlin.jvm.internal.i.e(provider, "Security.getProviders()[0]");
                if ("BC".equals(provider.getName())) {
                    c.f.getClass();
                    if (c.e) {
                        gVar = new c();
                    } else {
                        gVar = null;
                    }
                    if (gVar != null) {
                        iVar = gVar;
                    } else {
                        provider2 = Security.getProviders()[0];
                        kotlin.jvm.internal.i.e(provider2, "Security.getProviders()[0]");
                        if ("OpenJSSE".equals(provider2.getName())) {
                            h.f.getClass();
                            if (h.e) {
                                gVar = new h();
                            } else {
                                gVar = null;
                            }
                            if (gVar != null) {
                                iVar = gVar;
                            } else {
                                g.e.getClass();
                                if (g.d) {
                                    gVar = new g();
                                } else {
                                    gVar = null;
                                }
                                if (gVar != null) {
                                    iVar = gVar;
                                } else {
                                    jvmVersion = System.getProperty("java.specification.version", "unknown");
                                    kotlin.jvm.internal.i.e(jvmVersion, "jvmVersion");
                                    if (Integer.parseInt(jvmVersion) < 9) {
                                        Class<?> cls9 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                        Class<?> cls10 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                        Class<?> clientProviderClass5 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                        Class<?> serverProviderClass5 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                        Method putMethod5 = cls9.getMethod("put", SSLSocket.class, cls10);
                                        Method getMethod5 = cls9.getMethod(MtopConnection.REQ_MODE_GET, SSLSocket.class);
                                        Method removeMethod5 = cls9.getMethod("remove", SSLSocket.class);
                                        kotlin.jvm.internal.i.e(putMethod5, "putMethod");
                                        kotlin.jvm.internal.i.e(getMethod5, "getMethod");
                                        kotlin.jvm.internal.i.e(removeMethod5, "removeMethod");
                                        kotlin.jvm.internal.i.e(clientProviderClass5, "clientProviderClass");
                                        kotlin.jvm.internal.i.e(serverProviderClass5, "serverProviderClass");
                                        jdk8WithJettyBootPlatform = new Jdk8WithJettyBootPlatform(putMethod5, getMethod5, removeMethod5, clientProviderClass5, serverProviderClass5);
                                    }
                                    if (jdk8WithJettyBootPlatform != null) {
                                        iVar = jdk8WithJettyBootPlatform;
                                    } else {
                                        iVar = new i();
                                    }
                                }
                            }
                        } else {
                            g.e.getClass();
                            if (g.d) {
                                gVar = new g();
                            } else {
                                gVar = null;
                            }
                            if (gVar != null) {
                                iVar = gVar;
                            } else {
                                jvmVersion = System.getProperty("java.specification.version", "unknown");
                                kotlin.jvm.internal.i.e(jvmVersion, "jvmVersion");
                                if (Integer.parseInt(jvmVersion) < 9) {
                                    Class<?> cls11 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                    Class<?> cls12 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                    Class<?> clientProviderClass6 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                    Class<?> serverProviderClass6 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                    Method putMethod6 = cls11.getMethod("put", SSLSocket.class, cls12);
                                    Method getMethod6 = cls11.getMethod(MtopConnection.REQ_MODE_GET, SSLSocket.class);
                                    Method removeMethod6 = cls11.getMethod("remove", SSLSocket.class);
                                    kotlin.jvm.internal.i.e(putMethod6, "putMethod");
                                    kotlin.jvm.internal.i.e(getMethod6, "getMethod");
                                    kotlin.jvm.internal.i.e(removeMethod6, "removeMethod");
                                    kotlin.jvm.internal.i.e(clientProviderClass6, "clientProviderClass");
                                    kotlin.jvm.internal.i.e(serverProviderClass6, "serverProviderClass");
                                    jdk8WithJettyBootPlatform = new Jdk8WithJettyBootPlatform(putMethod6, getMethod6, removeMethod6, clientProviderClass6, serverProviderClass6);
                                }
                                if (jdk8WithJettyBootPlatform != null) {
                                    iVar = jdk8WithJettyBootPlatform;
                                } else {
                                    iVar = new i();
                                }
                            }
                        }
                    }
                } else {
                    provider2 = Security.getProviders()[0];
                    kotlin.jvm.internal.i.e(provider2, "Security.getProviders()[0]");
                    if ("OpenJSSE".equals(provider2.getName())) {
                        h.f.getClass();
                        if (h.e) {
                            gVar = new h();
                        } else {
                            gVar = null;
                        }
                        if (gVar != null) {
                            iVar = gVar;
                        } else {
                            g.e.getClass();
                            if (g.d) {
                                gVar = new g();
                            } else {
                                gVar = null;
                            }
                            if (gVar != null) {
                                iVar = gVar;
                            } else {
                                jvmVersion = System.getProperty("java.specification.version", "unknown");
                                kotlin.jvm.internal.i.e(jvmVersion, "jvmVersion");
                                if (Integer.parseInt(jvmVersion) < 9) {
                                    Class<?> cls13 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                    Class<?> cls14 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                    Class<?> clientProviderClass7 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                    Class<?> serverProviderClass7 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                    Method putMethod7 = cls13.getMethod("put", SSLSocket.class, cls14);
                                    Method getMethod7 = cls13.getMethod(MtopConnection.REQ_MODE_GET, SSLSocket.class);
                                    Method removeMethod7 = cls13.getMethod("remove", SSLSocket.class);
                                    kotlin.jvm.internal.i.e(putMethod7, "putMethod");
                                    kotlin.jvm.internal.i.e(getMethod7, "getMethod");
                                    kotlin.jvm.internal.i.e(removeMethod7, "removeMethod");
                                    kotlin.jvm.internal.i.e(clientProviderClass7, "clientProviderClass");
                                    kotlin.jvm.internal.i.e(serverProviderClass7, "serverProviderClass");
                                    jdk8WithJettyBootPlatform = new Jdk8WithJettyBootPlatform(putMethod7, getMethod7, removeMethod7, clientProviderClass7, serverProviderClass7);
                                }
                                if (jdk8WithJettyBootPlatform != null) {
                                    iVar = jdk8WithJettyBootPlatform;
                                } else {
                                    iVar = new i();
                                }
                            }
                        }
                    } else {
                        g.e.getClass();
                        if (g.d) {
                            gVar = new g();
                        } else {
                            gVar = null;
                        }
                        if (gVar != null) {
                            iVar = gVar;
                        } else {
                            jvmVersion = System.getProperty("java.specification.version", "unknown");
                            kotlin.jvm.internal.i.e(jvmVersion, "jvmVersion");
                            if (Integer.parseInt(jvmVersion) < 9) {
                                Class<?> cls15 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                Class<?> cls16 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                Class<?> clientProviderClass8 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                Class<?> serverProviderClass8 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                Method putMethod8 = cls15.getMethod("put", SSLSocket.class, cls16);
                                Method getMethod8 = cls15.getMethod(MtopConnection.REQ_MODE_GET, SSLSocket.class);
                                Method removeMethod8 = cls15.getMethod("remove", SSLSocket.class);
                                kotlin.jvm.internal.i.e(putMethod8, "putMethod");
                                kotlin.jvm.internal.i.e(getMethod8, "getMethod");
                                kotlin.jvm.internal.i.e(removeMethod8, "removeMethod");
                                kotlin.jvm.internal.i.e(clientProviderClass8, "clientProviderClass");
                                kotlin.jvm.internal.i.e(serverProviderClass8, "serverProviderClass");
                                jdk8WithJettyBootPlatform = new Jdk8WithJettyBootPlatform(putMethod8, getMethod8, removeMethod8, clientProviderClass8, serverProviderClass8);
                            }
                            if (jdk8WithJettyBootPlatform != null) {
                                iVar = jdk8WithJettyBootPlatform;
                            } else {
                                iVar = new i();
                            }
                        }
                    }
                }
            }
        }
        a = iVar;
        b = Logger.getLogger(x.class.getName());
    }

    public static void i(@NotNull String message, int i, @Nullable Throwable th) {
        kotlin.jvm.internal.i.f(message, "message");
        b.log(i == 5 ? Level.WARNING : Level.INFO, message, th);
    }

    public static /* synthetic */ void j(i iVar, String str, int i) {
        int i2 = (i & 2) != 0 ? 4 : 5;
        iVar.getClass();
        i(str, i2, null);
    }

    public void a(@NotNull SSLSocket sSLSocket) {
    }

    @NotNull
    public ez1.c b(@NotNull X509TrustManager trustManager) {
        kotlin.jvm.internal.i.f(trustManager, "trustManager");
        return new ez1.a(c(trustManager));
    }

    @NotNull
    public ez1.e c(@NotNull X509TrustManager trustManager) {
        kotlin.jvm.internal.i.f(trustManager, "trustManager");
        X509Certificate[] acceptedIssuers = trustManager.getAcceptedIssuers();
        kotlin.jvm.internal.i.e(acceptedIssuers, "trustManager.acceptedIssuers");
        return new ez1.b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public void d(@NotNull SSLSocket sSLSocket, @Nullable String str, @NotNull List<Protocol> protocols) {
        kotlin.jvm.internal.i.f(protocols, "protocols");
    }

    public void e(@NotNull Socket socket, @NotNull InetSocketAddress address, int i) throws IOException {
        kotlin.jvm.internal.i.f(address, "address");
        socket.connect(address, i);
    }

    @Nullable
    public String f(@NotNull SSLSocket sSLSocket) {
        return null;
    }

    @Nullable
    public Object g() {
        if (b.isLoggable(Level.FINE)) {
            return new Throwable("response.body().close()");
        }
        return null;
    }

    public boolean h(@NotNull String hostname) {
        kotlin.jvm.internal.i.f(hostname, "hostname");
        return true;
    }

    public void k(@Nullable Object obj, @NotNull String message) {
        kotlin.jvm.internal.i.f(message, "message");
        if (obj == null) {
            message = message.concat(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        i(message, 5, (Throwable) obj);
    }

    @NotNull
    public SSLContext l() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        kotlin.jvm.internal.i.e(sSLContext, "SSLContext.getInstance(\"TLS\")");
        return sSLContext;
    }

    @NotNull
    public SSLSocketFactory m(@NotNull X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContextL = l();
            sSLContextL.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = sSLContextL.getSocketFactory();
            kotlin.jvm.internal.i.e(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e) {
            throw new AssertionError("No System TLS: " + e, e);
        }
    }

    @NotNull
    public X509TrustManager n() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        kotlin.jvm.internal.i.c(trustManagers);
        if (!(trustManagers.length == 1 && (trustManagers[0] instanceof X509TrustManager))) {
            String string = Arrays.toString(trustManagers);
            kotlin.jvm.internal.i.e(string, "java.util.Arrays.toString(this)");
            throw new IllegalStateException("Unexpected default trust managers: ".concat(string).toString());
        }
        TrustManager trustManager = trustManagers[0];
        if (trustManager != null) {
            return (X509TrustManager) trustManager;
        }
        throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
    }

    @Nullable
    public X509TrustManager o(@NotNull SSLSocketFactory sSLSocketFactory) throws IllegalAccessException {
        try {
            Object objR = wy1.d.r(Class.forName("sun.security.ssl.SSLContextImpl"), sSLSocketFactory, "context");
            if (objR != null) {
                return (X509TrustManager) wy1.d.r(X509TrustManager.class, objR, "trustManager");
            }
            return null;
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    @NotNull
    public final String toString() {
        return getClass().getSimpleName();
    }
}
