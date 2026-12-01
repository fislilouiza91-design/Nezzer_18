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
    public String f714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<String, c> f716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RandomAccessFile f717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FileChannel f718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f720g;

    public class FixedSizeLinkedHashMap<K, V> extends LinkedHashMap<K, V> {
        private static final long serialVersionUID = 1;

        public FixedSizeLinkedHashMap() {
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<K, V> entry) {
            if (size() <= WVFileCache.this.f720g) {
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
                if (m0.a.a(new File(WVFileCache.this.f714a, cVar.f727c), true)) {
                    d.e(3, cVar, WVFileCache.this.f718e);
                }
            }
            return true;
        }
    }

    public final void a() {
        String[] list;
        if (!this.f715b || (list = new File(this.f714a).list()) == null) {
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
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) this.f718e.size());
            this.f718e.read(byteBufferAllocate);
            bArrArray = byteBufferAllocate.array();
        } catch (IOException e12) {
            e12.getMessage();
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
        int i12 = 60;
        boolean z12 = false;
        int i13 = 0;
        while (i12 < bArrArray.length) {
            if (bArrArray[i12] == 10) {
                int i14 = i12 - i13;
                try {
                    cVarA = d.a(new String(bArrArray, i13, i14, "UTF-8"));
                } catch (UnsupportedEncodingException e13) {
                    e13.printStackTrace();
                    cVarA = null;
                }
                if (cVarA != null) {
                    String str = cVarA.f727c;
                    Map<String, c> map = this.f716c;
                    if (map.containsKey(str)) {
                        z12 = true;
                    } else {
                        cVarA.f732h = byteArrayOutputStream.size();
                        map.put(str, cVarA);
                        byteArrayOutputStream.write(bArrArray, i13, i14 + 1);
                    }
                } else {
                    z12 = true;
                }
                i13 = i12 + 1;
                i12 += 60;
            }
            i12++;
        }
        if (n.e()) {
            System.currentTimeMillis();
            n.a();
        }
        System.currentTimeMillis();
        if (z12) {
            try {
                this.f718e.truncate(0L);
                this.f718e.position(0L);
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
                byteBufferWrap.position(0);
                this.f718e.write(byteBufferWrap);
            } catch (IOException e14) {
                e14.getMessage();
                n.g();
            }
        }
        try {
            byteArrayOutputStream.close();
        } catch (IOException e15) {
            e15.printStackTrace();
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
        if (this.f715b && str != null) {
            System.currentTimeMillis();
            File file = new File(this.f714a, str);
            zDelete = file.isFile() ? file.delete() : false;
            if ((zDelete || !file.exists()) && (cVar = (map = this.f716c).get(str)) != null) {
                n.a();
                d.e(3, cVar, this.f718e);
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

    public final void d(int i12) {
        Map<String, c> map = this.f716c;
        if (map.size() > i12) {
            n.a();
            ArrayList arrayList = new ArrayList();
            Set<Map.Entry<String, c>> setEntrySet = map.entrySet();
            int size = map.size();
            for (Map.Entry<String, c> entry : setEntrySet) {
                if (size < this.f720g) {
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
                c(((c) it.next()).f727c);
            }
        }
    }

    public final boolean e(c cVar, ByteBuffer byteBuffer) {
        boolean zC;
        String str = cVar.f727c;
        if (str != null) {
            if (n.e()) {
                "write:".concat(str);
                n.a();
            }
            if (this.f715b) {
                File file = new File(this.f714a, str);
                try {
                    zC = m0.a.c(file, byteBuffer);
                } catch (NotEnoughSpace e12) {
                    e12.getMessage();
                    n.g();
                    if (this.f719f) {
                        a();
                        try {
                            zC = m0.a.c(file, byteBuffer);
                        } catch (NotEnoughSpace e13) {
                            e13.printStackTrace();
                            zC = false;
                        }
                    } else {
                        zC = false;
                    }
                }
                if (zC) {
                    Map<String, c> map = this.f716c;
                    c cVar2 = map.get(str);
                    if (cVar2 == null) {
                        n.a();
                        d.e(4, cVar, this.f718e);
                        map.put(str, cVar.a());
                        return true;
                    }
                    n.a();
                    cVar.f732h = cVar2.f732h;
                    d.e(2, cVar, this.f718e);
                    map.put(str, cVar.a());
                    return true;
                }
            }
        }
        return false;
    }

    public final void finalize() throws Throwable {
        RandomAccessFile randomAccessFile = this.f717d;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        FileChannel fileChannel = this.f718e;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (Exception e13) {
                e13.printStackTrace();
            }
        }
        super.finalize();
    }
}
