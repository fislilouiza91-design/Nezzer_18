package anet.channel.entity;

import android.text.TextUtils;
import anet.channel.b;
import anet.channel.strategy.ConnProtocol;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class ConnType {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConnType f3826d = new ConnType("http");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConnType f3827e = new ConnType("https");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ConnType f3828f = new ConnType("h2_cdn");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final HashMap f3829g = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3832c;

    @Deprecated
    public enum TypeLevel {
        SPDY,
        HTTP
    }

    public ConnType(String str) {
        this.f3832c = str;
    }

    public static ConnType e(ConnProtocol connProtocol) {
        if (connProtocol == null) {
            return null;
        }
        if ("http".equalsIgnoreCase(connProtocol.protocol)) {
            return f3826d;
        }
        if ("https".equalsIgnoreCase(connProtocol.protocol)) {
            return f3827e;
        }
        if ("h2_cdn".equalsIgnoreCase(connProtocol.protocol) && !b.k0()) {
            return f3828f;
        }
        HashMap map = f3829g;
        synchronized (map) {
            try {
                if (map.containsKey(connProtocol)) {
                    return (ConnType) map.get(connProtocol);
                }
                ConnType connType = new ConnType(connProtocol.toString());
                connType.f3831b = connProtocol.publicKey;
                if ("http2".equalsIgnoreCase(connProtocol.protocol)) {
                    connType.f3830a |= 8;
                } else if ("spdy".equalsIgnoreCase(connProtocol.protocol)) {
                    connType.f3830a |= 2;
                } else if ("h2s".equals(connProtocol.protocol) || ("h2_cdn".equals(connProtocol.protocol) && b.k0())) {
                    connType.f3830a = 40;
                } else if ("quic".equalsIgnoreCase(connProtocol.protocol)) {
                    connType.f3830a = 12;
                } else if ("quicplain".equalsIgnoreCase(connProtocol.protocol)) {
                    connType.f3830a = 32780;
                } else if ("http3".equalsIgnoreCase(connProtocol.protocol)) {
                    connType.f3830a = 256;
                } else if ("http3_1rtt".equalsIgnoreCase(connProtocol.protocol)) {
                    connType.f3830a = 8448;
                } else if ("http3plain".equalsIgnoreCase(connProtocol.protocol)) {
                    connType.f3830a = 33024;
                }
                if (connType.f3830a == 0) {
                    return null;
                }
                if (!TextUtils.isEmpty(connProtocol.publicKey)) {
                    connType.f3830a |= 128;
                    if ("1rtt".equalsIgnoreCase(connProtocol.rtt)) {
                        connType.f3830a |= AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED;
                    } else {
                        if (!"0rtt".equalsIgnoreCase(connProtocol.rtt)) {
                            return null;
                        }
                        connType.f3830a |= 4096;
                    }
                }
                map.put(connProtocol, connType);
                return connType;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final int a() {
        return (equals(f3826d) || equals(f3827e)) ? 2 : 1;
    }

    public final boolean b() {
        int i10 = this.f3830a;
        return i10 == 256 || i10 == 8448 || i10 == 33024;
    }

    public final boolean c() {
        return equals(f3826d) || equals(f3827e);
    }

    public final boolean d() {
        int i10 = this.f3830a;
        return (i10 & 128) != 0 || (i10 & 32) != 0 || i10 == 12 || i10 == 256 || i10 == 8448 || equals(f3827e) || equals(f3828f);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ConnType)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return this.f3832c.equals(((ConnType) obj).f3832c);
    }

    public final String toString() {
        return this.f3832c;
    }
}
