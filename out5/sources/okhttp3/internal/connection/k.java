package okhttp3.internal.connection;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.EmptyList;
import kotlin.collections.v;
import okhttp3.g0;
import okhttp3.q;
import okhttp3.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k {
    public final List<? extends Proxy> a;
    public int b;
    public Object c;
    public final ArrayList d;
    public final okhttp3.a e;
    public final j f;
    public final okhttp3.f g;
    public final q h;

    public static final class a {
        public int a;

        @NotNull
        public final ArrayList b;

        public a(@NotNull ArrayList arrayList) {
            this.b = arrayList;
        }

        public final boolean a() {
            return this.a < this.b.size();
        }
    }

    public k(@NotNull okhttp3.a aVar, @NotNull j routeDatabase, @NotNull okhttp3.f call, @NotNull q eventListener) {
        kotlin.jvm.internal.i.f(routeDatabase, "routeDatabase");
        kotlin.jvm.internal.i.f(call, "call");
        kotlin.jvm.internal.i.f(eventListener, "eventListener");
        this.e = aVar;
        this.f = routeDatabase;
        this.g = call;
        this.h = eventListener;
        EmptyList emptyList = EmptyList.INSTANCE;
        this.a = emptyList;
        this.c = emptyList;
        this.d = new ArrayList();
        final Proxy proxy = aVar.j;
        final t url = aVar.a;
        kv1.a<List<? extends Proxy>> aVar2 = new kv1.a<List<? extends Proxy>>() { // from class: okhttp3.internal.connection.RouteSelector$resetNextProxy$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kv1.a
            @NotNull
            public final List<? extends Proxy> invoke() {
                Proxy proxy2 = proxy;
                if (proxy2 != null) {
                    return kotlin.collections.q.b(proxy2);
                }
                URI uriI = url.i();
                if (uriI.getHost() == null) {
                    return wy1.d.k(Proxy.NO_PROXY);
                }
                List<Proxy> listSelect = this.this$0.e.k.select(uriI);
                List<Proxy> list = listSelect;
                return (list == null || list.isEmpty()) ? wy1.d.k(Proxy.NO_PROXY) : wy1.d.w(listSelect);
            }
        };
        kotlin.jvm.internal.i.f(url, "url");
        List<? extends Proxy> proxies = aVar2.invoke();
        this.a = proxies;
        this.b = 0;
        kotlin.jvm.internal.i.f(proxies, "proxies");
    }

    public final boolean a() {
        return this.b < this.a.size() || !this.d.isEmpty();
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object, java.util.List] */
    @NotNull
    public final a b() throws IOException {
        String hostName;
        int port;
        boolean zContains;
        if (!a()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (this.b < this.a.size()) {
            boolean z = this.b < this.a.size();
            okhttp3.a aVar = this.e;
            if (!z) {
                throw new SocketException("No route to " + aVar.a.e + "; exhausted proxy configurations: " + this.a);
            }
            List<? extends Proxy> list = this.a;
            int i = this.b;
            this.b = i + 1;
            Proxy proxy = list.get(i);
            ArrayList arrayList2 = new ArrayList();
            this.c = arrayList2;
            if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                t tVar = aVar.a;
                hostName = tVar.e;
                port = tVar.f;
            } else {
                SocketAddress socketAddressAddress = proxy.address();
                if (!(socketAddressAddress instanceof InetSocketAddress)) {
                    throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass()).toString());
                }
                InetSocketAddress socketHost = (InetSocketAddress) socketAddressAddress;
                kotlin.jvm.internal.i.f(socketHost, "$this$socketHost");
                InetAddress address = socketHost.getAddress();
                if (address != null) {
                    hostName = address.getHostAddress();
                    kotlin.jvm.internal.i.e(hostName, "address.hostAddress");
                } else {
                    hostName = socketHost.getHostName();
                    kotlin.jvm.internal.i.e(hostName, "hostName");
                }
                port = socketHost.getPort();
            }
            if (1 > port || 65535 < port) {
                throw new SocketException("No route to " + hostName + ':' + port + "; port is out of range");
            }
            if (proxy.type() == Proxy.Type.SOCKS) {
                arrayList2.add(InetSocketAddress.createUnresolved(hostName, port));
            } else {
                q qVar = this.h;
                okhttp3.f fVar = this.g;
                qVar.j(fVar, hostName);
                List<InetAddress> listLookup = aVar.d.lookup(hostName);
                if (listLookup.isEmpty()) {
                    throw new UnknownHostException(aVar.d + " returned no addresses for " + hostName);
                }
                qVar.i(fVar, hostName, listLookup);
                Iterator<InetAddress> it = listLookup.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new InetSocketAddress(it.next(), port));
                }
            }
            Iterator it2 = this.c.iterator();
            while (it2.hasNext()) {
                g0 g0Var = new g0(this.e, proxy, (InetSocketAddress) it2.next());
                j jVar = this.f;
                synchronized (jVar) {
                    zContains = jVar.a.contains(g0Var);
                }
                if (zContains) {
                    this.d.add(g0Var);
                } else {
                    arrayList.add(g0Var);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            v.q(arrayList, this.d);
            this.d.clear();
        }
        return new a(arrayList);
    }
}
