package com.aliexpress.adc.ssr.chunk;

import android.text.TextUtils;
import com.ahe.android.hybridengine.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ssr.StreamingSsrConfig;
import com.aliexpress.adc.utils.l;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a d = new a();

    @NotNull
    public final ByteArrayOutputStream a = new ByteArrayOutputStream();
    public int b = -1;
    public boolean c;

    @SourceDebugExtension({"SMAP\nChunkCollectorAndParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChunkCollectorAndParser.kt\ncom/aliexpress/adc/ssr/chunk/ChunkCollectorAndParser$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,183:1\n288#2,2:184\n*S KotlinDebug\n*F\n+ 1 ChunkCollectorAndParser.kt\ncom/aliexpress/adc/ssr/chunk/ChunkCollectorAndParser$Companion\n*L\n68#1:184,2\n*E\n"})
    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @Nullable
        public final String a(@Nullable Map<String, ? extends List<String>> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "787238974") ? (String) iSurgeon.surgeon$dispatch("787238974", new Object[]{this, map}) : c("location", map);
        }

        @JvmStatic
        @Nullable
        public final String b(@NotNull String str, @Nullable Map<String, ? extends List<String>> map) {
            List<String> list;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "39763274")) {
                return (String) iSurgeon.surgeon$dispatch("39763274", new Object[]{this, str, map});
            }
            if (map == null || (list = map.get(str)) == null) {
                return null;
            }
            return (String) y.I(list);
        }

        @JvmStatic
        @Nullable
        public final String c(@NotNull String str, @Nullable Map<String, ? extends List<String>> map) {
            Object next;
            List list;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1046372792")) {
                return (String) iSurgeon.surgeon$dispatch("-1046372792", new Object[]{this, str, map});
            }
            if (map != null) {
                try {
                    Set<Map.Entry<String, ? extends List<String>>> setEntrySet = map.entrySet();
                    if (setEntrySet != null) {
                        Iterator<T> it = setEntrySet.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!t.m((String) ((Map.Entry) next).getKey(), str, true));
                        Map.Entry entry = (Map.Entry) next;
                        if (entry != null && (list = (List) entry.getValue()) != null) {
                            return (String) y.I(list);
                        }
                    }
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
            return null;
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "102989416")) {
            iSurgeon.surgeon$dispatch("102989416", new Object[]{this});
        } else {
            wy1.d.c(this.a);
        }
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-109193103")) {
            return (String) iSurgeon.surgeon$dispatch("-109193103", new Object[]{this});
        }
        byte[] byteArray = this.a.toByteArray();
        kotlin.jvm.internal.i.e(byteArray, "byteArrayOutputStream.toByteArray()");
        return new String(byteArray, kotlin.text.d.b);
    }

    @Nullable
    public final byte[] c() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1524712305")) {
            return (byte[]) iSurgeon.surgeon$dispatch("1524712305", new Object[]{this});
        }
        if (this.b < 0 || (string = this.a.toString(StandardCharsets.UTF_8.name())) == null) {
            return null;
        }
        String strSubstring = string.substring(this.b);
        kotlin.jvm.internal.i.e(strSubstring, "this as java.lang.String).substring(startIndex)");
        byte[] bytes = strSubstring.getBytes(kotlin.text.d.b);
        kotlin.jvm.internal.i.e(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    @Nullable
    public final String d() throws UnsupportedEncodingException {
        l.a aVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1145155047")) {
            return (String) iSurgeon.surgeon$dispatch("1145155047", new Object[]{this});
        }
        String string = this.a.toString(StandardCharsets.UTF_8.name());
        if (string == null) {
            return null;
        }
        int iC = w.C(string, "<!--first_chunk_end-->", 0, false, 6);
        this.b = iC;
        if (iC < 0) {
            return null;
        }
        this.b = iC + 22;
        l.a aVarA2 = q.a("getNetFirstChunkHtml");
        if (aVarA2 != null && (aVarA = aVarA2.a("true", "result")) != null) {
            aVarA.d();
        }
        String strSubstring = string.substring(0, this.b);
        kotlin.jvm.internal.i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-889082708") ? ((Boolean) iSurgeon.surgeon$dispatch("-889082708", new Object[]{this})).booleanValue() : this.c;
    }

    public final void f(int i, @NotNull byte[] bArr) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1431238856")) {
            iSurgeon.surgeon$dispatch("1431238856", new Object[]{this, bArr, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(bArr, AHEWrapperView.DATA);
        ByteArrayOutputStream byteArrayOutputStream = this.a;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
        kotlin.jvm.internal.i.e(bArrCopyOf, "copyOf(this, newSize)");
        byteArrayOutputStream.write(bArrCopyOf);
    }

    @Nullable
    public final ChunkCacheItem g(@NotNull String str, int i, @Nullable Map<String, ? extends List<String>> map) {
        Object obj;
        l.a aVarA;
        l.a aVarA2;
        l.a aVarA3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-768919158")) {
            return (ChunkCacheItem) iSurgeon.surgeon$dispatch("-768919158", new Object[]{this, str, Integer.valueOf(i), map});
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        if (i != 200) {
            return null;
        }
        ChunkCacheItem chunkCacheItem = new ChunkCacheItem(str);
        a aVar = d;
        String strB = aVar.b("x-fcc-key", map);
        if (strB != null) {
            chunkCacheItem.setCacheKey(strB);
        }
        String strB2 = aVar.b("x-hash-tag", map);
        if (strB2 != null) {
            chunkCacheItem.setVersion(strB2);
        }
        String strB3 = aVar.b("x-max-age", map);
        if (strB3 != null) {
            try {
                chunkCacheItem.setExpiredTime(Long.parseLong(strB3));
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Result.box-impl(obj);
        }
        if (chunkCacheItem.getExpiredTime() == 0) {
            chunkCacheItem.setExpiredTime(System.currentTimeMillis() + ((long) StreamingSsrConfig.a.e()));
        }
        this.c = TextUtils.isEmpty(chunkCacheItem.getVersion());
        l.a aVarA4 = q.a("processResponse");
        if (aVarA4 != null && (aVarA = aVarA4.a(Long.valueOf(chunkCacheItem.getExpiredTime() - System.currentTimeMillis()), "expiredTime")) != null && (aVarA2 = aVarA.a(chunkCacheItem.getCacheKey(), "cacheKey")) != null && (aVarA3 = aVarA2.a(chunkCacheItem.getVersion(), "version")) != null) {
            aVarA3.d();
        }
        return chunkCacheItem;
    }
}
