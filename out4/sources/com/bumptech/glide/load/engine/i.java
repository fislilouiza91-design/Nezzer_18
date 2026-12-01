package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class i {
    public static final b a;
    public static final c b;
    public static final e c;

    public class a extends i {
        @Override // com.bumptech.glide.load.engine.i
        public final boolean a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean c(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    public class b extends i {
        @Override // com.bumptech.glide.load.engine.i
        public final boolean a() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean b() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean c(DataSource dataSource) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    public class c extends i {
        @Override // com.bumptech.glide.load.engine.i
        public final boolean a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean b() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean c(DataSource dataSource) {
            return (dataSource == DataSource.DATA_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    public class d extends i {
        @Override // com.bumptech.glide.load.engine.i
        public final boolean a() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean c(DataSource dataSource) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    public class e extends i {
        @Override // com.bumptech.glide.load.engine.i
        public final boolean a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean c(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // com.bumptech.glide.load.engine.i
        public final boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return ((z && dataSource == DataSource.DATA_DISK_CACHE) || dataSource == DataSource.LOCAL) && encodeStrategy == EncodeStrategy.TRANSFORMED;
        }
    }

    static {
        new a();
        a = new b();
        b = new c();
        new d();
        c = new e();
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(DataSource dataSource);

    public abstract boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy);
}
