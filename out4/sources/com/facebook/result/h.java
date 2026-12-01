package com.facebook.result;

import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.UUID;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.random.Random;
import kotlin.random.c;
import kotlin.ranges.CharRange;
import kotlin.ranges.IntRange;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h {

    @NotNull
    public final Set<String> a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    public h(Collection collection) {
        String string = UUID.randomUUID().toString();
        i.e(string, "randomUUID().toString()");
        IntRange intRange = new IntRange(43, 128);
        Random.Default r2 = Random.Default;
        i.f(r2, "random");
        try {
            int iB = c.b(r2, intRange);
            ArrayList arrayListW = y.W(y.W(y.W(y.W(y.V(y.T(new CharRange('a', 'z'), new CharRange('A', 'Z')), new CharRange('0', '9')), '-'), '.'), '_'), '~');
            ArrayList arrayList = new ArrayList(iB);
            boolean z = false;
            for (int i = 0; i < iB; i++) {
                Random.Default r6 = Random.Default;
                i.f(r6, "random");
                if (arrayListW.isEmpty()) {
                    throw new NoSuchElementException("Collection is empty.");
                }
                Character ch = (Character) arrayListW.get(r6.nextInt(arrayListW.size()));
                ch.getClass();
                arrayList.add(ch);
            }
            String strN = y.N(arrayList, "", (String) null, (String) null, (l) null, 62);
            i.f(strN, "codeVerifier");
            if ((string.length() == 0 ? false : !(w.B(string, ' ', 0, 6) >= 0)) && p.b(strN)) {
                z = true;
            }
            if (!z) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            HashSet hashSet = collection != null ? new HashSet(collection) : new HashSet();
            hashSet.add(CommonConstant.SCOPE.SCOPE_ACCOUNT_OPENID);
            Set<String> setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
            i.e(setUnmodifiableSet, "unmodifiableSet(permissions)");
            this.a = setUnmodifiableSet;
            this.b = string;
            this.c = strN;
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }
}
