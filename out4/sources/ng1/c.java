package ng1;

import android.content.Context;
import com.facebook.appevents.AccessTokenAppIdPair;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.PersistedEvents;
import com.facebook.internal.AttributionIdentifiers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {

    @NotNull
    public final HashMap<AccessTokenAppIdPair, s> a = new HashMap<>();

    public final synchronized void a(@Nullable PersistedEvents persistedEvents) {
        for (Map.Entry<AccessTokenAppIdPair, List<AppEvent>> entry : persistedEvents.entrySet()) {
            s sVarD = d(entry.getKey());
            if (sVarD != null) {
                Iterator<AppEvent> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    sVarD.a(it.next());
                }
            }
        }
    }

    @Nullable
    public final synchronized s b(@NotNull AccessTokenAppIdPair accessTokenAppIdPair) {
        kotlin.jvm.internal.i.f(accessTokenAppIdPair, "accessTokenAppIdPair");
        return this.a.get(accessTokenAppIdPair);
    }

    public final synchronized int c() {
        int iB;
        Iterator<s> it = this.a.values().iterator();
        iB = 0;
        while (it.hasNext()) {
            iB += it.next().b();
        }
        return iB;
    }

    public final synchronized s d(AccessTokenAppIdPair accessTokenAppIdPair) {
        Context contextA;
        AttributionIdentifiers attributionIdentifiersA;
        s sVar = this.a.get(accessTokenAppIdPair);
        if (sVar == null && (attributionIdentifiersA = AttributionIdentifiers.a.a((contextA = com.facebook.p.a()))) != null) {
            sVar = new s(attributionIdentifiersA, k.a(contextA));
        }
        if (sVar == null) {
            return null;
        }
        this.a.put(accessTokenAppIdPair, sVar);
        return sVar;
    }

    @NotNull
    public final synchronized Set<AccessTokenAppIdPair> e() {
        Set<AccessTokenAppIdPair> setKeySet;
        setKeySet = this.a.keySet();
        kotlin.jvm.internal.i.e(setKeySet, "stateMap.keys");
        return setKeySet;
    }
}
