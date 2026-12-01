package android.taobao.windvane.cache;

import android.taobao.windvane.file.NotEnoughSpace;
import c1.n;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class WVFileCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<String, c> f196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RandomAccessFile f197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FileChannel f198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f200g;

    public class FixedSizeLinkedHashMap<K, V> extends LinkedHashMap<K, V> {
        private static final long serialVersionUID = 1;

        public FixedSizeLinkedHashMap() {
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<K, V> entry) {
            if (size() <= WVFileCache.this.f200g) {
                return false;
            }
            if (n.e()) {
                size();
                Objects.toString(entry.getKey());
                n.a();
            }
            V value = entry.getValue();
            if (value instanceof c) {
                c cVar = (c) value;
                if (m0.a.a(new File(WVFileCache.this.f194a, cVar.f207c), true)) {
                    d.e(3, cVar, WVFileCache.this.f198e);
                }
            }
            return true;
        }
    }

    public final void a() {
        String[] list;
        if (!this.f195b || (list = new File(this.f194a).list()) == null) {
            return;
        }
        for (String str : list) {
            c(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0078  */
    public final boolean b() {
        byte[] bArrArray;
        c cVarA;
        System.currentTimeMillis();
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) this.f198e.size());
            this.f198e.read(byteBufferAllocate);
            bArrArray = byteBufferAllocate.array();
        } catch (IOException e10) {
            e10.getMessage();
            n.g();
            bArrArray = null;
        }
        if (n.e()) {
            System.currentTimeMillis();
            n.a();
        }
        System.currentTimeMillis();
        if (bArrArray == null) {
            return false;
        }
        n.a();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i10 = 60;
        boolean z10 = false;
        int i11 = 0;
        while (i10 < bArrArray.length) {
            if (bArrArray[i10] == 10) {
                int i12 = i10 - i11;
                try {
                    cVarA = d.a(new String(bArrArray, i11, i12, "UTF-8"));
                } catch (UnsupportedEncodingException e11) {
                    e11.printStackTrace();
                    cVarA = null;
                }
                if (cVarA != null) {
                    String str = cVarA.f207c;
                    Map<String, c> map = this.f196c;
                    if (map.containsKey(str)) {
                        z10 = true;
                    } else {
                        cVarA.f212h = byteArrayOutputStream.size();
                        map.put(str, cVarA);
                        byteArrayOutputStream.write(bArrArray, i11, i12 + 1);
                    }
                } else {
                    z10 = true;
                }
                i11 = i10 + 1;
                i10 += 60;
            }
            i10++;
        }
        if (n.e()) {
            System.currentTimeMillis();
            n.a();
        }
        System.currentTimeMillis();
        if (z10) {
            try {
                this.f198e.truncate(0L);
                this.f198e.position(0L);
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
                byteBufferWrap.position(0);
                this.f198e.write(byteBufferWrap);
            } catch (IOException e12) {
                e12.getMessage();
                n.g();
            }
        }
        try {
            byteArrayOutputStream.close();
        } catch (IOException e13) {
            e13.printStackTrace();
        }
        if (n.e()) {
            System.currentTimeMillis();
            n.a();
        }
        return true;
    }

    public final boolean c(String str) {
        Map<String, c> map;
        c cVar;
        boolean zDelete = false;
        if (this.f195b && str != null) {
            System.currentTimeMillis();
            File file = new File(this.f194a, str);
            zDelete = file.isFile() ? file.delete() : false;
            if ((zDelete || !file.exists()) && (cVar = (map = this.f196c).get(str)) != null) {
                n.a();
                d.e(3, cVar, this.f198e);
                map.remove(str);
                if (!n.e()) {
                    return true;
                }
                System.currentTimeMillis();
                n.a();
                return true;
            }
        }
        return zDelete;
    }

    public final void d(int i10) {
        Map<String, c> map = this.f196c;
        if (map.size() > i10) {
            n.a();
            ArrayList arrayList = new ArrayList();
            Set<Map.Entry<String, c>> setEntrySet = map.entrySet();
            int size = map.size();
            for (Map.Entry<String, c> entry : setEntrySet) {
                if (size < this.f200g) {
                    break;
                }
                c value = entry.getValue();
                if (value != null) {
                    arrayList.add(value);
                }
                size--;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c(((c) it.next()).f207c);
            }
        }
    }

    public final boolean e(c cVar, ByteBuffer byteBuffer) {
        boolean zC;
        String str = cVar.f207c;
        if (str != null) {
            if (n.e()) {
                "write:".concat(str);
                n.a();
            }
            if (this.f195b) {
                File file = new File(this.f194a, str);
                try {
                    zC = m0.a.c(file, byteBuffer);
                } catch (NotEnoughSpace e10) {
                    e10.getMessage();
                    n.g();
                    if (this.f199f) {
                        a();
                        try {
                            zC = m0.a.c(file, byteBuffer);
                        } catch (NotEnoughSpace e11) {
                            e11.printStackTrace();
                            zC = false;
                        }
                    } else {
                        zC = false;
                    }
                }
                if (zC) {
                    Map<String, c> map = this.f196c;
                    c cVar2 = map.get(str);
                    if (cVar2 == null) {
                        n.a();
                        d.e(4, cVar, this.f198e);
                        map.put(str, cVar.a());
                        return true;
                    }
                    n.a();
                    cVar.f212h = cVar2.f212h;
                    d.e(2, cVar, this.f198e);
                    map.put(str, cVar.a());
                    return true;
                }
            }
        }
        return false;
    }

    public final void finalize() throws Throwable {
        RandomAccessFile randomAccessFile = this.f197d;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        FileChannel fileChannel = this.f198e;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        super.finalize();
    }
}
